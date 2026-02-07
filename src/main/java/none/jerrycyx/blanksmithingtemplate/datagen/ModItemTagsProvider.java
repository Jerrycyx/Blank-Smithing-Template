package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SmithingTemplateItem;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
	public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modId) {
		super(output, provider, modId);
	}
	
	@Override
	protected void addTags(HolderLookup.@NonNull Provider provider) {
		for (Item item : BuiltInRegistries.ITEM) {
			if (item instanceof SmithingTemplateItem) {
				tag(BlankSmithingTemplate.SMITHING_TEMPLATES).add(item);
			}
		}
	}
}
