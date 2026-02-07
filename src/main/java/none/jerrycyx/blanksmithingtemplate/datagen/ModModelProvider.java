package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;
import org.jspecify.annotations.NonNull;

public class ModModelProvider extends ModelProvider {
	public ModModelProvider(PackOutput output, String modId) {
		super(output, modId);
	}
	
	@Override
	protected void registerModels(@NonNull BlockModelGenerators blockModelGenerators, @NonNull ItemModelGenerators itemModelGenerators) {
		itemModelGenerators.generateFlatItem(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER.asItem(), ModelTemplates.FLAT_ITEM);
	}
}
