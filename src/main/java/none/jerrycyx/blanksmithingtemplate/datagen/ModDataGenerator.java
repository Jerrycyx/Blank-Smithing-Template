package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = BlankSmithingTemplate.MODID)
public class ModDataGenerator {
	@SubscribeEvent
	public static void onGatherData(final GatherDataEvent.Client event) {
		DataGenerator generator = event.getGenerator();
		PackOutput output = generator.getPackOutput();
		CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
		ModLanguageProvider.allLanguages(event,output,BlankSmithingTemplate.MODID);
		event.addProvider(new ModModelProvider(output, BlankSmithingTemplate.MODID));
		event.addProvider(new ModItemTagsProvider(output,provider,BlankSmithingTemplate.MODID));
		event.addProvider(new ModRecipeProvider.Runner(output, provider));
		event.addProvider(new ModLootTableProvider(output, provider));
		event.addProvider(new ModGlobalLootModifierProvider(output, provider, BlankSmithingTemplate.MODID));
	}
}
