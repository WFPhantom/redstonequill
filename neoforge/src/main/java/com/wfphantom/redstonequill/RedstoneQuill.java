package com.wfphantom.redstonequill;

import com.wfphantom.redstonequill.blocks.RedstoneTrack;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MODID)
public class RedstoneQuill {
    public RedstoneQuill(IEventBus bus) {
        bus.addListener(RedstoneQuill::onRegister);
        bus.addListener(RedstoneQuill::onBuildCreativeTabContents);
    }

    private static void onRegister(RegisterEvent event) {
        event.register(Registries.BLOCK, registry -> ModContent.registerBlocks(registry::register));
        event.register(Registries.ITEM, registry -> ModContent.registerItems(registry::register));
        event.register(Registries.BLOCK_ENTITY_TYPE, registry -> ModContent.registerBlockEntities(registry::register, BlockEntityType.Builder.of(RedstoneTrack.TrackBlockEntity::new, ModContent.TRACK_BLOCK).build(null)));
    }

    private static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) event.accept(ModContent.QUILL_ITEM);
    }
}