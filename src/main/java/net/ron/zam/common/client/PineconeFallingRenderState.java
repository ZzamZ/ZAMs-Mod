package net.ron.zam.common.client;

import net.minecraft.client.renderer.entity.state.FallingBlockRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;

public class PineconeFallingRenderState extends FallingBlockRenderState {
    public final ItemStackRenderState pinecone = new ItemStackRenderState();

    public float rotationOffset;
    public float spinSpeed;
    public float tumbleSpeed;
    public float tilt;
}