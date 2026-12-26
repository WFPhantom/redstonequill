package com.wfphantom.redstonequill;

import com.wfphantom.redstonequill.blocks.RedstoneTrack;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class RedstoneQuill implements ModInitializer {
    @Override
    public void onInitialize() {
        ModContent.registerBlocks((id, block) -> Registry.register(BuiltInRegistries.BLOCK, id, block));
        ModContent.registerItems((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ModContent.registerBlockEntities((id, type) -> Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id, type), BlockEntityType.Builder.of(RedstoneTrack.TrackBlockEntity::new, ModContent.TRACK_BLOCK).build(null));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(entries -> entries.accept(ModContent.QUILL_ITEM));
    }
}