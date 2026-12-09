package me.shurik.betterhighlighting.mixin.compat;

import com.mojang.brigadier.ParseResults;
import me.shurik.betterhighlighting.Config;
import me.shurik.betterhighlighting.util.DebugRender;
import me.shurik.betterhighlighting.util.access.CommandSuggestionsCompat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Pre 26.4 compat mixin
 */
@Mixin(value = CommandSuggestions.class, priority = Integer.MIN_VALUE)
public class CommandSuggestionsPre26_4VersionedMixin implements CommandSuggestionsCompat {
    @Shadow
    @Nullable
    private ParseResults<?> currentParse;

    @Final
    @Shadow
    private EditBox input;

    @Override
    @Nullable
    public ParseResults<?> bh$getCurrentParseResults() {
        return currentParse;
    }

    @Dynamic("Pre 26.4 method")
    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void renderScopes(GuiGraphicsExtractor gr, int mouseX, int mouseY, CallbackInfo info) {
        if (Config.INSTANCE.enableScopesDebug && DebugRender.renderScopes(gr, this.input, this.bh$getCurrentParseResults())) {
            info.cancel();
        }
    }
}