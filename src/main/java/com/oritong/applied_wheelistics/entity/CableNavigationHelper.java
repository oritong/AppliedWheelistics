package com.oritong.applied_wheelistics.entity;

import appeng.api.config.Actionable;
import appeng.api.config.PowerMultiplier;
import appeng.api.implementations.parts.ICablePart;
import appeng.api.parts.IPartHost;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

final class CableNavigationHelper {
    private BlockPos node;
    private Direction edge;
    private Direction previous;
    private Direction wall;
    private double progress;
    private boolean reverse;
    private Vec3 start;
    private Vec3 end;

    static ICablePart cable(Level level, BlockPos pos) {
        if (level.hasChunkAt(pos) && level.getBlockEntity(pos) instanceof IPartHost host
            && host.getPart(null) instanceof ICablePart part) {
            return part;
        }
        return null;
    }

    static boolean powered(ICablePart part, double cost) {
        if (part == null) {
            return false;
        }
        var gridNode = part.getGridNode();
        if (gridNode == null || !gridNode.isPowered()) {
            return false;
        }
        var energy = gridNode.getGrid().getEnergyService();
        return energy.isNetworkPowered() && (cost == 0
            || energy.extractAEPower(cost, Actionable.MODULATE, PowerMultiplier.ONE) >= cost - 1e-8);
    }

    static CableNavigationHelper attach(WheelchairEntity chair) {
        var box = chair.getBoundingBox().inflate(0.06);
        for (BlockPos p : BlockPos.betweenClosed(
            BlockPos.containing(box.minX, box.minY, box.minZ),
            BlockPos.containing(box.maxX, box.maxY, box.maxZ)
        )) {
            var part = cable(chair.level(), p);
            if (part == null || !powered(part, 0)) {
                continue;
            }
            var shape = chair.level().getBlockState(p).getCollisionShape(chair.level(), p);
            if (shape.toAabbs().stream().noneMatch(b -> b.move(p).intersects(box))) {
                continue;
            }
            var route = new CableNavigationHelper();
            route.node = p.immutable();
            route.wall = chair.getDirection();
            boolean column = part.isConnected(Direction.UP) || part.isConnected(Direction.DOWN);
            for (Direction d : Direction.Plane.HORIZONTAL) {
                if (part.isConnected(d)) {
                    column = false;
                }
            }
            route.start = route.anchor(route.node, column);
            if (!clear(chair, route.start)) {
                continue;
            }
            chair.setPos(route.start);
            chair.setVertical(column);
            return route;
        }
        return null;
    }

    private Vec3 anchor(BlockPos pos, boolean vertical) {
        var center = Vec3.atCenterOf(pos);
        return vertical ? center.relative(wall.getOpposite(), 0.82) : center.add(0, 0.32, 0);
    }

    private static boolean clear(WheelchairEntity chair, Vec3 point) {
        var level = chair.level();
        var box = chair.getBoundingBox().move(point.subtract(chair.position())).expandTowards(0, 0.78, 0).deflate(0.001);
        if (!level.getWorldBorder().isWithinBounds(box)) {
            return false;
        }
        for (var p : BlockPos.betweenClosed(
            BlockPos.containing(box.minX, box.minY, box.minZ),
            BlockPos.containing(box.maxX, box.maxY, box.maxZ)
        )) {
            if (!level.hasChunkAt(p)) {
                return false;
            }
            var state = level.getBlockState(p);
            if (state.isAir() || cable(level, p) != null) {
                continue;
            }
            for (var b : state.getCollisionShape(level, p).toAabbs()) {
                if (b.move(p).intersects(box)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean charge(Level level, double cost) {
        return powered(cable(level, node), cost);
    }

    private Direction choose(Level level, Vec3 wish, boolean backwards) {
        var part = cable(level, node);
        if (part == null) {
            return null;
        }
        Direction best = null;
        double score = -Double.MAX_VALUE;
        for (Direction d : Direction.values()) {
            if (!part.isConnected(d)) {
                continue;
            }
            var other = cable(level, node.relative(d));
            if (other == null || !other.isConnected(d.getOpposite())) {
                continue;
            }
            double dot = wish.dot(Vec3.atLowerCornerOf(d.getNormal()));
            if (d.getAxis().isVertical() && Math.abs(wish.y) < 0.2) {
                dot = ((d == Direction.UP) ^ backwards) ? 0.45 : -0.45;
            }
            if (d == previous) {
                dot += 0.15;
            }
            if (previous == null && dot < -0.8) {
                continue;
            }
            if (previous != null && d == previous.getOpposite() && backwards == reverse && dot < 0.85) {
                continue;
            }
            if (dot > score) {
                score = dot;
                best = d;
            }
        }
        return best;
    }

    Vec3 advance(WheelchairEntity chair, Vec3 wish, boolean backwards, double budget) {
        Vec3 velocity = Vec3.ZERO;
        while (budget > 1e-6) {
            if (edge == null) {
                edge = choose(chair.level(), wish, backwards);
                if (edge == null) {
                    break;
                }
                reverse = backwards;
                boolean vertical = edge.getAxis().isVertical();
                if (!vertical) {
                    wall = backwards ? edge.getOpposite() : edge;
                }
                end = anchor(node.relative(edge), vertical);
            }
            var next = cable(chair.level(), node.relative(edge));
            if (next == null || !next.isConnected(edge.getOpposite())) {
                break;
            }
            double step = Math.min(Math.min(0.24, budget), 1 - progress);
            Vec3 target = start.lerp(end, progress + step);
            if (!clear(chair, target)) {
                break;
            }
            chair.setVertical(edge.getAxis().isVertical());
            chair.setYRot(wall.toYRot());
            chair.setPos(target);
            velocity = Vec3.atLowerCornerOf(edge.getNormal()).scale(step).add(velocity);
            progress += step;
            budget -= step;
            if (progress >= 1 - 1e-6) {
                node = node.relative(edge);
                start = end;
                previous = edge;
                edge = null;
                progress = 0;
            }
        }
        return velocity;
    }
}
