package com.workshopcraft.nodeores.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.workshopcraft.nodeores.NodeOres;
import com.workshopcraft.nodeores.node.NodeClusterBlock;
import com.workshopcraft.nodeores.node.NodeClusterBlockEntity;
import com.workshopcraft.nodeores.node.NodeKind;
import com.workshopcraft.nodeores.node.NodeShapes;
import com.workshopcraft.nodeores.node.NodeStage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
//? if <26.1 {
/*import net.minecraft.client.renderer.RenderType;
*///?}
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.BlockState;

//? if >=26.1 {
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
//?} else {
/*import net.minecraft.client.renderer.MultiBufferSource;
*///?}

//? if >=26.1 {
public final class ClusterRenderer implements BlockEntityRenderer<NodeClusterBlockEntity, ClusterRenderer.State> {
    public static final class State extends BlockEntityRenderState {
        public NodeKind kind = NodeKind.ROCKY;
        public NodeStage stage = NodeStage.NUB;
        public String texture = "";
        public int tint = -1;
    }

    @Override
    public State createRenderState() {
        return new State();
    }

    @Override
    public void extractRenderState(NodeClusterBlockEntity be, State state, float partialTick, Vec3 camera, net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay crumbling) {
        BlockEntityRenderState.extractBase(be, state, crumbling);
        BlockState block = be.getBlockState();
        if (block.getBlock() instanceof NodeClusterBlock) {
            state.kind = block.getValue(NodeClusterBlock.KIND);
            state.stage = block.getValue(NodeClusterBlock.STAGE);
        }
        state.texture = be.texture();
        state.tint = be.tint();
    }

    @Override
    public void submit(State state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.kind != NodeKind.CUSTOM && state.kind != NodeKind.CUSTOM_CRYSTAL) return;
        int light = state.lightCoords;
        collector.submitCustomGeometry(pose, net.minecraft.client.renderer.rendertype.RenderTypes.entitySolid(TextureAtlas.LOCATION_BLOCKS), (quad, consumer) ->
                draw(state.kind, state.stage, state.texture, state.tint, consumer, quad, light, OverlayTexture.NO_OVERLAY));
    }
//?} else {
/*public final class ClusterRenderer implements BlockEntityRenderer<NodeClusterBlockEntity> {
    @Override
    public void render(NodeClusterBlockEntity be, float partialTick, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        BlockState block = be.getBlockState();
        if (!(block.getBlock() instanceof NodeClusterBlock)) return;
        NodeKind kind = block.getValue(NodeClusterBlock.KIND);
        draw(kind, block.getValue(NodeClusterBlock.STAGE), be.texture(), be.tint(), buffers.getBuffer(RenderType.solid()), pose.last(), light, overlay);
    }
*///?}

    private static void draw(NodeKind kind, NodeStage stage, String texture, int tint, VertexConsumer consumer, PoseStack.Pose pose, int light, int overlay) {
        if (kind != NodeKind.CUSTOM && kind != NodeKind.CUSTOM_CRYSTAL) return;
        TextureAtlasSprite sprite = sprite(texture, NodeShapes.crystalShape(kind));
        int rgb = tint >= 0 ? tint : 0xFFFFFF;
        int red = (rgb >> 16) & 255;
        int green = (rgb >> 8) & 255;
        int blue = rgb & 255;
        for (int[] box : NodeShapes.clusterBoxes(kind, stage)) {
            box(consumer, pose, sprite, box, red, green, blue, light, overlay);
        }
    }

    private static void box(VertexConsumer consumer, PoseStack.Pose pose, TextureAtlasSprite sprite, int[] box, int red, int green, int blue, int light, int overlay) {
        float x1 = box[0] / 16.0F;
        float y1 = box[1] / 16.0F;
        float z1 = box[2] / 16.0F;
        float x2 = box[3] / 16.0F;
        float y2 = box[4] / 16.0F;
        float z2 = box[5] / 16.0F;
        float u1 = sprite.getU(box[0]);
        float u2 = sprite.getU(box[3]);
        float uz1 = sprite.getU(box[2]);
        float uz2 = sprite.getU(box[5]);
        float top = sprite.getV(16 - box[4]);
        float bottom = sprite.getV(16 - box[1]);
        float v1 = sprite.getV(box[2]);
        float v2 = sprite.getV(box[5]);
        vertex(consumer, pose, x1, y2, z1, u1, v1, red, green, blue, light, overlay, 0, 1, 0);
        vertex(consumer, pose, x1, y2, z2, u1, v2, red, green, blue, light, overlay, 0, 1, 0);
        vertex(consumer, pose, x2, y2, z2, u2, v2, red, green, blue, light, overlay, 0, 1, 0);
        vertex(consumer, pose, x2, y2, z1, u2, v1, red, green, blue, light, overlay, 0, 1, 0);
        vertex(consumer, pose, x2, y1, z1, u2, bottom, red, green, blue, light, overlay, 0, 0, -1);
        vertex(consumer, pose, x2, y2, z1, u2, top, red, green, blue, light, overlay, 0, 0, -1);
        vertex(consumer, pose, x1, y2, z1, u1, top, red, green, blue, light, overlay, 0, 0, -1);
        vertex(consumer, pose, x1, y1, z1, u1, bottom, red, green, blue, light, overlay, 0, 0, -1);
        vertex(consumer, pose, x1, y1, z2, u1, bottom, red, green, blue, light, overlay, 0, 0, 1);
        vertex(consumer, pose, x1, y2, z2, u1, top, red, green, blue, light, overlay, 0, 0, 1);
        vertex(consumer, pose, x2, y2, z2, u2, top, red, green, blue, light, overlay, 0, 0, 1);
        vertex(consumer, pose, x2, y1, z2, u2, bottom, red, green, blue, light, overlay, 0, 0, 1);
        vertex(consumer, pose, x1, y1, z1, uz1, bottom, red, green, blue, light, overlay, -1, 0, 0);
        vertex(consumer, pose, x1, y2, z1, uz1, top, red, green, blue, light, overlay, -1, 0, 0);
        vertex(consumer, pose, x1, y2, z2, uz2, top, red, green, blue, light, overlay, -1, 0, 0);
        vertex(consumer, pose, x1, y1, z2, uz2, bottom, red, green, blue, light, overlay, -1, 0, 0);
        vertex(consumer, pose, x2, y1, z2, uz2, bottom, red, green, blue, light, overlay, 1, 0, 0);
        vertex(consumer, pose, x2, y2, z2, uz2, top, red, green, blue, light, overlay, 1, 0, 0);
        vertex(consumer, pose, x2, y2, z1, uz1, top, red, green, blue, light, overlay, 1, 0, 0);
        vertex(consumer, pose, x2, y1, z1, uz1, bottom, red, green, blue, light, overlay, 1, 0, 0);
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int red, int green, int blue, int light, int overlay, float nx, float ny, float nz) {
        //? if >=1.21 {
        consumer.addVertex(pose, x, y, z).setColor(red, green, blue, 255).setUv(u, v).setOverlay(overlay).setLight(light).setNormal(pose, nx, ny, nz);
        //?} else {
        /*consumer.vertex(pose.pose(), x, y, z).color(red, green, blue, 255).uv(u, v).overlayCoords(overlay).uv2(light).normal(pose.normal(), nx, ny, nz).endVertex();
        *///?}
    }

    private static TextureAtlasSprite sprite(String texture, boolean crystal) {
        Identifier fallback = NodeOres.id(crystal ? "block/cluster_custom_crystal" : "block/cluster_custom");
        //? if >=26.1 {
        var atlas = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(TextureAtlas.LOCATION_BLOCKS);
        //?} else {
        /*var atlas = Minecraft.getInstance().getModelManager().getAtlas(TextureAtlas.LOCATION_BLOCKS);
        *///?}
        Identifier wanted = NodeOres.parse(texture);
        if (wanted == null) return atlas.getSprite(fallback);
        TextureAtlasSprite found = atlas.getSprite(wanted);
        Identifier name = found.contents().name();
        if (name == null || !name.equals(wanted)) return atlas.getSprite(fallback);
        return found;
    }
}
