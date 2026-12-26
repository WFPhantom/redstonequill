package com.wfphantom.redstonequill;

import com.wfphantom.redstonequill.detail.ModRenderers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class RedstoneQuillClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModelLoadingPlugin.register(context -> context.addModels(ModRenderers.TrackTer.registerModels()));
        BlockEntityRenderers.register(ModContent.TRACK_BLOCK_ENTITY, context -> new ModRenderers.TrackTer(id -> Minecraft.getInstance().getModelManager().getModel(id)));
    }
}