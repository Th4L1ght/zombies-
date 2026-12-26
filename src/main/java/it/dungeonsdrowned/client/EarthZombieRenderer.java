package it.dungeonsdrowned.client;

import it.dungeonsdrowned.DungeonsDrowned;
import it.dungeonsdrowned.EarthZombie;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class EarthZombieRenderer<T extends EarthZombie>
        extends HumanoidMobRenderer<T, ZombieRenderState, ZombieModel<ZombieRenderState>> {
    private final Identifier texture;

    public EarthZombieRenderer(EntityRendererProvider.Context context, ModelLayerLocation layer, String name) {
        super(context, new ZombieModel<>(context.bakeLayer(layer)), 0.5F);
        this.texture = DungeonsDrowned.id("textures/entity/" + name + ".png");
    }

    @Override
    public ZombieRenderState createRenderState() {
        return new ZombieRenderState();
    }

    @Override
    public void extractRenderState(T entity, ZombieRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.isAggressive = entity.isAggressive();
    }

    @Override
    public Identifier getTextureLocation(ZombieRenderState state) {
        return this.texture;
    }
}
