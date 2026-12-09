package me.shurik.betterhighlighting.util;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class VersionedMixinPlugin implements IMixinConfigPlugin {
    // 26.1 complains about missing plugin methods
    public boolean suggestionsBoxExists = classExists("net.minecraft.commands.SuggestionBox$Result");

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (mixinClassName.startsWith("me.shurik.betterhighlighting") && mixinClassName.endsWith("VersionedMixin")) {
            if (suggestionsBoxExists) {
                // Skip pre 26.4 mixins
                if (mixinClassName.endsWith("CommandSuggestionsPre26_4VersionedMixin")) return false;
            } else {
                // Pre 26.4 so skip newer mixins
                if (mixinClassName.endsWith("CommandSuggestionsVersionedMixin")) return false;
            }
        }

        return true;
    }

    // Does checking if a class exists like this also triggers it's mixins?
    private static boolean classExists(String cls) {
        try {
            Class.forName(cls);
            return true;
        } catch (ClassNotFoundException _) {}
        return false;
    }

    public void onLoad(String mixinPackage) {}
    public String getRefMapperConfig() {
        return null;
    }
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    public List<String> getMixins() {
        return null;
    }
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}