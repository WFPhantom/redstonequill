package com.wfphantom.redstonequill;

import com.wfphantom.redstonequill.detail.ModRenderers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;

@Mod(value = Constants.MODID, dist = Dist.CLIENT)
public class RedstoneQuillClient {
    public RedstoneQuillClient(IEventBus bus) {
        bus.addListener(RedstoneQuillClient::onRegisterRenderers);
        bus.addListener(RedstoneQuillClient::onRegisterModels);
    }

    private static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModContent.TRACK_BLOCK_ENTITY, context -> new ModRenderers.TrackTer(id -> Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.standalone(id))));
    }

    private static void onRegisterModels(ModelEvent.RegisterAdditional event) {
        ModRenderers.TrackTer.registerModels().forEach(id -> event.register(ModelResourceLocation.standalone(id)));
    }
}