package it.dungeonsdrowned;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.zombie.Drowned;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;

public class DungeonsDrowned implements ModInitializer {
    public static final String MOD_ID = "dungeonsdrowned";

    // Vita (il drowned normale ne ha 20, cioe' 10 cuori)
    private static final double DARK_HEALTH = 26.0;
    private static final double PALE_HEALTH = 30.0;

    public static final EntityType<DarkDrowned> DARK_DROWNED = register("dark_drowned", DarkDrowned::new);
    public static final EntityType<PaleDrowned> PALE_DROWNED = register("pale_drowned", PaleDrowned::new);

    @Override
    public void onInitialize() {
        EarthZombies.init();
        setup(DARK_DROWNED, "dark_drowned", DARK_HEALTH);
        setup(PALE_DROWNED, "pale_drowned", PALE_HEALTH);
    }

    private static <T extends Drowned> EntityType<T> register(String name, EntityType.EntityFactory<T> factory) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id(name));
        // Stesse dimensioni del drowned vanilla
        EntityType<T> type = EntityType.Builder.of(factory, MobCategory.MONSTER)
                .sized(0.6F, 1.95F)
                .eyeHeight(1.74F)
                .passengerAttachments(2.0125F)
                .ridingOffset(-0.7F)
                .clientTrackingRange(8)
                .notInPeaceful()
                .build(key);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
    }

    private static <T extends Drowned> void setup(EntityType<T> type, String name, double health) {
        FabricDefaultAttributeRegistry.register(type,
                Drowned.createAttributes().add(Attributes.MAX_HEALTH, health));

        // Stesse condizioni di spawn del drowned vanilla (acqua, buio, profondita')
        SpawnPlacements.register(type, SpawnPlacementTypes.IN_WATER, Heightmap.Types.OCEAN_FLOOR,
                (t, level, reason, pos, random) ->
                        Drowned.checkDrownedSpawnRules(EntityTypes.DROWNED, level, reason, pos, random));

        // Stessi biomi, pesi e gruppi del drowned vanilla 26.3
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(
                        Biomes.OCEAN, Biomes.DEEP_OCEAN, Biomes.COLD_OCEAN, Biomes.DEEP_COLD_OCEAN,
                        Biomes.FROZEN_OCEAN, Biomes.DEEP_FROZEN_OCEAN, Biomes.LUKEWARM_OCEAN,
                        Biomes.DEEP_LUKEWARM_OCEAN, Biomes.WARM_OCEAN),
                MobCategory.MONSTER, type, 5, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER),
                MobCategory.MONSTER, type, 100, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.FROZEN_RIVER),
                MobCategory.MONSTER, type, 1, 1, 1);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.DRIPSTONE_CAVES),
                MobCategory.MONSTER, type, 95, 4, 4);

        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, id(name + "_spawn_egg"));
        Item egg = Registry.register(BuiltInRegistries.ITEM, eggKey,
                new SpawnEggItem(new Item.Properties().spawnEgg(type).setId(eggKey)));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(egg));
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
