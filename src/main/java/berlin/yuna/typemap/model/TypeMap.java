package berlin.yuna.typemap.model;

import berlin.yuna.typemap.logic.ArgsDecoder;
import berlin.yuna.typemap.logic.JsonDecoder;
import berlin.yuna.typemap.logic.TypeConverter;
import berlin.yuna.typemap.logic.XmlDecoder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Supplier;
import static berlin.yuna.typemap.logic.TypeConverter.iterateOverArray;
import static java.nio.charset.StandardCharsets.UTF_8;
import static java.util.Collections.emptyMap;
import static java.util.Optional.ofNullable;

/**
 * {@link TypeMap} is a specialized implementation of {@link HashMap} that offers enhanced
 * functionality for type-safe data retrieval and manipulation. It is designed for
 * high-performance type conversion while being native-ready for GraalVM. The {@link TypeMap}
 * class provides methods to retrieve data in various forms (single objects, collections,
 * arrays, or maps) while ensuring type safety without the need for reflection.
 */
public class TypeMap extends HashMap<Object, Object> implements TypeMapI<TypeMap> {

    /**
     * Default constructor for creating an empty {@link TypeMap}.
     */
    public TypeMap() {
        this((Map<?, ?>) null);
    }

    /**
     * Constructs a new {@link TypeMap} of the specified json.
     *
     * @deprecated use {@link #mapOf(String)} for JSON/XML input
     */
    @Deprecated(forRemoval = true)
    public TypeMap(final String json) {
        this(JsonDecoder.mapOf(json));
    }

    /**
     * Constructs a new {@link TypeMap} of the specified command line arguments.
     *
     * @deprecated use {@link #fromArgs(String[])} instead
     */
    @Deprecated(forRemoval = true)
    public TypeMap(final String[] cliArgs) {
        this(ArgsDecoder.argsOf(String.join(" ", cliArgs)));
    }

    /**
     * Constructs a new {@link TypeMap} with the same mappings as the specified map.
     *
     * @param map The initial map to copy mappings from, can be null.
     */
    public TypeMap(final Map<?, ?> map) {
        ofNullable(map).ifPresent(super::putAll);
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null, blank, or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final String jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link CharSequence}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null, blank, or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final CharSequence jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from an {@link InputStream}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final InputStream jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from an {@link InputStream}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Uses the provided charset for JSON content. Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final InputStream jsonOrXml, final Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link Path}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final Path jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link Path}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Uses the provided charset for JSON content. Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final Path jsonOrXml, final Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link File}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final File jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link File}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Uses the provided charset for JSON content. Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final File jsonOrXml, final Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link URI}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final URI jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link URI}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Uses the provided charset for JSON content. Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final URI jsonOrXml, final Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link URL}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final URL jsonOrXml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON or XML into a {@link LinkedTypeMap} from a {@link URL}.
     * JSON objects become map entries; arrays, XML, and primitive values are wrapped under the "" key.
     * Uses the provided charset for JSON content. Returns an empty map when input is null or cannot be parsed.
     */
    public static LinkedTypeMap mapOf(final URL jsonOrXml, final Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses JSON into a {@link TypeMapI} (explicit JSON path).
     *
     * @deprecated use {@link #mapOf(String)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromJson(final String json) {
        return (json == null || json.isBlank()) ? new LinkedTypeMap() : JsonDecoder.mapOf(json);
    }

    /**
     * Parses JSON CharSequence into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(CharSequence)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromJson(final CharSequence json) {
        return json == null ? new LinkedTypeMap() : fromJson(json.toString());
    }

    /**
     * Parses JSON file into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(Path)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromJson(final Path json) {
        try (final InputStream in = Files.newInputStream(json)) {
            return fromJson(in);
        } catch (final IOException ignored) {
            return new LinkedTypeMap();
        }
    }

    /**
     * Parses JSON stream into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(InputStream)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromJson(final InputStream json) {
        return fromJson(readStream(json));
    }

    /**
     * Parses JSON or XML stream into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(InputStream)} or {@link #mapOf(InputStream, Charset)}
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap from(final InputStream input) {
        return from(input, UTF_8);
    }

    /**
     * Parses JSON or XML stream into a {@link TypeMapI} with the given charset for JSON content.
     *
     * @deprecated use {@link #mapOf(InputStream, Charset)}
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap from(final InputStream input, final Charset charset) {
        return input == null ? new LinkedTypeMap() : JsonDecoder.mapOf(input, charset);
    }

    /**
     * Parses XML into a {@link LinkedTypeMap} preserving element order.
     *
     * @deprecated use {@link #mapOf(String)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromXml(final String xml) {
        return fromXml(XmlDecoder.xmlTypeOf(xml));
    }

    /**
     * Parses XML CharSequence into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(CharSequence)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromXml(final CharSequence xml) {
        return xml == null ? new LinkedTypeMap() : fromXml(xml.toString());
    }

    /**
     * Parses XML file into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(Path)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromXml(final Path xml) {
        try (final InputStream in = Files.newInputStream(xml)) {
            return fromXml(in);
        } catch (final IOException ignored) {
            return new LinkedTypeMap();
        }
    }

    /**
     * Parses XML stream into a {@link TypeMapI}.
     *
     * @deprecated use {@link #mapOf(InputStream)} to accept JSON or XML
     */
    @Deprecated(forRemoval = true)
    public static LinkedTypeMap fromXml(final InputStream xml) {
        return fromXml(readStream(xml));
    }

    /**
     * Parses CLI args into a {@link LinkedTypeMap}.
     */
    public static LinkedTypeMap fromArgs(final String args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses CLI args array into a {@link LinkedTypeMap}.
     */
    public static LinkedTypeMap fromArgs(final String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses CLI args CharSequence into a {@link TypeMapI}.
     */
    public static LinkedTypeMap fromArgs(final CharSequence args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses CLI args file into a {@link TypeMapI}.
     */
    public static LinkedTypeMap fromArgs(final Path args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses CLI args stream into a {@link TypeMapI}.
     */
    public static LinkedTypeMap fromArgs(final InputStream args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static LinkedTypeMap fromXml(final TypeList xml) {
        if (xml == null || xml.isEmpty())
            return new LinkedTypeMap();
        final Object first = xml.get(0);
        if (first instanceof final Pair<?, ?> pair)
            return new LinkedTypeMap().putR(pair.getKey(), pair.getValue());
        return new LinkedTypeMap().putR("root", xml);
    }

    private static String readStream(final InputStream stream) {
        if (stream == null) {
            return "";
        }
        try (InputStream in = stream) {
            return new String(in.readAllBytes(), UTF_8);
        } catch (final IOException ignored) {
            return "";
        }
    }

    /**
     * Associates the specified value with the specified key in this map.
     *
     * @param key   the key with which the specified value is to be associated.
     * @param value the value to be associated with the specified key.
     * @return the updated {@link ConcurrentTypeMap} instance for chaining.
     */
    public TypeMap addR(final Object key, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a {@link TypeMap} containing mappings.
     *
     * @param input key and value pairs
     * @return a new {@link TypeMap} containing the specified mappings.
     */
    public static TypeMap mapOf(final Object... input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("java:S3776")
    public static Object treeGet(final Object mapOrCollection, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <K, V, M extends Map<K, V>> M convertAndMap(final Object input, final Supplier<M> output, final Class<K> keyType, final Class<V> valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <K, V, M extends Map<K, V>> M convertAndMap(final Object input, final Supplier<M> output, final Function<Object, K> keyMapper, final Function<Object, V> valueMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
