package it.dungeonsdrowned.client;

import it.dungeonsdrowned.DungeonsDrowned;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Modelli umanoidi con braccia e UV presi dalle texture di Minecraft Earth. */
public final class EarthZombieModels {
    public static final ModelLayerLocation BOULDERING =
            new ModelLayerLocation(DungeonsDrowned.id("bouldering_zombie"), "main");
    public static final ModelLayerLocation LOBBER =
            new ModelLayerLocation(DungeonsDrowned.id("lobber_zombie"), "main");

    /** Due braccia grosse, 5x14x4. */
    public static LayerDefinition bouldering() {
        MeshDefinition mesh = base();
        PartDefinition root = mesh.getRoot();
        part(root, "body", 16, 16, -4, 0, -2, 8, 12, 4, 0, 0);
        part(root, "right_arm", 40, 14, -4, -2, -2, 5, 14, 4, -5, 2);
        part(root, "left_arm", 16, 32, -1, -2, -2, 5, 14, 4, 5, 2);
        part(root, "right_leg", 0, 16, -2, 0, -2, 4, 12, 4, -1.9F, 12);
        part(root, "left_leg", 0, 34, -2, 0, -2, 4, 12, 4, 1.9F, 12);
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** Braccio destro grosso (quello che lancia), sinistro normale. */
    public static LayerDefinition lobber() {
        MeshDefinition mesh = base();
        PartDefinition root = mesh.getRoot();
        part(root, "body", 0, 32, -4, 0, -2, 8, 12, 4, 0, 0);
        part(root, "right_arm", 32, 32, -4, -2, -2, 5, 14, 4, -5, 2);
        part(root, "left_arm", 32, 16, -1, -2, -2, 4, 11, 4, 5, 2);
        part(root, "right_leg", 0, 16, -2, 0, -2, 4, 12, 4, -1.9F, 12);
        part(root, "left_leg", 16, 16, -2, 0, -2, 4, 12, 4, 1.9F, 12);
        return LayerDefinition.create(mesh, 64, 64);
    }

    private static MeshDefinition base() {
        MeshDefinition mesh = HumanoidModel.createMesh(CubeDeformation.NONE, 0.0F);
        // nessuno strato "cappello" in queste texture
        mesh.getRoot().getChild("head").addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        return mesh;
    }

    private static void part(PartDefinition root, String name, int u, int v,
                             float x, float y, float z, int width, int height, int depth,
                             float pivotX, float pivotY) {
        root.addOrReplaceChild(name,
                CubeListBuilder.create().texOffs(u, v).addBox(x, y, z, width, height, depth),
                PartPose.offset(pivotX, pivotY, 0));
    }
}
