package it.dungeonsdrowned.client;

import it.dungeonsdrowned.DungeonsDrowned;
import net.minecraft.client.renderer.entity.DrownedRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.layers.DrownedOuterLayer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class VariantDrownedRenderer extends DrownedRenderer {
    private final Identifier texture;

    public VariantDrownedRenderer(EntityRendererProvider.Context context, String name) {
        super(context);
        this.texture = DungeonsDrowned.id("textures/entity/" + name + ".png");
        // Lo strato esterno vanilla (verde) coprirebbe la nuova texture
        this.layers.removeIf(layer -> layer instanceof DrownedOuterLayer);
    }

    @Override
    public Identifier getTextureLocation(ZombieRenderState state) {
        return this.texture;
    }
}
