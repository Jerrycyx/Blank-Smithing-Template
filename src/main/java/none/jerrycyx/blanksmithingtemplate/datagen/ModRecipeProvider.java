package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SpecialRecipeBuilder;
import none.jerrycyx.blanksmithingtemplate.utils.SmithingTemplateCloningRecipe;
import org.jspecify.annotations.NullMarked;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
	protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
		super(registries, output);
	}
	
	@Override
	protected void buildRecipes() {
//		HolderLookup.RegistryLookup<Item> lookup = registries.lookupOrThrow(Registries.ITEM);
//		lookup.getOrThrow(BlankSmithingTemplate.SMITHING_TEMPLATES).forEach(smithingTemplate -> {
//			ShapelessRecipeBuilder.shapeless(lookup, RecipeCategory.MISC, BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER, 2)
//					.requires(smithingTemplate.value())
//					.requires(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER)
//					.unlockedBy("has_" + smithingTemplate.value().toString(), has(smithingTemplate.value()))
//					.save(output);
//		});
		SpecialRecipeBuilder.special(SmithingTemplateCloningRecipe::new)
				.save(output, "smithing_template_cloning");
	}
	
	public static class Runner extends RecipeProvider.Runner {
		public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
			super(output, provider);
		}
		
		@Override
		@NullMarked
		protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput output) {
			return new ModRecipeProvider(provider, output);
		}
		
		@Override
		@NullMarked
		public String getName() {
			return "Blank Smithing Template Recipes";
		}
	}
}
