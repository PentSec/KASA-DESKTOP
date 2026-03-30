package com.google.common.collect;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MultimapBuilder<K0, V0> {

    private static final class ArrayListSupplier<V> implements com.google.common.base.q<List<V>>, Serializable {
        private final int expectedValuesPerKey;

        ArrayListSupplier(int expectedValuesPerKey) {
            this.expectedValuesPerKey = l.b(expectedValuesPerKey, "expectedValuesPerKey");
        }

        @Override // com.google.common.base.q
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    class a extends d<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f7639a;

        a(final int val$expectedKeys) {
            this.f7639a = val$expectedKeys;
        }

        @Override // com.google.common.collect.MultimapBuilder.d
        <K, V> Map<K, Collection<V>> c() {
            return p0.d(this.f7639a);
        }
    }

    class b extends d<K0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f7640a;

        b(final Comparator val$comparator) {
            this.f7640a = val$comparator;
        }

        @Override // com.google.common.collect.MultimapBuilder.d
        <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.f7640a);
        }
    }

    public static abstract class c<K0, V0> extends MultimapBuilder<K0, V0> {
        c() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> g0<K, V> e();
    }

    public static abstract class d<K0> {

        class a extends c<K0, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f7641a;

            a(final int val$expectedValuesPerKey) {
                this.f7641a = val$expectedValuesPerKey;
            }

            @Override // com.google.common.collect.MultimapBuilder.c
            public <K extends K0, V> g0<K, V> e() {
                return Multimaps.b(d.this.c(), new ArrayListSupplier(this.f7641a));
            }
        }

        d() {
        }

        public c<K0, Object> a() {
            return b(2);
        }

        public c<K0, Object> b(int expectedValuesPerKey) {
            l.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new a(expectedValuesPerKey);
        }

        abstract <K extends K0, V> Map<K, Collection<V>> c();
    }

    /* synthetic */ MultimapBuilder(a aVar) {
        this();
    }

    public static d<Object> a() {
        return b(8);
    }

    public static d<Object> b(int expectedKeys) {
        l.b(expectedKeys, "expectedKeys");
        return new a(expectedKeys);
    }

    public static d<Comparable> c() {
        return d(Ordering.natural());
    }

    public static <K0> d<K0> d(Comparator<K0> comparator) {
        com.google.common.base.l.r(comparator);
        return new b(comparator);
    }

    private MultimapBuilder() {
    }
}
