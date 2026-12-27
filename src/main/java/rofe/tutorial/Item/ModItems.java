package rofe.tutorial.Item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.item.*;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import rofe.tutorial.Item.custom.ChiselItem;
import rofe.tutorial.Item.custom.HammerItem;
import rofe.tutorial.net.TutorialMod2;

import java.util.function.Consumer;
import java.util.function.Function;

public class ModItems {

    public static final Item PINK_GARNET = registerItem("pink_garnet", Item::new);
    public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", Item::new);

    public static final Item CHISEL = registerItem(
            "chisel",
            settings -> new ChiselItem(settings.maxDamage(32))
    );

    public static final Item CAULIFLOWER = registerItem(
            "cauliflower",
            settings -> new Item(settings.food(ModFoodComponents.CAULIFLOWER, ModFoodComponents.CAULIFLOWER_EFFECT)) {
                @Override
                public void appendTooltip(ItemStack stack, TooltipContext context, TooltipDisplayComponent displayComponent, Consumer<Text> textConsumer, TooltipType type) {
                    textConsumer.accept(Text.translatable("tooltip.tutorial-mod-2.cauliflower.tooltip"));
                    super.appendTooltip(stack, context, displayComponent, textConsumer, type);
                }
            });

    public static final Item STARLIGHT_ASHES = registerItem("starlight_ashes", Item::new);

    public static final Item PINK_GARNET_SWORD = registerItem("pink_garnet_sword",
            settings -> new Item(settings.sword(ModToolMaterials.PINK_GARNET, 3, -2.4f)));
    public static final Item PINK_GARNET_PICKAXE = registerItem("pink_garnet_pickaxe",
            settings -> new Item(settings.pickaxe(ModToolMaterials.PINK_GARNET, 1, -2.8f)));
    public static final Item PINK_GARNET_SHOVEL = registerItem("pink_garnet_shovel",
            settings -> new ShovelItem(ModToolMaterials.PINK_GARNET, 1.5f, -3.0f, settings));
    public static final Item PINK_GARNET_AXE = registerItem("pink_garnet_axe",
            settings -> new AxeItem(ModToolMaterials.PINK_GARNET, 6, -3.2f, settings));
    public static final Item PINK_GARNET_HOE = registerItem("pink_garnet_hoe",
            settings -> new HoeItem(ModToolMaterials.PINK_GARNET, 0, -3f, settings));
    public static final Item PINK_GARNET_HAMMER = registerItem("pink_garnet_hammer",
            settings -> new HammerItem(ModToolMaterials.PINK_GARNET, 7f, -3.4f, settings));
    public static final Item PINK_GARNET_HELMET = registerItem("pink_garnet_helmet",
            settings -> new Item(settings.armor(ModArmorMaterials.PINK_GARNET_ARMOR_MATERIAL.value(), EquipmentType.HELMET)
                    .maxDamage(EquipmentType.HELMET.getMaxDamage(15))));
    public static final Item PINK_GARNET_CHESTPLATE = registerItem("pink_garnet_chestplate",
            settings -> new Item(settings.armor(ModArmorMaterials.PINK_GARNET_ARMOR_MATERIAL.value(), EquipmentType.CHESTPLATE)
                    .maxDamage(EquipmentType.CHESTPLATE.getMaxDamage(15))));
    public static final Item PINK_GARNET_LEGGINGS = registerItem("pink_garnet_leggings",
            settings -> new Item(settings.armor(ModArmorMaterials.PINK_GARNET_ARMOR_MATERIAL.value(), EquipmentType.LEGGINGS)
                    .maxDamage(EquipmentType.LEGGINGS.getMaxDamage(15))));
    public static final Item PINK_GARNET_BOOTS = registerItem("pink_garnet_boots",
            settings -> new Item(settings.armor(ModArmorMaterials.PINK_GARNET_ARMOR_MATERIAL.value(), EquipmentType.BOOTS)
                    .maxDamage(EquipmentType.BOOTS.getMaxDamage(15))));

    private static Item registerItem(String name, Function<Item.Settings, Item> factory) {
        Identifier id = Identifier.of(TutorialMod2.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        Item item = factory.apply(new Item.Settings().registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }


    public static void registerModItems(){
        TutorialMod2.LOGGER.info("Registering Mod Items for " + TutorialMod2.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(RAW_PINK_GARNET);
        });
    }
}
