package berlin.yuna.typemap.model;

import berlin.yuna.typemap.logic.JsonEncoder;
import java.io.File;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.*;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import static berlin.yuna.typemap.logic.TypeConverter.collectionOf;
import static berlin.yuna.typemap.logic.TypeConverter.convertObj;
import static berlin.yuna.typemap.model.Type.typeOf;
import static berlin.yuna.typemap.model.TypeMap.convertAndMap;
import static berlin.yuna.typemap.model.TypeMap.treeGet;

/**
 * Hold common methods between {@link TypeMapI} and {@link TypeListI}
 *
 * @param <C> {@link TypeMapI} or {@link TypeListI}
 */
@SuppressWarnings({ "unused", "java:S1452" })
public interface TypeInfo<C extends TypeInfo<C>> {

    /**
     * Adds the specified value
     *
     * @param key or index the index whose associated value is to be returned.
     * @return the updated {@link TypeListI} instance for chaining.
     */
    C addR(final Object key, final Object value);

    /**
     * Streams map/list content as {@link Pair} key/value entries for generic consumption.
     * Keys are stringified for maps and integer indexes for lists.
     */
    default Stream<Pair<Object, Object>> streamAny() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streams map/list content as {@link Pair} key/value entries, converting values to the given type when provided.
     *
     * @param valueType optional target type for values
     * @param path optional path to a nested map/list
     */
    @SuppressWarnings("unchecked")
    default <V> Stream<Pair<Object, V>> streamAny(final Class<V> valueType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object convert(final Class<?> valueType, final Object value) {
        return valueType == null ? value : convertObj(value, valueType);
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default String asString(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Type<String> asStringOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Long asLong(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Long> asLongOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Integer asInt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Integer> asIntOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Double asDouble(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Double> asDoubleOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Float asFloat(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Float> asFloatOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Short asShort(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Short> asShortOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Byte asByte(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Byte> asByteOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default BigInteger asBigInteger(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<BigInteger> asBigIntegerOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default BigDecimal asBigDecimal(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<BigDecimal> asBigDecimalOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Number asNumber(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Number> asNumberOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default AtomicInteger asAtomicInteger(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<AtomicInteger> asAtomicIntegerOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default AtomicLong asAtomicLong(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<AtomicLong> asAtomicLongOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default AtomicBoolean asAtomicBoolean(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<AtomicBoolean> asAtomicBooleanOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default UUID asUUID(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<UUID> asUUIDOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Character asCharacter(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Character> asCharacterOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Boolean asBoolean(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Boolean> asBooleanOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Throwable asThrowable(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Throwable> asThrowableOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Charset asCharset(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Charset> asCharsetOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default File asFile(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<File> asFileOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Path asPath(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Path> asPathOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default URI asURI(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<URI> asURIOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default URL asURL(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<URL> asURLOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default InetAddress asInetAddress(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<InetAddress> asInetAddressOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Inet4Address asInet4Address(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Inet4Address> asInet4AddressOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Inet6Address asInet6Address(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Inet6Address> asInet6AddressOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Date asDate(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Date> asDateOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Instant asInstant(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Instant> asInstantOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Calendar asCalendar(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Calendar> asCalendarOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default LocalDateTime asLocalDateTime(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<LocalDateTime> asLocalDateTimeOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default LocalDate asLocalDate(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<LocalDate> asLocalDateOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default LocalTime asLocalTime(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<LocalTime> asLocalTimeOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default OffsetDateTime asOffsetDateTime(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<OffsetDateTime> asOffsetDateTimeOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default ZonedDateTime asZonedDateTime(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<ZonedDateTime> asZonedDateTimeOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default java.sql.Date asSqlDate(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<java.sql.Date> asSqlDateOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Time asTime(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Time> asTimeOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else null.
     */
    default Timestamp asTimestamp(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty.
     */
    default Type<Timestamp> asTimestampOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<String> asStrings(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Long> asLongs(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Integer> asInts(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Double> asDoubles(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Float> asFloats(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Short> asShorts(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Byte> asBytes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Number> asNumbers(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<UUID> asUUIDs(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Character> asCharacters(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Boolean> asBooleans(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Throwable> asThrowables(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Charset> asCharsets(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<File> asFiles(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Path> asPaths(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<URI> asURIs(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<URL> asURLs(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<InetAddress> asInetAddresses(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Inet4Address> asInet4Addresses(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Inet6Address> asInet6Addresses(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Date> asDates(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Instant> asInstants(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Calendar> asCalendars(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<LocalDateTime> asLocalDateTimes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<LocalDate> asLocalDates(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<LocalTime> asLocalTimes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<OffsetDateTime> asOffsetDateTimes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<ZonedDateTime> asZonedDateTimes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<java.sql.Date> asSqlDates(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Time> asTimes(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped
     *
     * @param path the key whose associated value is to be returned.
     * @return the value if present and convertible, else empty list.
     */
    default List<Timestamp> asTimestamps(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped, and attempts to
     * convert it to the specified type.
     *
     * @param <R>  The target type for conversion.
     * @param path the key whose associated value is to be returned.
     * @param type the Class object of the type to convert to.
     * @return an Optional containing the value if present and convertible, else empty.
     */
    default <R> R as(final Class<R> type, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fluent type-check if the current {@link TypeInfo} is a {@link TypeMapI}
     *
     * @return {@link Optional#empty()} if current object is not a {@link TypeMapI}, else returns self.
     */
    Type<TypeMapI<?>> typeMapOpt();

    /**
     * Fluent type-check if the current {@link TypeInfo} is a {@link TypeListI}
     *
     * @return {@link Optional#empty()} if current object is not a {@link TypeListI}, else returns self.
     */
    Type<TypeListI<?>> typeListOpt();

    /**
     * Retrieves the value to which the specified key is mapped, and attempts to
     * convert it to the specified type.
     *
     * @param <T>  The target type for conversion.
     * @param path the key whose associated value is to be returned.
     * @param type the Class object of the type to convert to.
     * @return an Optional containing the value if present and convertible, else empty.
     */
    default <T> T get(final Class<T> type, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped, and attempts to
     * convert it to the specified type.
     *
     * @param path the key whose associated value is to be returned.
     * @return an Optional containing the value if present and convertible, else empty.
     */
    default Type<?> asOpt(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves the value to which the specified key is mapped, and attempts to
     * convert it to the specified type.
     *
     * @param <T>  The target type for conversion.
     * @param path the key whose associated value is to be returned.
     * @param type the Class object of the type to convert to.
     * @return an Optional containing the value if present and convertible, else empty.
     */
    default <T> Type<T> asOpt(final Class<T> type, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method converts the retrieved map to a list of the specified key and value types.
     *
     * @param path The key whose associated value is to be returned.
     * @return a {@link TypeList} of the specified key and value types.
     */
    default TypeList asList(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a collection associated at the specified index and converts it to
     * the specified element type.
     *
     * @param <E>      The type of elements in the collection.
     * @param path     The index whose associated value is to be returned.
     * @param itemType The class of the items in the collection.
     * @return a collection of the specified type and element type.
     */
    default <E> List<E> asList(final Class<E> itemType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a collection associated with the specified key and converts it to
     * the specified collection type and element type.
     *
     * @param <T>      The type of the collection to be returned.
     * @param <E>      The type of elements in the collection.
     * @param path     The key whose associated value is to be returned.
     * @param output   The supplier providing a new collection instance.
     * @param itemType The class of the items in the collection.
     * @return a collection of the specified type and element type.
     */
    default <T extends Collection<E>, E> T asList(final Supplier<? extends T> output, final Class<E> itemType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param path The key whose associated value is to be returned.
     * @return a map of the specified key and value types.
     */
    default LinkedTypeMap asMap(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param <K>       The type of keys in the returned map.
     * @param <V>       The type of values in the returned map.
     * @param path      The key whose associated value is to be returned.
     * @param keyType   The class of the map's key type.
     * @param valueType The class of the map's value type.
     * @return a map of the specified key and value types.
     */
    default <K, V> Map<K, V> asMap(final Class<K> keyType, final Class<V> valueType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param <K>       The type of keys in the returned map.
     * @param <V>       The type of values in the returned map.
     * @param <M>       The type of the map to be returned.
     * @param path      The key whose associated value is to be returned.
     * @param output    A supplier providing a new map instance.
     * @param keyType   The class of the map's key type.
     * @param valueType The class of the map's value type.
     * @return a map of the specified key and value types.
     */
    default <K, V, M extends Map<K, V>> M asMap(final Supplier<M> output, final Class<K> keyType, final Class<V> valueType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param <K>         The type of keys in the returned map.
     * @param <V>         The type of values in the returned map.
     * @param path        The key whose associated value is to be returned.
     * @param keyType     The class of the map's key type.
     * @param valueMapper A function that maps the input values to the desired value type.
     * @return a map of the specified key and value types.
     */
    default <K, V> Map<K, V> asMap(final Class<K> keyType, final Function<Object, V> valueMapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param <K>         The type of keys in the returned map.
     * @param <V>         The type of values in the returned map.
     * @param path        The key whose associated value is to be returned.
     * @param keyMapper   A function that maps the input keys to the desired key type.
     * @param valueMapper A function that maps the input values to the desired value type.
     * @return a map of the specified key and value types.
     */
    default <K, V> Map<K, V> asMap(final Function<Object, K> keyMapper, final Function<Object, V> valueMapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves a map of a specific type associated with the specified key.
     * This method converts the retrieved map to a map of the specified key and value types.
     *
     * @param <K>         The type of keys in the returned map.
     * @param <V>         The type of values in the returned map.
     * @param path        The key whose associated value is to be returned.
     * @param output      A supplier providing a new map instance.
     * @param keyMapper   A function that maps the input keys to the desired key type.
     * @param valueMapper A function that maps the input values to the desired value type.
     * @return a map of the specified key and value types.
     */
    default <K, V, M extends Map<K, V>> M asMap(final Supplier<M> output, final Function<Object, K> keyMapper, final Function<Object, V> valueMapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves an array of a specific type associated with the specified key.
     * This method is useful for cases where the type indicator is an array instance.
     *
     * @param <E>           The component type of the array.
     * @param path          The key whose associated value is to be returned.
     * @param typeIndicator An array instance indicating the type of array to return.
     * @param componentType The class of the array's component type.
     * @return an array of the specified component type.
     */
    default <E> E[] asArray(final E[] typeIndicator, final Class<E> componentType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Retrieves an array of a specific type associated with the specified key.
     * This method allows for custom array generation using a generator function.
     *
     * @param <E>           The component type of the array.
     * @param path          The key whose associated value is to be returned.
     * @param generator     A function to generate the array of the required size.
     * @param componentType The class of the array's component type.
     * @return an array of the specified component type.
     */
    default <E> E[] asArray(final IntFunction<E[]> generator, final Class<E> componentType, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts any object to its JSON representation.
     * This method intelligently dispatches the conversion task based on the type of the object,
     * handling Maps, Collections, Arrays (both primitive and object types), and other objects.
     *
     * @param path The key whose associated value is to be returned.
     * @return A JSON representation of the key value as a String.
     */
    default String toJson(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts any object to its JSON representation.
     * This method intelligently dispatches the conversion task based on the type of the object,
     * handling Maps, Collections, Arrays (both primitive and object types), and other objects.
     *
     * @return A JSON representation of itself as a String.
     */
    default String toJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a value at a specified path. If the path refers to a collection, the value is appended.
     * This method may throw an exception if the target collection is immutable or has fixed types.
     * It is recommended to use TypeLists or TypeSets instead of other collections when adding collections.
     *
     * @param pathAndValue An array where the path elements precede the value to add.
     * @return The current instance for method chaining.
     */
    default TypeInfo<C> addPathR(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a value at a specified path, replacing any existing value at that position.
     * This method may throw an exception if the target collection is immutable or has fixed types.
     * It is recommended to use TypeLists or TypeSets instead of other collections when adding collections.
     *
     * @param pathAndValue An array where the path elements precede the value to set.
     * @return The current instance for method chaining.
     */
    default TypeInfo<C> setPathR(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts or updates a value at a specified path, where the last path element is treated as a key.
     * This method may throw an exception if the target map is immutable or has fixed types.
     * It is recommended to use TypeMaps when adding maps.
     *
     * @param pathAndValue An array where the path elements precede the key and value to insert or update.
     * @return The current instance for method chaining.
     */
    default TypeInfo<C> putPathR(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a value at a specified path. If the path refers to a collection, the value is appended.
     * This method may throw an exception if the target collection is immutable or has fixed types.
     * It is recommended to use TypeLists or TypeSets instead of other collections when adding collections.
     *
     * @param pathAndValue An array where the path elements precede the value to add.
     * @return {@code true} if the value was added successfully, {@code false} otherwise.
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    default boolean addPath(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sets a value at a specified path, replacing any existing value at that position.
     * This method may throw an exception if the target collection is immutable or has fixed types.
     * It is recommended to use TypeLists or TypeSets instead of other collections when adding collections.
     *
     * @param pathAndValue An array where the path elements precede the value to set.
     * @return {@code true} if the value was added successfully, {@code false} otherwise.
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    default boolean setPath(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Inserts or updates a value at a specified path, where the last path element is treated as a key.
     * This method may throw an exception if the target map is immutable or has fixed types.
     * It is recommended to use TypeMaps when adding maps.
     *
     * @param pathAndValue An array where the path elements precede the key and value to insert or update.
     * @return {@code true} if the value was added successfully, {@code false} otherwise.
     */
    @SuppressWarnings({ "unchecked", "rawtypes" })
    default boolean putPath(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if a specified path contains a given value or key.
     *
     * @param pathAndValue An array where the path elements precede the value or key to check.
     * @return {@code true} if the path contains the value or key, {@code false} otherwise.
     */
    default boolean containsPath(final Object... pathAndValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns {@code true}, otherwise {@code false}.
     *
     * @param path The key whose associated value
     * @return {@code true} if a value is present, otherwise {@code false}
     */
    default boolean isPresent(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is  not present, returns {@code true}, otherwise
     * {@code false}.
     *
     * @param path The key whose associated value
     * @return {@code true} if a value is not present, otherwise {@code false}
     */
    default boolean isEmpty(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, performs the given action with the value,
     * otherwise does nothing.
     *
     * @param action the action to be performed, if a value is present
     * @param path   The key whose associated value
     * @return The current instance for method chaining.
     */
    default TypeInfo<C> ifPresent(final Consumer<? super Type<?>> action, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, performs the given action with the value,
     * otherwise performs the given empty-based action.
     *
     * @param action the action to be performed, if a value is present
     * @param orElse the empty-based action to be performed, if no value is present
     * @param path   The key whose associated value
     * @return The current instance for method chaining.
     */
    default TypeInfo<C> ifPresentOrElse(final Consumer<? super Type<?>> action, final Runnable orElse, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, and the value matches the given predicate,
     * returns an {@link Type} describing the value, otherwise returns an
     * empty {@link Type}.
     *
     * @param predicate the predicate to apply to a value, if present
     * @param path      The key whose associated value
     * @return an {@link Type} describing the value of this
     * {@link Type}, if a value is present and the value matches the
     * given predicate, otherwise an empty {@link Type}
     */
    default Type<?> filter(final Predicate<Type<?>> predicate, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns an {@link Type} the result of applying the given mapping function to
     * the value, otherwise returns an empty {@link Type}.
     *
     * <p>If the mapping function returns a {@code null} result then this method
     * returns an empty {@link Type}.
     *
     * @param mapper the mapping function to apply to a value, if present
     * @param path   The key whose associated value
     * @return an {@link Type} describing the result of applying a mapping
     */
    default <R> Type<R> map(final Function<Type<?>, ? extends R> mapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the result of applying the given
     * {@link Type}-bearing mapping function to the value, otherwise returns
     * an empty {@link Type}.
     *
     * @param mapper the mapping function to apply to a value, if present
     * @param path   The key whose associated value
     * @return the result of applying an {@link Type}-bearing mapping
     * function to the value of this {@link Type}, if a value is
     * present, otherwise an empty {@link Type}
     */
    default <R> Type<R> flatMap(final Function<Type<?>, ? extends Type<? extends R>> mapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the result of applying the given
     * {@link Type}-bearing mapping function to the value, otherwise returns
     * an empty {@link Type}.
     *
     * @param mapper the mapping function to apply to a value, if present
     * @param path   The key whose associated value
     * @return the result of applying an {@link Type}-bearing mapping
     * function to the value of this {@link Type}, if a value is
     * present, otherwise an empty {@link Type}
     */
    @SuppressWarnings({ "unchecked", "java:S2789", "java:S4968" })
    default <R> Type<R> flatOpt(final Function<Type<?>, ? extends Optional<? extends R>> mapper, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns an {@link Type} describing the value,
     * otherwise returns an {@link Type} produced by the supplying function.
     * It's recommended to use {@link #asOpt(Object...)} then {@link Type#map(Function)} first and then do the {@code or} instead.
     *
     * @param supplier the supplying function that produces a value to be returned
     * @param path     The key whose associated value
     * @return returns an {@link Type} describing the value of this
     * {@link Type}, if a value is present, otherwise an
     * {@link Type} produced by the supplying function.
     */
    @SuppressWarnings("unchecked")
    default <R> Type<R> or(final Supplier<? extends R> supplier, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns a sequential {@link Stream} containing
     * only that value or in case of {@link Iterable} returns values.
     *
     * @param path The key whose associated value
     * @return the value(s) as a {@link Stream}
     */
    @SuppressWarnings("unchecked")
    default Stream<Type<?>> stream(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the value, otherwise returns {@code other}.
     *
     * @param other the value to be returned, if no value is present.  May be {@code null}.
     * @param path  The key whose associated value
     * @return the value, if present, otherwise {@code other}
     */
    default Object orElse(final Object other, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the value, otherwise returns the result
     * produced by the supplying function.
     *
     * @param supplier the supplying function that produces a value to be returned
     * @param path     The key whose associated value
     * @return the value, if present, otherwise the result produced by the
     * supplying function
     */
    default Object orElseGet(final Supplier<Object> supplier, final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the value, otherwise throws  {@code NoSuchElementException}.
     *
     * @param path The key whose associated value
     * @return the non-{@code null} value described by this {@code Optional}
     */
    default Object orElseThrow(final Object... path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a value is present, returns the value, otherwise throws exception
     *
     * @param exceptionSupplier the supplying function that produces an exception to be thrown
     * @param path              The key whose associated value
     * @return the non-{@code null} value described by this {@code Optional}
     */
    default <X extends Throwable> Object orElseThrow(final Supplier<? extends X> exceptionSupplier, final Object... path) throws X {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Type<?> toType(final Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
