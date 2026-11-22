package com.workshopcraft.nodeores.neoforge;

import com.workshopcraft.nodeores.client.ClusterRenderer;
import com.workshopcraft.nodeores.registry.NodeContent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public final class NodeOresNeoForgeClient {
    private NodeOresNeoForgeClient() {}

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(NodeContent.CLUSTER_ENTITY, context -> new ClusterRenderer());
    }
}
