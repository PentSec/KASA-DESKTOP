package com.airbnb.lottie.model.content;

import com.airbnb.lottie.g;
import f.c;
import f.s;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class ShapeTrimPath implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f2442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.b f2443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j.b f2444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j.b f2445e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f2446f;

    public enum Type {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Type forId(int i11) {
            if (i11 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i11 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i11);
        }
    }

    public ShapeTrimPath(String str, Type type, j.b bVar, j.b bVar2, j.b bVar3, boolean z11) {
        this.f2441a = str;
        this.f2442b = type;
        this.f2443c = bVar;
        this.f2444d = bVar2;
        this.f2445e = bVar3;
        this.f2446f = z11;
    }

    @Override // k.b
    public c a(g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new s(aVar, this);
    }

    public j.b b() {
        return this.f2444d;
    }

    public String c() {
        return this.f2441a;
    }

    public j.b d() {
        return this.f2445e;
    }

    public j.b e() {
        return this.f2443c;
    }

    public Type f() {
        return this.f2442b;
    }

    public boolean g() {
        return this.f2446f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f2443c + ", end: " + this.f2444d + ", offset: " + this.f2445e + "}";
    }
}
