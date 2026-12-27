package rofe.tutorial.net;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import rofe.tutorial.Item.ModItemGroups;
import rofe.tutorial.Item.ModItems;
import rofe.tutorial.block.ModBlocks;
import rofe.tutorial.component.ModDataComponentTypes;
import rofe.tutorial.util.HammerUsageEvent;

public class TutorialMod2 implements ModInitializer {
	public static final String MOD_ID = "tutorial-mod-2";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerITemGroups();

		ModBlocks.registerModBlocks();
		ModItems.registerModItems();

		ModDataComponentTypes.registerDataComponentTypes();

		FuelRegistryEvents.BUILD.register((builder, context) -> {
			builder.add(ModItems.STARLIGHT_ASHES, 600);
		});

		PlayerBlockBreakEvents.BEFORE.register(new HammerUsageEvent());
	}


}
