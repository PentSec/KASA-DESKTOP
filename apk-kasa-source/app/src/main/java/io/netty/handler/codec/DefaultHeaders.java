package io.netty.handler.codec;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.netty.handler.codec.Headers;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    static final int HASH_CODE_SEED = -1028477387;
    private final HeaderEntry<K, V>[] entries;
    private final byte hashMask;
    private final HashingStrategy<K> hashingStrategy;
    protected final HeaderEntry<K, V> head;
    private final NameValidator<K> nameValidator;
    int size;
    private final ValueConverter<V> valueConverter;

    private final class HeaderIterator implements Iterator<Map.Entry<K, V>> {
        private HeaderEntry<K, V> current;

        private HeaderIterator() {
            this.current = DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current.after != DefaultHeaders.this.head;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("read only");
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            HeaderEntry<K, V> headerEntry = this.current.after;
            this.current = headerEntry;
            if (headerEntry != DefaultHeaders.this.head) {
                return headerEntry;
            }
            throw new NoSuchElementException();
        }
    }

    public interface NameValidator<K> {
        public static final NameValidator NOT_NULL = new NameValidator() { // from class: io.netty.handler.codec.DefaultHeaders.NameValidator.1
            @Override // io.netty.handler.codec.DefaultHeaders.NameValidator
            public void validateName(Object obj) {
                ObjectUtil.checkNotNull(obj, AppMeasurementSdk.ConditionalUserProperty.NAME);
            }
        };

        void validateName(K k11);
    }

    private final class ValueIterator implements Iterator<V> {
        private final int hash;
        private final K name;
        private HeaderEntry<K, V> next;
        private HeaderEntry<K, V> previous;
        private HeaderEntry<K, V> removalPrevious;

        ValueIterator(K k11) {
            this.name = (K) ObjectUtil.checkNotNull(k11, AppMeasurementSdk.ConditionalUserProperty.NAME);
            int iHashCode = DefaultHeaders.this.hashingStrategy.hashCode(k11);
            this.hash = iHashCode;
            calculateNext(DefaultHeaders.this.entries[DefaultHeaders.this.index(iHashCode)]);
        }

        private void calculateNext(HeaderEntry<K, V> headerEntry) {
            while (headerEntry != null) {
                if (headerEntry.hash == this.hash && DefaultHeaders.this.hashingStrategy.equals(this.name, headerEntry.key)) {
                    this.next = headerEntry;
                    return;
                }
                headerEntry = headerEntry.next;
            }
            this.next = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public V next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            HeaderEntry<K, V> headerEntry = this.previous;
            if (headerEntry != null) {
                this.removalPrevious = headerEntry;
            }
            HeaderEntry<K, V> headerEntry2 = this.next;
            this.previous = headerEntry2;
            calculateNext(headerEntry2.next);
            return this.previous.value;
        }

        @Override // java.util.Iterator
        public void remove() {
            HeaderEntry<K, V> headerEntry = this.previous;
            if (headerEntry == null) {
                throw new IllegalStateException();
            }
            this.removalPrevious = DefaultHeaders.this.remove0(headerEntry, this.removalPrevious);
            this.previous = null;
        }
    }

    public DefaultHeaders(ValueConverter<V> valueConverter) {
        this(HashingStrategy.JAVA_HASHER, valueConverter);
    }

    private void add0(int i11, int i12, K k11, V v11) {
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        headerEntryArr[i12] = newHeaderEntry(i11, k11, v11, headerEntryArr[i12]);
        this.size++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int index(int i11) {
        return i11 & this.hashMask;
    }

    private V remove0(int i11, int i12, K k11) {
        HeaderEntry<K, V> headerEntry = this.entries[i12];
        V v11 = null;
        if (headerEntry == null) {
            return null;
        }
        for (HeaderEntry<K, V> headerEntry2 = headerEntry.next; headerEntry2 != null; headerEntry2 = headerEntry.next) {
            if (headerEntry2.hash == i11 && this.hashingStrategy.equals(k11, headerEntry2.key)) {
                v11 = headerEntry2.value;
                headerEntry.next = headerEntry2.next;
                headerEntry2.remove();
                this.size--;
            } else {
                headerEntry = headerEntry2;
            }
        }
        HeaderEntry<K, V> headerEntry3 = this.entries[i12];
        if (headerEntry3.hash == i11 && this.hashingStrategy.equals(k11, headerEntry3.key)) {
            if (v11 == null) {
                v11 = headerEntry3.value;
            }
            this.entries[i12] = headerEntry3.next;
            headerEntry3.remove();
            this.size--;
        }
        return v11;
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k11, V v11) {
        this.nameValidator.validateName(k11);
        ObjectUtil.checkNotNull(v11, "value");
        int iHashCode = this.hashingStrategy.hashCode(k11);
        add0(iHashCode, index(iHashCode), k11, v11);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addBoolean(K k11, boolean z11) {
        return (T) add(k11, this.valueConverter.convertBoolean(z11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addByte(K k11, byte b11) {
        return (T) add(k11, this.valueConverter.convertByte(b11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addChar(K k11, char c11) {
        return (T) add(k11, this.valueConverter.convertChar(c11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addDouble(K k11, double d11) {
        return (T) add(k11, this.valueConverter.convertDouble(d11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addFloat(K k11, float f11) {
        return (T) add(k11, this.valueConverter.convertFloat(f11));
    }

    protected void addImpl(Headers<? extends K, ? extends V, ?> headers) {
        if (!(headers instanceof DefaultHeaders)) {
            for (Map.Entry<? extends K, ? extends V> entry : headers) {
                add(entry.getKey(), entry.getValue());
            }
            return;
        }
        DefaultHeaders defaultHeaders = (DefaultHeaders) headers;
        HeaderEntry<K, V> headerEntry = defaultHeaders.head.after;
        if (defaultHeaders.hashingStrategy == this.hashingStrategy && defaultHeaders.nameValidator == this.nameValidator) {
            while (headerEntry != defaultHeaders.head) {
                int i11 = headerEntry.hash;
                add0(i11, index(i11), headerEntry.key, headerEntry.value);
                headerEntry = headerEntry.after;
            }
        } else {
            while (headerEntry != defaultHeaders.head) {
                add(headerEntry.key, headerEntry.value);
                headerEntry = headerEntry.after;
            }
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T addInt(K k11, int i11) {
        return (T) add(k11, this.valueConverter.convertInt(i11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addLong(K k11, long j11) {
        return (T) add(k11, this.valueConverter.convertLong(j11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Object obj) {
        return (T) add(k11, this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value")));
    }

    @Override // io.netty.handler.codec.Headers
    public T addShort(K k11, short s11) {
        return (T) add(k11, this.valueConverter.convertShort(s11));
    }

    @Override // io.netty.handler.codec.Headers
    public T addTimeMillis(K k11, long j11) {
        return (T) add(k11, this.valueConverter.convertTimeMillis(j11));
    }

    @Override // io.netty.handler.codec.Headers
    public T clear() {
        Arrays.fill(this.entries, (Object) null);
        HeaderEntry<K, V> headerEntry = this.head;
        headerEntry.after = headerEntry;
        headerEntry.before = headerEntry;
        this.size = 0;
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k11) {
        return get(k11) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsBoolean(K k11, boolean z11) {
        return contains(k11, this.valueConverter.convertBoolean(z11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsByte(K k11, byte b11) {
        return contains(k11, this.valueConverter.convertByte(b11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsChar(K k11, char c11) {
        return contains(k11, this.valueConverter.convertChar(c11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsDouble(K k11, double d11) {
        return contains(k11, this.valueConverter.convertDouble(d11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsFloat(K k11, float f11) {
        return contains(k11, this.valueConverter.convertFloat(f11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsInt(K k11, int i11) {
        return contains(k11, this.valueConverter.convertInt(i11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsLong(K k11, long j11) {
        return contains(k11, this.valueConverter.convertLong(j11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsObject(K k11, Object obj) {
        return contains(k11, this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value")));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsShort(K k11, short s11) {
        return contains(k11, this.valueConverter.convertShort(s11));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsTimeMillis(K k11, long j11) {
        return contains(k11, this.valueConverter.convertTimeMillis(j11));
    }

    public DefaultHeaders<K, V, T> copy() {
        DefaultHeaders<K, V, T> defaultHeaders = new DefaultHeaders<>(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
        defaultHeaders.addImpl(this);
        return defaultHeaders;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return equals((Headers) obj, HashingStrategy.JAVA_HASHER);
        }
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k11) {
        ObjectUtil.checkNotNull(k11, AppMeasurementSdk.ConditionalUserProperty.NAME);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        V v11 = null;
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k11, headerEntry.key)) {
                v11 = headerEntry.value;
            }
        }
        return v11;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAll(K k11) {
        ObjectUtil.checkNotNull(k11, AppMeasurementSdk.ConditionalUserProperty.NAME);
        LinkedList linkedList = new LinkedList();
        int iHashCode = this.hashingStrategy.hashCode(k11);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k11, headerEntry.key)) {
                linkedList.addFirst(headerEntry.getValue());
            }
        }
        return linkedList;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAllAndRemove(K k11) {
        List<V> all = getAll(k11);
        remove(k11);
        return all;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k11) {
        int iHashCode = this.hashingStrategy.hashCode(k11);
        return (V) remove0(iHashCode, index(iHashCode), ObjectUtil.checkNotNull(k11, AppMeasurementSdk.ConditionalUserProperty.NAME));
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBoolean(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Boolean.valueOf(this.valueConverter.convertToBoolean(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBooleanAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Boolean.valueOf(this.valueConverter.convertToBoolean(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByte(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Byte.valueOf(this.valueConverter.convertToByte(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByteAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Byte.valueOf(this.valueConverter.convertToByte(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Character getChar(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Character.valueOf(this.valueConverter.convertToChar(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Character getCharAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Character.valueOf(this.valueConverter.convertToChar(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDouble(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Double.valueOf(this.valueConverter.convertToDouble(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDoubleAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Double.valueOf(this.valueConverter.convertToDouble(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloat(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Float.valueOf(this.valueConverter.convertToFloat(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloatAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Float.valueOf(this.valueConverter.convertToFloat(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getInt(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Integer.valueOf(this.valueConverter.convertToInt(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getIntAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Integer.valueOf(this.valueConverter.convertToInt(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLong(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Long.valueOf(this.valueConverter.convertToLong(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLongAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Long.valueOf(this.valueConverter.convertToLong(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShort(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Short.valueOf(this.valueConverter.convertToShort(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShortAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Short.valueOf(this.valueConverter.convertToShort(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillis(K k11) {
        V v11 = get(k11);
        if (v11 == null) {
            return null;
        }
        try {
            return Long.valueOf(this.valueConverter.convertToTimeMillis(v11));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillisAndRemove(K k11) {
        V andRemove = getAndRemove(k11);
        if (andRemove == null) {
            return null;
        }
        try {
            return Long.valueOf(this.valueConverter.convertToTimeMillis(andRemove));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public int hashCode() {
        return hashCode(HashingStrategy.JAVA_HASHER);
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        HeaderEntry<K, V> headerEntry = this.head;
        return headerEntry == headerEntry.after;
    }

    @Override // io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new HeaderIterator();
    }

    @Override // io.netty.handler.codec.Headers
    public Set<K> names() {
        if (isEmpty()) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        for (HeaderEntry<K, V> headerEntry = this.head.after; headerEntry != this.head; headerEntry = headerEntry.after) {
            linkedHashSet.add(headerEntry.getKey());
        }
        return linkedHashSet;
    }

    protected HeaderEntry<K, V> newHeaderEntry(int i11, K k11, V v11, HeaderEntry<K, V> headerEntry) {
        return new HeaderEntry<>(i11, k11, v11, headerEntry, this.head);
    }

    @Override // io.netty.handler.codec.Headers
    public boolean remove(K k11) {
        return getAndRemove(k11) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, V v11) {
        this.nameValidator.validateName(k11);
        ObjectUtil.checkNotNull(v11, "value");
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k11);
        add0(iHashCode, iIndex, k11, v11);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            Iterator<? extends K> it = headers.names().iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            addImpl(headers);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setBoolean(K k11, boolean z11) {
        return (T) set(k11, this.valueConverter.convertBoolean(z11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setByte(K k11, byte b11) {
        return (T) set(k11, this.valueConverter.convertByte(b11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setChar(K k11, char c11) {
        return (T) set(k11, this.valueConverter.convertChar(c11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setDouble(K k11, double d11) {
        return (T) set(k11, this.valueConverter.convertDouble(d11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setFloat(K k11, float f11) {
        return (T) set(k11, this.valueConverter.convertFloat(f11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setInt(K k11, int i11) {
        return (T) set(k11, this.valueConverter.convertInt(i11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setLong(K k11, long j11) {
        return (T) set(k11, this.valueConverter.convertLong(j11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Object obj) {
        ObjectUtil.checkNotNull(obj, "value");
        return (T) set(k11, ObjectUtil.checkNotNull(this.valueConverter.convertObject(obj), "convertedValue"));
    }

    @Override // io.netty.handler.codec.Headers
    public T setShort(K k11, short s11) {
        return (T) set(k11, this.valueConverter.convertShort(s11));
    }

    @Override // io.netty.handler.codec.Headers
    public T setTimeMillis(K k11, long j11) {
        return (T) set(k11, this.valueConverter.convertTimeMillis(j11));
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return this.size;
    }

    public String toString() {
        return HeadersUtils.toString(getClass(), iterator(), size());
    }

    protected ValueConverter<V> valueConverter() {
        return this.valueConverter;
    }

    public Iterator<V> valueIterator(K k11) {
        return new ValueIterator(k11);
    }

    public DefaultHeaders(ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(HashingStrategy.JAVA_HASHER, valueConverter, nameValidator);
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            addObject(k11, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k11, V v11) {
        return contains(k11, v11, HashingStrategy.JAVA_HASHER);
    }

    public final int hashCode(HashingStrategy<V> hashingStrategy) {
        int iHashCode = HASH_CODE_SEED;
        for (K k11 : names()) {
            iHashCode = (iHashCode * 31) + this.hashingStrategy.hashCode(k11);
            List<V> all = getAll(k11);
            for (int i11 = 0; i11 < all.size(); i11++) {
                iHashCode = (iHashCode * 31) + hashingStrategy.hashCode(all.get(i11));
            }
        }
        return iHashCode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static class HeaderEntry<K, V> implements Map.Entry<K, V> {
        protected HeaderEntry<K, V> after;
        protected HeaderEntry<K, V> before;
        protected final int hash;
        protected final K key;
        protected HeaderEntry<K, V> next;
        protected V value;

        protected HeaderEntry(int i11, K k11) {
            this.hash = i11;
            this.key = k11;
        }

        public final HeaderEntry<K, V> after() {
            return this.after;
        }

        public final HeaderEntry<K, V> before() {
            return this.before;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            if (getKey() == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!getKey().equals(entry.getKey())) {
                return false;
            }
            if (getValue() == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!getValue().equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k11 = this.key;
            int iHashCode = k11 == null ? 0 : k11.hashCode();
            V v11 = this.value;
            return iHashCode ^ (v11 != null ? v11.hashCode() : 0);
        }

        protected final void pointNeighborsToThis() {
            this.before.after = this;
            this.after.before = this;
        }

        protected void remove() {
            HeaderEntry<K, V> headerEntry = this.before;
            headerEntry.after = this.after;
            this.after.before = headerEntry;
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v11) {
            ObjectUtil.checkNotNull(v11, "value");
            V v12 = this.value;
            this.value = v11;
            return v12;
        }

        public final String toString() {
            return this.key.toString() + '=' + this.value.toString();
        }

        HeaderEntry(int i11, K k11, V v11, HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
            this.hash = i11;
            this.key = k11;
            this.value = v11;
            this.next = headerEntry;
            this.after = headerEntry2;
            this.before = headerEntry2.before;
            pointNeighborsToThis();
        }

        HeaderEntry() {
            this.hash = -1;
            this.key = null;
            this.after = this;
            this.before = this;
        }
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter) {
        this(hashingStrategy, valueConverter, NameValidator.NOT_NULL);
    }

    public final boolean contains(K k11, V v11, HashingStrategy<? super V> hashingStrategy) {
        ObjectUtil.checkNotNull(k11, AppMeasurementSdk.ConditionalUserProperty.NAME);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        for (HeaderEntry<K, V> headerEntry = this.entries[index(iHashCode)]; headerEntry != null; headerEntry = headerEntry.next) {
            if (headerEntry.hash == iHashCode && this.hashingStrategy.equals(k11, headerEntry.key) && hashingStrategy.equals(v11, headerEntry.value)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Headers<K, V, ?> headers, HashingStrategy<V> hashingStrategy) {
        if (headers.size() != size()) {
            return false;
        }
        if (this == headers) {
            return true;
        }
        for (K k11 : names()) {
            List<V> all = headers.getAll(k11);
            List<V> all2 = getAll(k11);
            if (all.size() != all2.size()) {
                return false;
            }
            for (int i11 = 0; i11 < all.size(); i11++) {
                if (!hashingStrategy.equals(all.get(i11), all2.get(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k11, V v11) {
        V andRemove = getAndRemove(k11);
        return andRemove == null ? v11 : andRemove;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBoolean(K k11, boolean z11) {
        Boolean bool = getBoolean(k11);
        return bool != null ? bool.booleanValue() : z11;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBooleanAndRemove(K k11, boolean z11) {
        Boolean booleanAndRemove = getBooleanAndRemove(k11);
        return booleanAndRemove != null ? booleanAndRemove.booleanValue() : z11;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByte(K k11, byte b11) {
        Byte b12 = getByte(k11);
        return b12 != null ? b12.byteValue() : b11;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByteAndRemove(K k11, byte b11) {
        Byte byteAndRemove = getByteAndRemove(k11);
        return byteAndRemove != null ? byteAndRemove.byteValue() : b11;
    }

    @Override // io.netty.handler.codec.Headers
    public char getChar(K k11, char c11) {
        Character ch2 = getChar(k11);
        return ch2 != null ? ch2.charValue() : c11;
    }

    @Override // io.netty.handler.codec.Headers
    public char getCharAndRemove(K k11, char c11) {
        Character charAndRemove = getCharAndRemove(k11);
        return charAndRemove != null ? charAndRemove.charValue() : c11;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDouble(K k11, double d11) {
        Double d12 = getDouble(k11);
        return d12 != null ? d12.doubleValue() : d11;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDoubleAndRemove(K k11, double d11) {
        Double doubleAndRemove = getDoubleAndRemove(k11);
        return doubleAndRemove != null ? doubleAndRemove.doubleValue() : d11;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloat(K k11, float f11) {
        Float f12 = getFloat(k11);
        return f12 != null ? f12.floatValue() : f11;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloatAndRemove(K k11, float f11) {
        Float floatAndRemove = getFloatAndRemove(k11);
        return floatAndRemove != null ? floatAndRemove.floatValue() : f11;
    }

    @Override // io.netty.handler.codec.Headers
    public int getInt(K k11, int i11) {
        Integer num = getInt(k11);
        return num != null ? num.intValue() : i11;
    }

    @Override // io.netty.handler.codec.Headers
    public int getIntAndRemove(K k11, int i11) {
        Integer intAndRemove = getIntAndRemove(k11);
        return intAndRemove != null ? intAndRemove.intValue() : i11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLong(K k11, long j11) {
        Long l11 = getLong(k11);
        return l11 != null ? l11.longValue() : j11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLongAndRemove(K k11, long j11) {
        Long longAndRemove = getLongAndRemove(k11);
        return longAndRemove != null ? longAndRemove.longValue() : j11;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShort(K k11, short s11) {
        Short sh2 = getShort(k11);
        return sh2 != null ? sh2.shortValue() : s11;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShortAndRemove(K k11, short s11) {
        Short shortAndRemove = getShortAndRemove(k11);
        return shortAndRemove != null ? shortAndRemove.shortValue() : s11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillis(K k11, long j11) {
        Long timeMillis = getTimeMillis(k11);
        return timeMillis != null ? timeMillis.longValue() : j11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillisAndRemove(K k11, long j11) {
        Long timeMillisAndRemove = getTimeMillisAndRemove(k11);
        return timeMillisAndRemove != null ? timeMillisAndRemove.longValue() : j11;
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator) {
        this(hashingStrategy, valueConverter, nameValidator, 16);
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Iterable<?> iterable) {
        Object next;
        this.nameValidator.validateName(k11);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k11);
        Iterator<?> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k11, this.valueConverter.convertObject(next));
        }
        return (T) thisT();
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, NameValidator<K> nameValidator, int i11) {
        this.valueConverter = (ValueConverter) ObjectUtil.checkNotNull(valueConverter, "valueConverter");
        this.nameValidator = (NameValidator) ObjectUtil.checkNotNull(nameValidator, "nameValidator");
        this.hashingStrategy = (HashingStrategy) ObjectUtil.checkNotNull(hashingStrategy, "nameHashingStrategy");
        this.entries = new HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i11, 128)))];
        this.hashMask = (byte) (r2.length - 1);
        this.head = new HeaderEntry<>();
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Object... objArr) {
        for (Object obj : objArr) {
            addObject(k11, obj);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k11, Iterable<? extends V> iterable) {
        this.nameValidator.validateName(k11);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext()) {
            add0(iHashCode, iIndex, k11, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k11, V v11) {
        V v12 = get(k11);
        return v12 == null ? v11 : v12;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, Iterable<? extends V> iterable) {
        V next;
        this.nameValidator.validateName(k11);
        ObjectUtil.checkNotNull(iterable, "values");
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k11);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            add0(iHashCode, iIndex, k11, next);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Object... objArr) {
        this.nameValidator.validateName(k11);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k11);
        for (Object obj : objArr) {
            if (obj == null) {
                break;
            }
            add0(iHashCode, iIndex, k11, this.valueConverter.convertObject(obj));
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k11, V... vArr) {
        this.nameValidator.validateName(k11);
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        for (V v11 : vArr) {
            add0(iHashCode, iIndex, k11, v11);
        }
        return (T) thisT();
    }

    private T thisT() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HeaderEntry<K, V> remove0(HeaderEntry<K, V> headerEntry, HeaderEntry<K, V> headerEntry2) {
        int iIndex = index(headerEntry.hash);
        HeaderEntry<K, V>[] headerEntryArr = this.entries;
        if (headerEntryArr[iIndex] == headerEntry) {
            headerEntry2 = headerEntry.next;
            headerEntryArr[iIndex] = headerEntry2;
        } else {
            headerEntry2.next = headerEntry.next;
        }
        headerEntry.remove();
        this.size--;
        return headerEntry2;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, V... vArr) {
        this.nameValidator.validateName(k11);
        ObjectUtil.checkNotNull(vArr, "values");
        int iHashCode = this.hashingStrategy.hashCode(k11);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k11);
        for (V v11 : vArr) {
            if (v11 == null) {
                break;
            }
            add0(iHashCode, iIndex, k11, v11);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            addImpl(headers);
            return (T) thisT();
        }
        throw new IllegalArgumentException("can't add to itself.");
    }

    @Override // io.netty.handler.codec.Headers
    public T set(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            clear();
            addImpl(headers);
        }
        return (T) thisT();
    }
}
