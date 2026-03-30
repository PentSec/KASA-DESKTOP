package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends h implements Iterable<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<h> f8112a = new ArrayList();

    @Override // com.google.gson.h
    public boolean a() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).a();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.h
    public double b() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.gson.h
    public int c() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).c();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof e) && ((e) obj).f8112a.equals(this.f8112a));
    }

    @Override // com.google.gson.h
    public long h() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).h();
        }
        throw new IllegalStateException();
    }

    public int hashCode() {
        return this.f8112a.hashCode();
    }

    @Override // com.google.gson.h
    public Number i() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).i();
        }
        throw new IllegalStateException();
    }

    @Override // java.lang.Iterable
    public Iterator<h> iterator() {
        return this.f8112a.iterator();
    }

    @Override // com.google.gson.h
    public String j() {
        if (this.f8112a.size() == 1) {
            return this.f8112a.get(0).j();
        }
        throw new IllegalStateException();
    }

    public void o(h hVar) {
        if (hVar == null) {
            hVar = i.f8113a;
        }
        this.f8112a.add(hVar);
    }

    public void p(Number number) {
        this.f8112a.add(number == null ? i.f8113a : new l(number));
    }

    public void q(String str) {
        this.f8112a.add(str == null ? i.f8113a : new l(str));
    }

    public boolean r(h hVar) {
        return this.f8112a.contains(hVar);
    }

    public h s(int i11) {
        return this.f8112a.get(i11);
    }

    public int size() {
        return this.f8112a.size();
    }

    public h t(int i11, h hVar) {
        return this.f8112a.set(i11, hVar);
    }
}
