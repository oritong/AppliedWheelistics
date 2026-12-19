package com.oritong.applied_wheelistics.registry;

import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.item.WheelchairItem;
import com.oritong.applied_wheelistics.menu.WheelchairMenu;
import com.oritong.chocomocha_core.api.registry.ChocoRegistries;
import com.oritong.chocomocha_core.api.registry.ModRegistry;
import com.oritong.chocomocha_core.api.registry.RegistryEntry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;

import static com.oritong.applied_wheelistics.AppliedWheelistics.ID;

public final class ModRegistries {
    private static final ModRegistry<Item> ITEMS = ChocoRegistries.items(ID);
    private static final ModRegistry<EntityType<?>> ENTITIES = ChocoRegistries.of(Registries.ENTITY_TYPE, ID);
    private static final ModRegistry<MenuType<?>> MENUS = ChocoRegistries.of(Registries.MENU, ID);

    public static final RegistryEntry<WheelchairItem> ITEM = ITEMS.register("wheelchair", WheelchairItem::new);
    public static final RegistryEntry<EntityType<WheelchairEntity>> CHAIR = ENTITIES.register("wheelchair",
        () -> EntityType.Builder.<WheelchairEntity>of(WheelchairEntity::new, MobCategory.MISC)
            .sized(0.98F, 1.05F)
            .clientTrackingRange(10)
            .updateInterval(1)
            .build(ID + ":wheelchair"));
    public static final RegistryEntry<MenuType<WheelchairMenu>> MENU = MENUS.register("wheelchair",
        () -> IForgeMenuType.create(WheelchairMenu::new));

    private ModRegistries() {
    }

    public static void register(IEventBus modBus) {
        ITEMS.register();
        ENTITIES.register();
        MENUS.register();
        modBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                event.accept(ITEM.get());
            }
        });
    }
}
