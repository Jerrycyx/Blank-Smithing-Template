package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;
import none.jerrycyx.blanksmithingtemplate.utils.LootHasItemCondition;
import none.jerrycyx.blanksmithingtemplate.utils.LootTypeCheckCondition;
import none.jerrycyx.blanksmithingtemplate.utils.ModLootConditionTypes;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModGlobalLootModifierProvider extends GlobalLootModifierProvider {
	public ModGlobalLootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, String modid) {
		super(output, provider, modid);
	}
	
	@Override
	protected void start() {
		add(
				"base_template_loot_generation",
				new AddTableLootModifier(
						new LootItemCondition[]{new LootTypeCheckCondition(LootContextParamSets.CHEST)},
						ModLootConditionTypes.BASIC_TEMPLATE_LOOT
				),
				List.of()
		);
		add(
				"extra_template_loot_generation",
				new AddTableLootModifier(
						new LootItemCondition[] {
								new LootTypeCheckCondition(LootContextParamSets.CHEST),
								new LootHasItemCondition(BlankSmithingTemplate.SMITHING_TEMPLATES)
						},
						ModLootConditionTypes.EXTRA_TEMPLATE_LOOT
				),
				List.of()
		);
	}
}
