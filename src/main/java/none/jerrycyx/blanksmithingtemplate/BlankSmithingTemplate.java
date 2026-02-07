package none.jerrycyx.blanksmithingtemplate;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegisterEvent;
import none.jerrycyx.blanksmithingtemplate.utils.LootHasItemCondition;
import none.jerrycyx.blanksmithingtemplate.utils.LootTypeCheckCondition;
import none.jerrycyx.blanksmithingtemplate.utils.SmithingTemplateCloningRecipe;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(BlankSmithingTemplate.MODID)
public class BlankSmithingTemplate {
	public static final String MODID = "blanksmithingtemplate";
	public static final Logger LOGGER = LogUtils.getLogger();
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
	
	public static final DeferredItem<Item> BLANK_SMITHING_TEMPLATE_HOLDER = ITEMS.registerSimpleItem("blank_smithing_template");
	
	public static final TagKey<Item> SMITHING_TEMPLATES = TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "smithing_templates"));
	
	public static final RecipeSerializer<SmithingTemplateCloningRecipe> SMITHING_TEMPLATE_CLONING_RECIPE_SERIALIZER = new CustomRecipe.Serializer<>(SmithingTemplateCloningRecipe::new);
	
	public BlankSmithingTemplate(IEventBus modEventBus, ModContainer modContainer) {
		// Register the commonSetup method for modloading
		modEventBus.addListener(this::commonSetup);
		modEventBus.addListener(this::Registries);
		
		// Register the Deferred Register to the mod event bus so items get registered
		ITEMS.register(modEventBus);
		// Register the Deferred Register to the mod event bus so tabs get registered
		CREATIVE_MODE_TABS.register(modEventBus);
		
		// Register ourselves for server and other game events we are interested in.
		// Note that this is necessary if and only if we want *this* class (BlankSmithingTemplate) to respond directly to events.
		// Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
		NeoForge.EVENT_BUS.register(this);
		
		// Register the item to a creative tab
		modEventBus.addListener(this::addCreative);
		
		// Register our mod's ModConfigSpec so that FML can create and load the config file for us
//		modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
	}
	
	private void commonSetup(FMLCommonSetupEvent event) {
		// Some common setup code
//		LOGGER.info("HELLO FROM COMMON SETUP");
		
//		if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
//			LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
//		}
//
//		LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());
//
//		Config.ITEM_STRINGS.get().forEach((item) -> LOGGER.info("ITEM >> {}", item));
	}
	
	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			event.accept(BLANK_SMITHING_TEMPLATE_HOLDER);
		}
	}
	
	// You can use SubscribeEvent and let the Event Bus discover methods to call
	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		// Do something when the server starts
//		LOGGER.info("HELLO from server starting");
	}
	
	public void Registries(RegisterEvent event) {
		if (event.getRegistryKey().equals(Registries.LOOT_CONDITION_TYPE)) {
			event.register(Registries.LOOT_CONDITION_TYPE, modIdentifier("loot_type_check"), () -> LootTypeCheckCondition.LOOT_TYPE_CHECK);
			event.register(Registries.LOOT_CONDITION_TYPE, modIdentifier("loot_has_item"), () -> LootHasItemCondition.LOOT_HAS_ITEM);
		}
		if (event.getRegistryKey().equals(Registries.RECIPE_SERIALIZER)) {
			event.register(Registries.RECIPE_SERIALIZER, modIdentifier("smithing_template_cloning"), () -> SMITHING_TEMPLATE_CLONING_RECIPE_SERIALIZER);
		}
	}
	
	public static Identifier modIdentifier(String name) {
		return Identifier.fromNamespaceAndPath(MODID, name);
	}
}
