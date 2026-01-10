package xu_mod.rich_translatable_text.Text;

import net.minecraft.text.Text;

public interface RichTextLanguageInterface {
    Boolean richTranslatableText$IsBaseText(String key);

    Text richTranslatableText$GetText(String key);

    String richTranslatableText$GetBaseText(String key);
}
