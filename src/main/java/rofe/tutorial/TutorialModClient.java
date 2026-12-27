package rofe.tutorial;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import rofe.tutorial.Item.ModItems;
import rofe.tutorial.block.ModBlocks;
import rofe.tutorial.component.ModDataComponentTypes;

public class TutorialModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((itemStack, tooltipContext, tooltipType, list) -> {
            if (itemStack.isOf(ModBlocks.MAGIC_BLOCK.asItem())) {
                list.add(Text.translatable("tooltip.tutorial-mod-2.magic_block.tooltip"));
            } else if (itemStack.isOf(ModItems.CHISEL)) {
                var window = MinecraftClient.getInstance().getWindow();
                boolean shiftDown = InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_LEFT_SHIFT)
                        || InputUtil.isKeyPressed(window, GLFW.GLFW_KEY_RIGHT_SHIFT);

                if (shiftDown) {
                    list.add(Text.translatable("tooltip.tutorial-mod-2.chisel.shift_down"));
                } else {
                    list.add(Text.translatable("tooltip.tutorial-mod-2.chisel"));
                }

                if (itemStack.get(ModDataComponentTypes.COORDINATES) != null) {
                    list.add(Text.literal("Last Block Changed at " + itemStack.get(ModDataComponentTypes.COORDINATES)));
                }
            }
        });

        BlockRenderLayerMap.putBlocks(
                BlockRenderLayer.CUTOUT,
                ModBlocks.PINK_GARNET_DOOR,
                ModBlocks.PINK_GARNET_TRAPDOOR
        );
    }
}
