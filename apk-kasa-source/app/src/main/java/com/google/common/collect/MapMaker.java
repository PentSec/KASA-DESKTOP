package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.g;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f7578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f7579b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f7580c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    MapMakerInternalMap.Strength f7581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MapMakerInternalMap.Strength f7582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Equivalence<Object> f7583f;

    enum Dummy {
        VALUE
    }

    public MapMaker a(int concurrencyLevel) {
        int i11 = this.f7580c;
        com.google.common.base.l.y(i11 == -1, "concurrency level was already set to %s", i11);
        com.google.common.base.l.d(concurrencyLevel > 0);
        this.f7580c = concurrencyLevel;
        return this;
    }

    int b() {
        int i11 = this.f7580c;
        if (i11 == -1) {
            return 4;
        }
        return i11;
    }

    int c() {
        int i11 = this.f7579b;
        if (i11 == -1) {
            return 16;
        }
        return i11;
    }

    Equivalence<Object> d() {
        return (Equivalence) com.google.common.base.g.a(this.f7583f, e().defaultEquivalence());
    }

    MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) com.google.common.base.g.a(this.f7581d, MapMakerInternalMap.Strength.STRONG);
    }

    MapMakerInternalMap.Strength f() {
        return (MapMakerInternalMap.Strength) com.google.common.base.g.a(this.f7582e, MapMakerInternalMap.Strength.STRONG);
    }

    public MapMaker g(int initialCapacity) {
        int i11 = this.f7579b;
        com.google.common.base.l.y(i11 == -1, "initial capacity was already set to %s", i11);
        com.google.common.base.l.d(initialCapacity >= 0);
        this.f7579b = initialCapacity;
        return this;
    }

    MapMaker h(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.f7583f;
        com.google.common.base.l.A(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f7583f = (Equivalence) com.google.common.base.l.r(equivalence);
        this.f7578a = true;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> i() {
        return !this.f7578a ? new ConcurrentHashMap(c(), 0.75f, b()) : MapMakerInternalMap.create(this);
    }

    MapMaker j(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f7581d;
        com.google.common.base.l.A(strength2 == null, "Key strength was already set to %s", strength2);
        this.f7581d = (MapMakerInternalMap.Strength) com.google.common.base.l.r(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f7578a = true;
        }
        return this;
    }

    MapMaker k(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f7582e;
        com.google.common.base.l.A(strength2 == null, "Value strength was already set to %s", strength2);
        this.f7582e = (MapMakerInternalMap.Strength) com.google.common.base.l.r(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f7578a = true;
        }
        return this;
    }

    public MapMaker l() {
        return j(MapMakerInternalMap.Strength.WEAK);
    }

    public String toString() {
        g.b bVarB = com.google.common.base.g.b(this);
        int i11 = this.f7579b;
        if (i11 != -1) {
            bVarB.b("initialCapacity", i11);
        }
        int i12 = this.f7580c;
        if (i12 != -1) {
            bVarB.b("concurrencyLevel", i12);
        }
        MapMakerInternalMap.Strength strength = this.f7581d;
        if (strength != null) {
            bVarB.d("keyStrength", com.google.common.base.a.e(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f7582e;
        if (strength2 != null) {
            bVarB.d("valueStrength", com.google.common.base.a.e(strength2.toString()));
        }
        if (this.f7583f != null) {
            bVarB.j("keyEquivalence");
        }
        return bVarB.toString();
    }
}
