package me.shurik.betterhighlighting.util.access;

import com.mojang.brigadier.ParseResults;
import org.jspecify.annotations.Nullable;

public interface CommandSuggestionsCompat {
    @Nullable ParseResults<?> bh$getCurrentParseResults();
}