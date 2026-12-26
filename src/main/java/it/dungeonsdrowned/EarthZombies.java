package it.dungeonsdrowned;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.levelgen.Heightmap;

public final class EarthZombies {
    // Peso di spawn: lo zombie vanilla ha circa 95, quindi queste varianti sono piu' rare
    private static final int SPAWN_WEIGHT = 20;

    public static final EntityType<BoulderingZombie> BOULDERING =
            zombie("bouldering_zombie", BoulderingZombie::new);
    public static final EntityType<LobberZombie> LOBBER =
            zombie("lobber_zombie", LobberZombie::new);
    public static final EntityType<RottenFleshProjectile> ROTTEN_FLESH = register("rotten_flesh_projectile",
            EntityType.Builder.<RottenFleshProjectile>of(RottenFleshProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10));

    private static <T extends EarthZombie> EntityType<T> zombie(String name, EntityType.EntityFactory<T> factory) {
        return register(name, EntityType.Builder.of(factory, MobCategory.MONSTER)
                .sized(0.6F, 1.95F).eyeHeight(1.74F).passengerAttachments(2.0125F)
                .ridingOffset(-0.7F).clientTrackingRange(8).notInPeaceful());
    }

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(
            String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, DungeonsDrowned.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void init() {
        setup(BOULDERING, "bouldering_zombie");
        setup(LOBBER, "lobber_zombie");
    }

    private static <T extends EarthZombie> void setup(EntityType<T> type, String name) {
        // 20 di vita e 3 di danno, come lo zombie normale
        FabricDefaultAttributeRegistry.register(type, Zombie.createAttributes());
        SpawnPlacements.register(type, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.spawnsOneOf(EntityTypes.ZOMBIE),
                MobCategory.MONSTER, type, SPAWN_WEIGHT, 1, 2);

        ResourceKey<Item> eggKey = ResourceKey.create(Registries.ITEM, DungeonsDrowned.id(name + "_spawn_egg"));
        Item egg = Registry.register(BuiltInRegistries.ITEM, eggKey,
                new SpawnEggItem(new Item.Properties().spawnEgg(type).setId(eggKey)));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register(entries -> entries.accept(egg));
    }
}
