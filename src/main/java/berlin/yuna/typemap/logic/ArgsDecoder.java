package berlin.yuna.typemap.logic;

import berlin.yuna.typemap.model.LinkedTypeMap;
import berlin.yuna.typemap.model.TypeList;
import berlin.yuna.typemap.model.TypeSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static java.util.Collections.singletonList;

public class ArgsDecoder {

    public static LinkedTypeMap argsOf(final String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasText(final String str) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeList handleValue(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object convertToType(final String string) {
        return string.equalsIgnoreCase("true") || string.equalsIgnoreCase("false") ? string.equalsIgnoreCase("true") : string;
    }

    private static List<Integer[]> getKeyRanges(final String input) {
        final List<Integer[]> keyRanges = new ArrayList<>();
        int keyIndex = -1;
        boolean inQuotes = false;
        for (int i = 0; i < input.length(); i++) {
            final char c = input.charAt(i);
            if (c == '"' || c == '\'') {
                inQuotes = !inQuotes;
            } else if (!inQuotes && keyIndex == -1 && c == '-') {
                keyIndex = i;
            } else if (!inQuotes && keyIndex != -1 && ((c == '=') || c == ' ')) {
                keyRanges.add(new Integer[] { keyIndex, i });
                keyIndex = -1;
            }
        }
        return keyRanges;
    }

    private static boolean containsText(final CharSequence str) {
        final int strLen = str.length();
        for (int i = 0; i < strLen; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private ArgsDecoder() {
        // static util class
    }
}
