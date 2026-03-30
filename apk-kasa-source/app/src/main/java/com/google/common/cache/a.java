package com.google.common.cache;

import androidx.core.location.LocationRequestCompat;

/* JADX INFO: compiled from: AbstractCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f7284a = LongAddables.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f7285b = LongAddables.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f7286c = LongAddables.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f7287d = LongAddables.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f7288e = LongAddables.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j f7289f = LongAddables.a();

    private static long b(long value) {
        return value >= 0 ? value : LocationRequestCompat.PASSIVE_INTERVAL;
    }

    public void a(b other) {
        e eVarD = other.d();
        this.f7284a.add(eVarD.b());
        this.f7285b.add(eVarD.e());
        this.f7286c.add(eVarD.d());
        this.f7287d.add(eVarD.c());
        this.f7288e.add(eVarD.f());
        this.f7289f.add(eVarD.a());
    }

    @Override // com.google.common.cache.b
    public e d() {
        return new e(b(this.f7284a.sum()), b(this.f7285b.sum()), b(this.f7286c.sum()), b(this.f7287d.sum()), b(this.f7288e.sum()), b(this.f7289f.sum()));
    }

    @Override // com.google.common.cache.b
    public void e(int count) {
        this.f7284a.add(count);
    }

    @Override // com.google.common.cache.b
    public void f() {
        this.f7289f.increment();
    }

    @Override // com.google.common.cache.b
    public void g(long loadTime) {
        this.f7286c.increment();
        this.f7288e.add(loadTime);
    }

    @Override // com.google.common.cache.b
    public void h(int count) {
        this.f7285b.add(count);
    }

    @Override // com.google.common.cache.b
    public void i(long loadTime) {
        this.f7287d.increment();
        this.f7288e.add(loadTime);
    }
}
