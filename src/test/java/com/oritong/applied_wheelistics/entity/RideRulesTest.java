package com.oritong.applied_wheelistics.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class RideRulesTest {
    @Test void cardCapacityAndSpeedAreBounded() {
        assertEquals(0, RideRules.cards(-1));
        assertEquals(4, RideRules.cards(50));
        assertEquals(5.612 / 20, RideRules.speed(false, 0), 1e-9);
        assertEquals(5.612 / 20 * 1.8, RideRules.speed(false, 4), 1e-9);
    }
    @Test void ejectionAndHealthStaySafe() {
        assertFalse(RideRules.eject(0.54, 0.55));
        assertTrue(RideRules.eject(0.55, 0.55));
        assertEquals(1, RideRules.landingHealth(8, 100));
        assertEquals(3, RideRules.landingHealth(8, 1));
    }
    @Test void modesCycle() {
        assertEquals(0, RideRules.nextMode(2));
        assertEquals(2, RideRules.nextMode(1));
    }
}
