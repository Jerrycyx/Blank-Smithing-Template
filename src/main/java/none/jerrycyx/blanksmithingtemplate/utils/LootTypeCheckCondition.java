package none.jerrycyx.blanksmithingtemplate.utils;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.context.ContextKeySet;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import org.jspecify.annotations.NonNull;

public record LootTypeCheckCondition(ContextKeySet type) implements LootItemCondition {
	static MapCodec<LootTypeCheckCondition> CODEC = RecordCodecBuilder.mapCodec(
			instance -> instance.group(
					LootContextParamSets.CODEC.fieldOf("type").forGetter(LootTypeCheckCondition::type)
			).apply(instance, LootTypeCheckCondition::new)
	);
	
	public static final LootItemConditionType LOOT_TYPE_CHECK = new LootItemConditionType(CODEC);
	
	@Override
	public @NonNull LootItemConditionType getType() {
		return LOOT_TYPE_CHECK;
	}
	
	@Override
	public boolean test(LootContext context) {
		return ModLootConditionTypes.getLootTableByContext(context).getParamSet() == type;
	}
}
