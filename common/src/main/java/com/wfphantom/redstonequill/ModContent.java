package com.wfphantom.redstonequill;

import com.wfphantom.redstonequill.blocks.RedstoneTrack;
import com.wfphantom.redstonequill.items.RedstoneQuillItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.BiConsumer;

public final class ModContent {
    public static RedstoneTrack.RedstoneTrackBlock TRACK_BLOCK;
    public static BlockEntityType<RedstoneTrack.TrackBlockEntity> TRACK_BLOCK_ENTITY;
    public static RedstoneQuillItem QUILL_ITEM;

    private ModContent() {
    }

    public static void registerBlocks(BiConsumer<ResourceLocation, Block> registry) {
        TRACK_BLOCK = new RedstoneTrack.RedstoneTrackBlock(BlockBehaviour.Properties.of().noCollission().instabreak().dynamicShape().randomTicks());
        registry.accept(Constants.id("track"), TRACK_BLOCK);
    }

    public static void registerItems(BiConsumer<ResourceLocation, Item> registry) {
        QUILL_ITEM = new RedstoneQuillItem(new Item.Properties().stacksTo(1));
        registry.accept(Constants.id("quill"), QUILL_ITEM);
    }

    public static void registerBlockEntities(BiConsumer<ResourceLocation, BlockEntityType<?>> registry, BlockEntityType<RedstoneTrack.TrackBlockEntity> trackType) {
        TRACK_BLOCK_ENTITY = trackType;
        registry.accept(Constants.id("track"), TRACK_BLOCK_ENTITY);
    }
}