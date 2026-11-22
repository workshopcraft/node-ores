package com.workshopcraft.nodeores.fabric;

import com.workshopcraft.nodeores.client.ClusterRenderer;
import com.workshopcraft.nodeores.registry.NodeContent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;

public final class NodeOresFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRendererRegistry.register(NodeContent.CLUSTER_ENTITY, context -> new ClusterRenderer());
    }
}
