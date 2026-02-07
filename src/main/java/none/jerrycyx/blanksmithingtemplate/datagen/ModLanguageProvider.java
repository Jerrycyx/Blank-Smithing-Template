package none.jerrycyx.blanksmithingtemplate.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import none.jerrycyx.blanksmithingtemplate.BlankSmithingTemplate;

public class ModLanguageProvider {
	public static void allLanguages(final GatherDataEvent.Client event, PackOutput output, String modid) {
		event.addProvider(new enUS(output, modid));
        event.addProvider(new zhCN(output, modid));
	}
	
	private static class enUS extends LanguageProvider {
		public enUS(PackOutput output, String modid) {
			super(output, modid, "en_us");
		}
		@Override
		protected void addTranslations() {
			add(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER.asItem(), "Blank Smithing Template");
		}
	}
	
	private static class zhCN extends LanguageProvider {
		public zhCN(PackOutput output, String modid) {
			super(output, modid, "zh_cn");
		}
		@Override
		protected void addTranslations() {
			add(BlankSmithingTemplate.BLANK_SMITHING_TEMPLATE_HOLDER.asItem(), "空白锻造模板");
		}
	}
}
