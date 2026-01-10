package xu_mod.rich_translatable_text.Text;

import net.minecraft.network.chat.Component;

public interface RichTextLanguageInterface {
    Boolean richTranslatableText$IsBaseText(String key);

    Component richTranslatableText$GetText(String key);

    String richTranslatableText$GetBaseText(String key);
}
