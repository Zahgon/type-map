package berlin.yuna.typemap.logic;

import berlin.yuna.typemap.model.LinkedTypeMap;
import berlin.yuna.typemap.model.Pair;
import berlin.yuna.typemap.model.TypeList;
import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import static berlin.yuna.typemap.logic.JsonEncoder.unescapeJson;
import static berlin.yuna.typemap.logic.TypeConverter.convertObj;
import static java.util.Spliterators.spliteratorUnknownSize;

public class JsonLenientParser {

    public static Object parse(final Reader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Stream<Object> streamArray(final Reader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S3776")
    public static Stream<Pair<String, Object>> streamObject(final Reader reader) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> errorTolerantStream(final Iterator<T> iterator, final Runnable onClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Stream<T> errorTolerantStream(final Stream<T> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parseValue(final LenientStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S3776")
    public static LinkedTypeMap parseObject(final LenientStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String parseKey(final LenientStream stream, final int first) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TypeList parseArray(final LenientStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String parseString(final LenientStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char decodeEscape(final int esc, final LenientStream stream) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object parsePrimitive(final LenientStream stream, final char first) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object convertToPrimitive(final String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void closeQuietly(final AutoCloseable closeable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class LenientStream {

        private static final int PUSHBACK_SIZE = 16;

        private final PushbackReader reader;

        private final StringBuilder raw;

        private final int rawLimit;

        public LenientStream(final Reader reader, final int rawLimit) {
            this.reader = new PushbackReader(reader, PUSHBACK_SIZE);
            this.rawLimit = rawLimit;
            this.raw = new StringBuilder(Math.min(rawLimit, 1024));
        }

        public int read() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void unread(final int ch) throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int nextNonWhitespace() throws IOException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String rawText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void appendRaw(final int ch) {
            if (ch != -1 && raw.length() < rawLimit) {
                raw.append((char) ch);
            }
        }
    }
}
