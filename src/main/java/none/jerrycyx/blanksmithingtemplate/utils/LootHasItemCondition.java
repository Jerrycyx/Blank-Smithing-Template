package none.jerrycyx.blanksmithingtemplate.utils;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import org.jspecify.annotations.NonNull;

public record LootHasItemCondition(TagKey<Item> tagKey) implements LootItemCondition {
	static MapCodec<LootHasItemCondition> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					TagKey.codec(Registries.ITEM).fieldOf("tag").forGetter(LootHasItemCondition::tagKey)
			).apply(instance, LootHasItemCondition::new)
	);
	
	public static final LootItemConditionType LOOT_HAS_ITEM = new LootItemConditionType(CODEC);
	
	@Override
	public @NonNull LootItemConditionType getType() {
		return LOOT_HAS_ITEM;
	}
	
	@Override
	public boolean test(LootContext context) {
		LootTable lootTable = ModLootConditionTypes.getLootTableByContext(context);
		for (LootPool pool : lootTable.pools) {
			for (LootPoolEntryContainer entryContainer : pool.entries) {
				if (entryContainer instanceof LootItem) {
					if (((LootItem) entryContainer).item.is(tagKey))
						return true;
				}
			}
		}
		return false;
	}
}
