package it.dungeonsdrowned.client;

import it.dungeonsdrowned.DungeonsDrowned;
import it.dungeonsdrowned.EarthZombies;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class DungeonsDrownedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLayerRegistry.registerModelLayer(EarthZombieModels.BOULDERING, EarthZombieModels::bouldering);
        ModelLayerRegistry.registerModelLayer(EarthZombieModels.LOBBER, EarthZombieModels::lobber);
        EntityRenderers.register(EarthZombies.BOULDERING,
                context -> new EarthZombieRenderer<>(context, EarthZombieModels.BOULDERING, "bouldering_zombie"));
        EntityRenderers.register(EarthZombies.LOBBER,
                context -> new EarthZombieRenderer<>(context, EarthZombieModels.LOBBER, "lobber_zombie"));
        EntityRenderers.register(EarthZombies.ROTTEN_FLESH, ThrownItemRenderer::new);
        EntityRenderers.register(DungeonsDrowned.DARK_DROWNED,
                context -> new VariantDrownedRenderer(context, "dark_drowned"));
        EntityRenderers.register(DungeonsDrowned.PALE_DROWNED,
                context -> new VariantDrownedRenderer(context, "pale_drowned"));
    }
}
