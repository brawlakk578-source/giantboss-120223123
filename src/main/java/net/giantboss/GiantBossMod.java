package net.giantboss;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class GiantBossMod implements ModInitializer {
    public static final String MOD_ID = "giantboss";

    public static final EntityType<MegaZombieEntity> MEGA_ZOMBIE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "mega_zombie"),
            EntityType.Builder.of(MegaZombieEntity::new, MobCategory.MONSTER)
                    .sized(3.6f, 12.0f)
                    .build("mega_zombie")
    );

    public static final Item MEGA_ZOMBIE_SPAWN_EGG = Registry.register(
            BuiltInRegistries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, "mega_zombie_spawn_egg"),
            new SpawnEggItem(MEGA_ZOMBIE, 0x1E4D2B, 0x9B111E, new Item.Properties())
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(MEGA_ZOMBIE, MegaZombieEntity.createMegaZombieAttributes());
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(content ->
                content.accept(MEGA_ZOMBIE_SPAWN_EGG)
        );
    }
}
