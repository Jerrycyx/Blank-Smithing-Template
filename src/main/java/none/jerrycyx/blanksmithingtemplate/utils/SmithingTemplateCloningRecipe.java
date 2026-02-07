package none.jerrycyx.blanksmithingtemplate.utils;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public class SmithingTemplateCloningRecipe extends CustomRecipe {
	public SmithingTemplateCloningRecipe(CraftingBookCategory category) {
		super(category);
	}
	
	@Override
	public boolean matches(CraftingInput craftingInput, @NonNull Level level) {
		return getEach(craftingInput).isPresent();
	}
	
	@Override
	public @NonNull ItemStack assemble(CraftingInput craftingInput, HolderLookup.@NonNull Provider provider) {
		return getEach(craftingInput).orElseThrow()[0].copyWithCount(2);
	}
	
	private Optional<ItemStack[]> getEach(CraftingInput craftingInput) {
		if (craftingInput.ingredientCount() == 2) {
			ItemStack templateToCopy = null, blankTemplate = null;
			for (ItemStack itemStack : craftingInput.items()) {
				if (itemStack.is(BlankSmithingTemplate.SMITHING_TEMPLATES)) {
					templateToCopy = itemStack;
				}
				if (itemStack.is(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER)) {
					blankTemplate = itemStack;
				}
			}
			if (templateToCopy != null && blankTemplate != null) {
				return Optional.of(new ItemStack[]{templateToCopy, blankTemplate});
			}
		}
		return Optional.empty();
	}
	
	@Override
	public @NonNull RecipeSerializer<SmithingTemplateCloningRecipe> getSerializer() {
		return BlankSmithingTemplate.SMITHING_TEMPLATE_CLONING_RECIPE_SERIALIZER;
	}
}
