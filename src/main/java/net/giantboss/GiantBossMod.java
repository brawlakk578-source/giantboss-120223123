package net.giantboss;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class GiantBossMod implements ModInitializer {
    public static final String MOD_ID = "giantboss";

    public static final EntityType<MegaZombieEntity> MEGA_ZOMBIE = Registry.register(
            Registries.ENTITY_TYPE,
            new Identifier(MOD_ID, "mega_zombie"),
            FabricEntityTypeBuilder.create(SpawnGroup.MONSTER, MegaZombieEntity::new)
                    .dimensions(EntityDimensions.fixed(3.6f, 12.0f))
                    .build()
    );

    public static final Item MEGA_ZOMBIE_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            new Identifier(MOD_ID, "mega_zombie_spawn_egg"),
            new SpawnEggItem(MEGA_ZOMBIE, 0x1E4D2B, 0x9B111E, new FabricItemSettings())
    );

    @Override
    public void onInitialize() {
        FabricDefaultAttributeRegistry.register(MEGA_ZOMBIE, MegaZombieEntity.createMegaZombieAttributes());
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(content ->
                content.add(MEGA_ZOMBIE_SPAWN_EGG)
        );
    }
}
