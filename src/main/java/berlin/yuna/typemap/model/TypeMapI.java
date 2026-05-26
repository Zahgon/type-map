package berlin.yuna.typemap.model;

import berlin.yuna.typemap.logic.XmlEncoder;
import java.util.Map;
import java.util.stream.Stream;
import static berlin.yuna.typemap.model.Type.empty;
import static berlin.yuna.typemap.model.Type.typeOf;

public interface TypeMapI<C extends TypeMapI<C>> extends Map<Object, Object>, TypeInfo<C> {

    /**
     * Adds a mapping and returns this instance for chaining.
     *
     * @param key   map key
     * @param value map value
     * @return this map instance
     */
    @SuppressWarnings("unchecked")
    default C putR(final Object key, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Type<TypeMapI<?>> typeMapOpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Type<TypeListI<?>> typeListOpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String toXML() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streams map content as key/value pairs.
     */
    default Stream<Pair<String, Object>> streamPairs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streams map content as key/value pairs, converting values to the given type.
     *
     * @param valueType optional target type for values
     */
    default <V> Stream<Pair<String, V>> streamPairs(final Class<V> valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streams map content as key/value pairs from a nested map/list path, converting values to the given type.
     *
     * @param valueType optional target type for values
     * @param path      path to a nested map/list
     */
    default <V> Stream<Pair<String, V>> streamPairs(final Class<V> valueType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streams map content as key/value pairs from a nested map/list path.
     *
     * @param path path to a nested map/list
     */
    default Stream<Pair<String, Object>> streamPairs(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
