package com.google.common.collect;

import com.google.common.collect.b1;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class Tables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.common.base.e<? extends Map<?, ?>, ? extends Map<?, ?>> f7733a = new a();

    static final class ImmutableCell<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final C columnKey;
        private final R rowKey;
        private final V value;

        ImmutableCell(R rowKey, C columnKey, V value) {
            this.rowKey = rowKey;
            this.columnKey = columnKey;
            this.value = value;
        }

        @Override // com.google.common.collect.b1.a
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.b1.a
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.b1.a
        public V getValue() {
            return this.value;
        }
    }

    class a implements com.google.common.base.e<Map<Object, Object>, Map<Object, Object>> {
        a() {
        }

        @Override // com.google.common.base.e
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Object, Object> apply(Map<Object, Object> input) {
            return Collections.unmodifiableMap(input);
        }
    }

    static abstract class b<R, C, V> implements b1.a<R, C, V> {
        b() {
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b1.a)) {
                return false;
            }
            b1.a aVar = (b1.a) obj;
            return com.google.common.base.i.a(getRowKey(), aVar.getRowKey()) && com.google.common.base.i.a(getColumnKey(), aVar.getColumnKey()) && com.google.common.base.i.a(getValue(), aVar.getValue());
        }

        public int hashCode() {
            return com.google.common.base.i.b(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            return "(" + getRowKey() + SSLClient.COMMA + getColumnKey() + ")=" + getValue();
        }
    }

    static boolean a(b1<?, ?, ?> table, Object obj) {
        if (obj == table) {
            return true;
        }
        if (obj instanceof b1) {
            return table.cellSet().equals(((b1) obj).cellSet());
        }
        return false;
    }

    public static <R, C, V> b1.a<R, C, V> b(R rowKey, C columnKey, V value) {
        return new ImmutableCell(rowKey, columnKey, value);
    }
}
