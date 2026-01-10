package xu_mod.rich_translatable_text.Mixin;

import com.google.common.collect.ImmutableList;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.text.TranslationException;
import net.minecraft.util.Language;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xu_mod.rich_translatable_text.Text.RichTextLanguageInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

@Mixin(TranslatableTextContent.class)
public abstract class TranslatableTextContentMixin {

    @Shadow
    private Language languageCache;

    @Shadow
    private List<StringVisitable> translations;

    @Shadow public abstract String getKey();

    @Shadow
    protected abstract void forEachPart(String translation, Consumer<StringVisitable> partsConsumer);

    @Inject(method = "updateTranslations", at = @At("HEAD"), cancellable = true)
    private void updateTranslationsWithRichText(CallbackInfo ci) {
        Language language = Language.getInstance();
        if (language == this.languageCache) {
            ci.cancel();
        }
        if (language instanceof RichTextLanguageInterface RTL) {
            if (RTL.richTranslatableText$IsBaseText(this.getKey())) {
                String string = RTL.richTranslatableText$GetBaseText(this.getKey());
                if (string != null) {
                    try {
                        ImmutableList.Builder<StringVisitable> builder = ImmutableList.builder();
                        Objects.requireNonNull(builder);
                        this.forEachPart(string, builder::add);
                        this.translations = builder.build();
                    } catch (TranslationException var4) {
                        this.translations = ImmutableList.of(StringVisitable.plain(string));
                    }
                    ci.cancel();
                }
            } else {
                Text text = RTL.richTranslatableText$GetText(this.getKey());
                if (text != null) {
                    this.translations = new ArrayList<>();
                    this.translations.add(text);
                    ci.cancel();
                }
            }
        }
    }
}
