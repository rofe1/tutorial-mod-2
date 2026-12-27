package rofe.tutorial.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import rofe.tutorial.block.custom.MagicBlock;
import rofe.tutorial.block.custom.PinkGarnetLampBlock;
import rofe.tutorial.net.TutorialMod2;

import java.util.function.Function;

public class ModBlocks {
    public static final Block PINK_GARNET_BLOCK = registerBlock(
            "pink_garnet_block",
            settings -> new Block(
                    settings.strength(4f)
                            .requiresTool()
                            .sounds(BlockSoundGroup.AMETHYST_BLOCK)
            )
    );

    public static final Block RAW_PINK_GARNET_BLOCK = registerBlock(
            "raw_pink_garnet_block",
            settings -> new Block(
                    settings.strength(3f)
                            .requiresTool()
            )
    );

    public static final Block PINK_GARNET_ORE = registerBlock(
            "pink_garnet_ore",
            settings -> new ExperienceDroppingBlock(
                    UniformIntProvider.create(2, 5),
                    settings.strength(3f).requiresTool()
            )
    );

    public static final Block PINK_GARNET_DEEPSLATE_ORE = registerBlock(
            "pink_garnet_deepslate_ore",
            settings -> new ExperienceDroppingBlock(
                    UniformIntProvider.create(3, 6),
                    settings.strength(4f).requiresTool().sounds(BlockSoundGroup.DEEPSLATE)
            )
    );

    public static final Block MAGIC_BLOCK = registerBlock(
            "magic_block",
            settings -> new MagicBlock(settings.strength(1f).requiresTool())
    );

    public static final Block PINK_GARNET_STAIRS = registerBlock("pink_garnet_stairs",
            settings -> new StairsBlock(
                    ModBlocks.PINK_GARNET_BLOCK.getDefaultState(),
                    settings.strength(2f).requiresTool()
            ));
    public static final Block PINK_GARNET_SLAB = registerBlock("pink_garnet_slab",
            settings -> new SlabBlock(
                    settings.strength(2f).requiresTool()
            ));

    public static final Block PINK_GARNET_BUTTON = registerBlock("pink_garnet_button",
            settings -> new ButtonBlock(
                    BlockSetType.IRON, 2,
                    settings.strength(2f).requiresTool().noCollision()
            ));
    public static final Block PINK_GARNET_PRESSURE_PLATE = registerBlock("pink_garnet_pressure_plate",
            settings -> new PressurePlateBlock(
                    BlockSetType.IRON,
                    settings.strength(2f).requiresTool()
            ));

    public static final Block PINK_GARNET_FENCE = registerBlock("pink_garnet_fence",
            settings -> new FenceBlock(
                    settings.strength(2f).requiresTool()
            ));
    public static final Block PINK_GARNET_FENCE_GATE = registerBlock("pink_garnet_fence_gate",
            settings -> new FenceGateBlock(
                    WoodType.ACACIA,
                    settings.strength(2f).requiresTool()
            ));
    public static final Block PINK_GARNET_WALL = registerBlock("pink_garnet_wall",
            settings -> new WallBlock(
                    settings.strength(2f).requiresTool()
            ));

    public static final Block PINK_GARNET_DOOR = registerBlock("pink_garnet_door",
            settings -> new DoorBlock(
                    BlockSetType.IRON,
                    settings.strength(2f).requiresTool().nonOpaque()
            ));
    public static final Block PINK_GARNET_TRAPDOOR = registerBlock("pink_garnet_trapdoor",
            settings -> new TrapdoorBlock(
                    BlockSetType.IRON,
                    settings.strength(2f).requiresTool().nonOpaque()
            ));

    public static final Block PINK_GARNET_LAMP = registerBlock("pink_garnet_lamp",
            settings -> new PinkGarnetLampBlock(
                    settings.strength(1f).requiresTool().luminance(state -> state.get(PinkGarnetLampBlock.CLICKED) ? 15 : 0)
    ));
;


    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> factory) {
        Identifier id = Identifier.of(TutorialMod2.MOD_ID, name);
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = factory.apply(AbstractBlock.Settings.create().registryKey(blockKey));
        registerBlockItem(id, block);
        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static void registerBlockItem(Identifier id, Block block) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);
        Registry.register(
                Registries.ITEM,
                itemKey,
                new BlockItem(block, new Item.Settings().registryKey(itemKey))
        );
    }

    public static void registerModBlocks() {
        TutorialMod2.LOGGER.info("Registering Mod Blocks for " + TutorialMod2.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
                entries.add(PINK_GARNET_BLOCK);
                entries.add(RAW_PINK_GARNET_BLOCK);
        });
    }
}
