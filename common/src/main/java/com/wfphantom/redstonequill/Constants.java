package com.wfphantom.redstonequill;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

public final class Constants {
    // TODO: Make work with shaders (emissive texture)
    // TODO: Make redstone unplacable with config
    // TODO: Check why redstone is not updating properly
    // TODO: Color code lines (configurable)
    // TODO: Maybe add a config for people to choose quill over brush and viceversa
    public static final String MODID = "redstonequill";
    public static final Logger LOGGER = LogUtils.getLogger();

    private Constants() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}