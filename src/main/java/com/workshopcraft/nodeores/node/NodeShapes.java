package com.workshopcraft.nodeores.node;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class NodeShapes {
    private static final VoxelShape[] BASE = new VoxelShape[] {
            boxes(new int[][] {{0, 0, 0, 16, 14, 16}, {1, 14, 1, 16, 16, 16}}),
            boxes(new int[][] {{0, 0, 0, 16, 14, 16}, {0, 14, 1, 15, 16, 16}}),
            boxes(new int[][] {{0, 0, 0, 16, 14, 16}, {1, 14, 0, 16, 16, 15}}),
            boxes(new int[][] {{0, 0, 0, 16, 14, 16}, {0, 14, 0, 15, 16, 15}})
    };

    private static final int[][][] ORE = {
            {{6, 0, 6, 10, 4, 10}},
            {{4, 0, 4, 12, 6, 12}},
            {{2, 0, 2, 14, 8, 14}}
    };
    private static final int[][][] CRYSTAL = {
            {{7, 0, 7, 9, 7, 9}},
            {{6, 0, 6, 10, 12, 10}},
            {{5, 0, 5, 8, 14, 8}, {9, 0, 8, 12, 9, 11}, {7, 0, 10, 10, 11, 13}}
    };
    private static final VoxelShape[] ORE_SHAPE = shapes(ORE);
    private static final VoxelShape[] CRYSTAL_SHAPE = shapes(CRYSTAL);

    private NodeShapes() {}

    public static VoxelShape base(NodeCorner corner) {
        return BASE[corner.ordinal()];
    }

    public static boolean crystalShape(NodeKind kind) {
        return kind == NodeKind.CRYSTAL || kind == NodeKind.CUSTOM_CRYSTAL;
    }

    public static int[][] clusterBoxes(NodeKind kind, NodeStage stage) {
        return (crystalShape(kind) ? CRYSTAL : ORE)[stage.ordinal()];
    }

    public static VoxelShape cluster(NodeKind kind, NodeStage stage) {
        return (crystalShape(kind) ? CRYSTAL_SHAPE : ORE_SHAPE)[stage.ordinal()];
    }

    private static VoxelShape[] shapes(int[][][] boxes) {
        VoxelShape[] out = new VoxelShape[boxes.length];
        for (int i = 0; i < boxes.length; i++) out[i] = boxes(boxes[i]);
        return out;
    }

    private static VoxelShape boxes(int[][] coords) {
        VoxelShape shape = Block.box(coords[0][0], coords[0][1], coords[0][2], coords[0][3], coords[0][4], coords[0][5]);
        for (int i = 1; i < coords.length; i++) {
            int[] c = coords[i];
            shape = Shapes.or(shape, Block.box(c[0], c[1], c[2], c[3], c[4], c[5]));
        }
        return shape;
    }
}
