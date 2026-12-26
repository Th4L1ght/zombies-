package it.dungeonsdrowned.client;

import it.dungeonsdrowned.DungeonsDrowned;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class DungeonsDrownedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRenderers.register(DungeonsDrowned.DARK_DROWNED,
                context -> new VariantDrownedRenderer(context, "dark_drowned"));
        EntityRenderers.register(DungeonsDrowned.PALE_DROWNED,
                context -> new VariantDrownedRenderer(context, "pale_drowned"));
    }
}
