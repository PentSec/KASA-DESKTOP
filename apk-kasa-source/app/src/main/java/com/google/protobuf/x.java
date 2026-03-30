package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LazyField.java */
/* JADX INFO: loaded from: classes2.dex */
public class x extends y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f9182f;

    /* JADX INFO: compiled from: LazyField.java */
    static class b<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, x> f9183a;

        public x a() {
            return this.f9183a.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f9183a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            x value = this.f9183a.getValue();
            if (value == null) {
                return null;
            }
            return value.g();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (obj instanceof f0) {
                return this.f9183a.getValue().e((f0) obj);
            }
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }

        private b(Map.Entry<K, x> entry) {
            this.f9183a = entry;
        }
    }

    /* JADX INFO: compiled from: LazyField.java */
    static class c<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f9184a;

        public c(Iterator<Map.Entry<K, Object>> it) {
            this.f9184a = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f9184a.next();
            return next.getValue() instanceof x ? new b(next) : next;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9184a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f9184a.remove();
        }
    }

    public x(f0 f0Var, s sVar, ByteString byteString) {
        super(sVar, byteString);
        this.f9182f = f0Var;
    }

    public boolean equals(Object obj) {
        return g().equals(obj);
    }

    public f0 g() {
        return d(this.f9182f);
    }

    public int hashCode() {
        return g().hashCode();
    }

    public String toString() {
        return g().toString();
    }
}
