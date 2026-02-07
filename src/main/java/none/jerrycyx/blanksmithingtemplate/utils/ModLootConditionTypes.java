package none.jerrycyx.blanksmithingtemplate.utils;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;

public class ModLootConditionTypes {
	public static final ResourceKey<LootTable> BASIC_TEMPLATE_LOOT = ResourceKey.create(Registries.LOOT_TABLE, BlankSmithingTemplate.modIdentifier("basic_template"));
	public static final ResourceKey<LootTable> EXTRA_TEMPLATE_LOOT = ResourceKey.create(Registries.LOOT_TABLE, BlankSmithingTemplate.modIdentifier("extra_template"));
	
	public static LootTable getLootTableByContext(LootContext context) {
		return context.getResolver().get(
				ResourceKey.create(Registries.LOOT_TABLE, context.getQueriedLootTableId())
		).orElseThrow().value();
	}
}
