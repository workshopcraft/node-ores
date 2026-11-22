package com.workshopcraft.nodeores.forge;

import com.workshopcraft.nodeores.client.ClusterRenderer;
import com.workshopcraft.nodeores.registry.NodeContent;
import net.minecraftforge.client.event.EntityRenderersEvent;

public final class NodeOresForgeClient {
    private NodeOresForgeClient() {}

    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(NodeContent.CLUSTER_ENTITY, context -> new ClusterRenderer());
    }
}
