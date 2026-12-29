package com.echoesoftheend.registry;

import com.echoesoftheend.EndEchoes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModContent {
    private ModContent() {}
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(EndEchoes.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(EndEchoes.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EndEchoes.MOD_ID);

    private static DeferredBlock<Block> block(String id, java.util.function.UnaryOperator<net.minecraft.world.level.block.state.BlockBehaviour.Properties> properties) {
        return BLOCKS.registerSimpleBlock(id, properties);
    }

    public static final DeferredBlock<Block> VOID_CRYSTAL_BLOCK = block("void_crystal_block", p -> p.destroyTime(3F).explosionResistance(6F).sound(SoundType.AMETHYST).lightLevel(s -> 7));
    public static final DeferredBlock<Block> CRYSTALLIZED_END_STONE = block("crystallized_end_stone", p -> p.destroyTime(3F).explosionResistance(9F).sound(SoundType.STONE));
    public static final DeferredBlock<Block> LUMINOUS_CRYSTAL_MOSS = block("luminous_crystal_moss", p -> p.destroyTime(.4F).sound(SoundType.MOSS).lightLevel(s -> 5));
    public static final DeferredBlock<Block> ABYSSAL_STONE = block("abyssal_stone", p -> p.destroyTime(3.5F).explosionResistance(10F).sound(SoundType.DEEPSLATE));
    public static final DeferredBlock<Block> PULSING_OBSIDIAN = block("pulsing_obsidian", p -> p.destroyTime(8F).explosionResistance(1200F).sound(SoundType.GLASS).lightLevel(s -> 4));
    public static final DeferredBlock<Block> ASTER_BRICKS = block("aster_bricks", p -> p.destroyTime(2.5F).explosionResistance(8F).sound(SoundType.STONE));
    public static final DeferredBlock<Block> FLOATING_STONE = block("floating_stone", p -> p.destroyTime(2F).explosionResistance(6F).sound(SoundType.AMETHYST));
    public static final DeferredBlock<Block> CORRUPTED_SOIL = block("corrupted_soil", p -> p.destroyTime(.7F).sound(SoundType.ROOTED_DIRT));
    public static final DeferredBlock<Block> FROST_END_STONE = block("frost_end_stone", p -> p.destroyTime(3F).explosionResistance(8F).sound(SoundType.GLASS));
    public static final DeferredBlock<Block> CRYSTAL_TREE_LOG = block("crystal_tree_log", p -> p.destroyTime(2F).sound(SoundType.WOOD));
    public static final DeferredBlock<Block> CRYSTAL_TREE_PLANKS = block("crystal_tree_planks", p -> p.destroyTime(2F).sound(SoundType.WOOD));
    public static final DeferredBlock<Block> VOID_LANTERN = block("void_lantern", p -> p.destroyTime(3F).sound(SoundType.LANTERN).lightLevel(s -> 15));
    public static final DeferredBlock<Block> SPORE_POD = block("spore_pod", p -> p.destroyTime(.5F).sound(SoundType.CROP));
    public static final DeferredBlock<Block> FROST_CRYSTAL = block("frost_crystal", p -> p.destroyTime(1F).sound(SoundType.AMETHYST).lightLevel(s -> 8));

    private static void blockItem(String id, DeferredBlock<Block> target) { ITEMS.registerSimpleBlockItem(id, target); }
    static {
        blockItem("void_crystal_block", VOID_CRYSTAL_BLOCK);
        blockItem("crystallized_end_stone", CRYSTALLIZED_END_STONE);
        blockItem("luminous_crystal_moss", LUMINOUS_CRYSTAL_MOSS);
        blockItem("abyssal_stone", ABYSSAL_STONE);
        blockItem("pulsing_obsidian", PULSING_OBSIDIAN);
        blockItem("aster_bricks", ASTER_BRICKS);
        blockItem("floating_stone", FLOATING_STONE);
        blockItem("corrupted_soil", CORRUPTED_SOIL);
        blockItem("frost_end_stone", FROST_END_STONE);
        blockItem("crystal_tree_log", CRYSTAL_TREE_LOG);
        blockItem("crystal_tree_planks", CRYSTAL_TREE_PLANKS);
        blockItem("void_lantern", VOID_LANTERN);
        blockItem("spore_pod", SPORE_POD);
        blockItem("frost_crystal", FROST_CRYSTAL);
    }

    public static final DeferredItem<Item> VOID_CRYSTAL = ITEMS.registerSimpleItem("void_crystal");
    public static final DeferredItem<Item> CRYSTAL_DUST = ITEMS.registerSimpleItem("crystal_dust");
    public static final DeferredItem<Item> CRYSTAL_CORE = ITEMS.registerSimpleItem("crystal_core");
    public static final DeferredItem<Item> ABYSSAL_INGOT = ITEMS.registerSimpleItem("abyssal_ingot");
    public static final DeferredItem<Item> ANCIENT_ALLOY = ITEMS.registerSimpleItem("ancient_alloy");
    public static final DeferredItem<Item> FROST_SILVER = ITEMS.registerSimpleItem("frost_silver");
    public static final DeferredItem<Item> CORRUPT_CORE = ITEMS.registerSimpleItem("corrupt_core");
    public static final DeferredItem<Item> LIVING_FIBER = ITEMS.registerSimpleItem("living_fiber");
    public static final DeferredItem<Item> CRYSTAL_HEART = ITEMS.registerSimpleItem("crystal_heart");
    public static final DeferredItem<Item> ECHO_DUST = ITEMS.registerSimpleItem("echo_dust");
    public static final DeferredItem<Item> ASTER_SIGIL = ITEMS.registerSimpleItem("aster_sigil");
    public static final DeferredItem<Item> PRISMA_SHARD = ITEMS.registerSimpleItem("prisma_shard");
    public static final DeferredItem<Item> VOID_ESSENCE = ITEMS.registerSimpleItem("void_essence");
    public static final DeferredItem<Item> GLACIAL_MEMBRANE = ITEMS.registerSimpleItem("glacial_membrane");
    public static final DeferredItem<Item> HUNTER_FANG = ITEMS.registerSimpleItem("hunter_fang");

    public static final java.util.function.Supplier<CreativeModeTab> ECHOES_TAB = CREATIVE_TABS.register("echoes_tab", () ->
        CreativeModeTab.builder().title(Component.translatable("itemGroup.endechoes.echoes_tab"))
            .icon(() -> new ItemStack(VOID_CRYSTAL.get()))
            .displayItems((parameters, output) -> {
                output.accept(VOID_CRYSTAL_BLOCK); output.accept(CRYSTALLIZED_END_STONE);
                output.accept(LUMINOUS_CRYSTAL_MOSS); output.accept(ABYSSAL_STONE);
                output.accept(PULSING_OBSIDIAN); output.accept(ASTER_BRICKS);
                output.accept(FLOATING_STONE); output.accept(CORRUPTED_SOIL);
                output.accept(FROST_END_STONE); output.accept(CRYSTAL_TREE_LOG);
                output.accept(CRYSTAL_TREE_PLANKS); output.accept(VOID_LANTERN);
                output.accept(SPORE_POD); output.accept(FROST_CRYSTAL);
                output.accept(VOID_CRYSTAL); output.accept(CRYSTAL_DUST); output.accept(CRYSTAL_CORE);
                output.accept(ABYSSAL_INGOT); output.accept(ANCIENT_ALLOY); output.accept(FROST_SILVER);
                output.accept(CORRUPT_CORE); output.accept(LIVING_FIBER); output.accept(CRYSTAL_HEART);
                output.accept(ECHO_DUST); output.accept(ASTER_SIGIL); output.accept(PRISMA_SHARD);
                output.accept(VOID_ESSENCE); output.accept(GLACIAL_MEMBRANE); output.accept(HUNTER_FANG);
            }).build());

    public static void register(net.neoforged.bus.api.IEventBus bus) {
        BLOCKS.register(bus); ITEMS.register(bus); CREATIVE_TABS.register(bus);
    }
}
