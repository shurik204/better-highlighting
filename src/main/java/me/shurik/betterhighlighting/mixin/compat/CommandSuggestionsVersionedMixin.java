package me.shurik.betterhighlighting.mixin.compat;

import com.mojang.brigadier.ParseResults;
import me.shurik.betterhighlighting.Config;
import me.shurik.betterhighlighting.util.DebugRender;
import me.shurik.betterhighlighting.util.access.CommandSuggestionsCompat;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.commands.SuggestionBox;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 26.4+ compat mixin
 */
@Mixin(value = CommandSuggestions.class, priority = Integer.MIN_VALUE)
public class CommandSuggestionsVersionedMixin implements CommandSuggestionsCompat {
    @Shadow
    private SuggestionBox.@Nullable Result currentParse;

    @Final
    @Shadow
    private EditBox input;

    @Override
    @Nullable
    public ParseResults<?> bh$getCurrentParseResults() {
        return currentParse != null ? currentParse.parseResults() : null;
    }

    @Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true)
    private void renderScopes(GuiGraphicsExtractor graphics, CallbackInfo info) {
        if (Config.INSTANCE.enableScopesDebug && DebugRender.renderScopes(graphics, this.input, this.bh$getCurrentParseResults())) {
            info.cancel();
        }
    }
}