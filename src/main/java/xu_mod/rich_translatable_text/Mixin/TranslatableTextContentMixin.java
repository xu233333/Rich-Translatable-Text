package xu_mod.rich_translatable_text.Mixin;

import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.TranslatableContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xu_mod.rich_translatable_text.Text.RichTextLanguageInterface;

import java.util.ArrayList;
import java.util.List;

@Mixin(TranslatableContents.class)
public abstract class TranslatableTextContentMixin {

    @Shadow
    private Language decomposedWith;

    @Shadow
    private List<FormattedText> decomposedParts;

    @Shadow public abstract String getKey();

    @Inject(method = "decompose", at = @At("HEAD"), cancellable = true)
    private void updateTranslationsWithRichText(CallbackInfo ci) {
        Language language = Language.getInstance();
        if (language == this.decomposedWith) {
            ci.cancel();
        }
        if (language instanceof RichTextLanguageInterface RTL) {
            Component text = RTL.richTranslatableText$GetText(this.getKey());
            if (text != null) {
                this.decomposedParts = new ArrayList<>();
                this.decomposedParts.add(text);
                ci.cancel();
            }
        }
    }
}
