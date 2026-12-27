package rofe.tutorial.Item;

import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import rofe.tutorial.net.TutorialMod2;
import rofe.tutorial.util.ModTags;

import java.util.EnumMap;
import java.util.function.Supplier;

public class ModArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> PINK_GARNET_ARMOR_MATERIAL = registerArmorMaterial("pink_garnet",
            () -> new ArmorMaterial(
                    500,
                    Util.make(new EnumMap<>(EquipmentType.class), map -> {
                        map.put(EquipmentType.BOOTS, 2);
                        map.put(EquipmentType.LEGGINGS, 4);
                        map.put(EquipmentType.CHESTPLATE, 6);
                        map.put(EquipmentType.HELMET, 2);
                        map.put(EquipmentType.BODY, 4);
                    }),
                    20,
                    SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
                    0,
                    0,
                    ModTags.Items.PINK_GARNET_REPAIR,
                    RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(TutorialMod2.MOD_ID, "pink_garnet"))
            ));

    public static RegistryEntry<ArmorMaterial> registerArmorMaterial(String name, Supplier<ArmorMaterial> material) {
        return RegistryEntry.of(material.get());
    }
}