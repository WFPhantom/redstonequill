package com.wfphantom.redstonequill.plugins;

import com.wfphantom.redstonequill.blocks.RedstoneTrack;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class JadePlugin implements IWailaPlugin {
    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(JadeComponentProvider.INSTANCE, RedstoneTrack.RedstoneTrackBlock.class);
    }
}