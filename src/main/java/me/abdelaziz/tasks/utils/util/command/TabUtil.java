package me.abdelaziz.tasks.utils.util.command;

import java.util.List;
import java.util.Locale;

public final class TabUtil {

    private TabUtil() {
    }

    public static List<String> getSuggestion(final String input, final List<String> options) {
        final String prefix = input.toLowerCase(Locale.ROOT);

        return options.stream()
                .filter(option -> option.toLowerCase(Locale.ROOT).startsWith(prefix))
                .toList();
    }
}
