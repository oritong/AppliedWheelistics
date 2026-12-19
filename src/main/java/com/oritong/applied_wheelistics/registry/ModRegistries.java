package com.oritong.applied_wheelistics.registry;

import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.item.WheelchairItem;
import com.oritong.applied_wheelistics.menu.WheelchairMenu;
import com.oritong.chocomocha_core.api.registry.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.*;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import static com.oritong.applied_wheelistics.AppliedWheelistics.ID;

public final class ModRegistries {
    private static final ModRegistry<Item> ITEMS = ChocoRegistries.items(ID);
    private static final ModRegistry<EntityType<?>> ENTITIES = ChocoRegistries.of(Registries.ENTITY_TYPE, ID);
    private static final ModRegistry<MenuType<?>> MENUS = ChocoRegistries.of(Registries.MENU, ID);
    public static final RegistryEntry<WheelchairItem> ITEM = ITEMS.register("wheelchair", WheelchairItem::new);
    public static final RegistryEntry<EntityType<WheelchairEntity>> CHAIR = ENTITIES.register("wheelchair",
        () -> EntityType.Builder.<WheelchairEntity>of(WheelchairEntity::new, MobCategory.MISC)
            .sized(0.98f, 1.05f).clientTrackingRange(10).updateInterval(1).build(ID + ":wheelchair"));
    public static final RegistryEntry<MenuType<WheelchairMenu>> MENU = MENUS.register("wheelchair",
        () -> IMenuTypeExtension.create(WheelchairMenu::new));

    public static void register(IEventBus bus) {
        ITEMS.register();
        ENTITIES.register();
        MENUS.register();
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) event.accept(ITEM.get());
        });
    }
}
