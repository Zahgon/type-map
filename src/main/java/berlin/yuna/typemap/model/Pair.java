package berlin.yuna.typemap.model;

import berlin.yuna.typemap.logic.JsonEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import static berlin.yuna.typemap.logic.TypeConverter.convertObj;
import static berlin.yuna.typemap.model.Type.typeOf;

public class Pair<K, V> implements Map.Entry<K, V>, TypeInfo<Pair<K, V>> {

    private K key;

    private V value;

    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }

    public K key() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<K, V> key(final K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<K, V> value(final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T key(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T value(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts key and value into a new {@link Pair} using the provided target types.
     */
    public <C, R> Pair<C, R> to(final Class<? extends C> keyType, final Class<? extends R> valueType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the key in a {@link Type} to access conversion helpers such as {@code asInt()}.
     */
    public Type<K> keyType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps the value in a {@link Type} to access conversion helpers such as {@code asBoolean()}.
     */
    public Type<V> valueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Alias for {@link #valueType()} to highlight {@link TypeInfo}-style access to the value.
     */
    public Type<V> valueInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public Pair<K, V> addR(final Object key, final Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type<TypeMapI<?>> typeMapOpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type<TypeListI<?>> typeListOpt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type<?> asOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T keyAs(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> T valueAs(final Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public K getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public V setValue(final V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
