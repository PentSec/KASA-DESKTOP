package io.netty.handler.codec;

import io.netty.handler.codec.Headers;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class EmptyHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    @Override // io.netty.handler.codec.Headers
    public T add(K k11, V v11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addBoolean(K k11, boolean z11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addByte(K k11, byte b11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addChar(K k11, char c11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addDouble(K k11, double d11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addFloat(K k11, float f11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addInt(K k11, int i11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addLong(K k11, long j11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addShort(K k11, short s11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addTimeMillis(K k11, long j11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T clear() {
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsBoolean(K k11, boolean z11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsByte(K k11, byte b11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsChar(K k11, char c11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsDouble(K k11, double d11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsFloat(K k11, float f11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsInt(K k11, int i11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsLong(K k11, long j11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsObject(K k11, Object obj) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsShort(K k11, short s11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsTimeMillis(K k11, long j11) {
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return isEmpty() && ((Headers) obj).isEmpty();
        }
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAll(K k11) {
        return Collections.emptyList();
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAllAndRemove(K k11) {
        return Collections.emptyList();
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBoolean(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBooleanAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByte(K k11, byte b11) {
        return b11;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByteAndRemove(K k11, byte b11) {
        return b11;
    }

    @Override // io.netty.handler.codec.Headers
    public char getChar(K k11, char c11) {
        return c11;
    }

    @Override // io.netty.handler.codec.Headers
    public char getCharAndRemove(K k11, char c11) {
        return c11;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDouble(K k11, double d11) {
        return d11;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDoubleAndRemove(K k11, double d11) {
        return d11;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloat(K k11, float f11) {
        return f11;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloatAndRemove(K k11, float f11) {
        return f11;
    }

    @Override // io.netty.handler.codec.Headers
    public int getInt(K k11, int i11) {
        return i11;
    }

    @Override // io.netty.handler.codec.Headers
    public int getIntAndRemove(K k11, int i11) {
        return i11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLong(K k11, long j11) {
        return j11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLongAndRemove(K k11, long j11) {
        return j11;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShort(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShortAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillis(K k11, long j11) {
        return j11;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillisAndRemove(K k11, long j11) {
        return j11;
    }

    public int hashCode() {
        return -1028477387;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        return true;
    }

    @Override // io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return Collections.emptyList().iterator();
    }

    @Override // io.netty.handler.codec.Headers
    public Set<K> names() {
        return Collections.emptySet();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean remove(K k11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, V v11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setBoolean(K k11, boolean z11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setByte(K k11, byte b11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setChar(K k11, char c11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setDouble(K k11, double d11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setFloat(K k11, float f11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setInt(K k11, int i11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setLong(K k11, long j11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Object obj) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setShort(K k11, short s11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setTimeMillis(K k11, long j11) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return 0;
    }

    public String toString() {
        return getClass().getSimpleName() + "[]";
    }

    public Iterator<V> valueIterator(K k11) {
        return Collections.emptyList().iterator();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k11, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k11, V v11) {
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k11, V v11) {
        return v11;
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k11, V v11) {
        return v11;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBoolean(K k11, boolean z11) {
        return z11;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBooleanAndRemove(K k11, boolean z11) {
        return z11;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByte(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByteAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getChar(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getCharAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDouble(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDoubleAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloat(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloatAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getInt(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getIntAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLong(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLongAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShort(K k11, short s11) {
        return s11;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShortAndRemove(K k11, short s11) {
        return s11;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillis(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillisAndRemove(K k11) {
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Iterable<?> iterable) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k11, V... vArr) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k11, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k11, V... vArr) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k11, Object... objArr) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T add(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    @Override // io.netty.handler.codec.Headers
    public T set(Headers<? extends K, ? extends V, ?> headers) {
        throw new UnsupportedOperationException("read only");
    }

    private T thisT() {
        return this;
    }
}
