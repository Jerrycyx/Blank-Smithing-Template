package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;
import none.jerrycyx.blanksmithingtemplate.utils.ModLootConditionTypes;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class ModLootTableProvider extends LootTableProvider {
	public ModLootTableProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
		super(
				output,
				Set.of(),
				List.of(new SubProviderEntry(
						TemplateLootTableSubProvider::new,
						LootContextParamSets.EMPTY
				)),
				provider
		);
	}
	
	static private class TemplateLootTableSubProvider implements LootTableSubProvider {
		public TemplateLootTableSubProvider(HolderLookup.Provider provider) {
		}
		
		@Override
		public void generate(@NonNull BiConsumer<ResourceKey<LootTable>, LootTable.Builder> biConsumer) {
			biConsumer.accept(ModLootConditionTypes.BASIC_TEMPLATE_LOOT,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.setRolls(UniformGenerator.between(1,2))
									.add(EmptyLootItem.emptyItem().setWeight(95))
									.add(LootItem.lootTableItem(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER).setWeight(5))
							)
			);
			biConsumer.accept(ModLootConditionTypes.EXTRA_TEMPLATE_LOOT,
					LootTable.lootTable()
							.withPool(LootPool.lootPool()
									.setRolls(UniformGenerator.between(1,3))
									.add(EmptyLootItem.emptyItem().setWeight(75))
									.add(
											LootItem.lootTableItem(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER)
													.apply(SetItemCountFunction.setCount(UniformGenerator.between(1,3)))
													.setWeight(25)
									)
							)
			);
		}
	}
}
