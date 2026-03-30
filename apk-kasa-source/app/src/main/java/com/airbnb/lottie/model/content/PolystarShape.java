package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.g;
import f.c;
import f.n;
import j.m;
import k.b;

/* JADX INFO: loaded from: classes.dex */
public class PolystarShape implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Type f2420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j.b f2421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m<PointF, PointF> f2422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j.b f2423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final j.b f2424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j.b f2425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final j.b f2426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j.b f2427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f2428j;

    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i11) {
            this.value = i11;
        }

        public static Type forValue(int i11) {
            for (Type type : values()) {
                if (type.value == i11) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, j.b bVar, m<PointF, PointF> mVar, j.b bVar2, j.b bVar3, j.b bVar4, j.b bVar5, j.b bVar6, boolean z11) {
        this.f2419a = str;
        this.f2420b = type;
        this.f2421c = bVar;
        this.f2422d = mVar;
        this.f2423e = bVar2;
        this.f2424f = bVar3;
        this.f2425g = bVar4;
        this.f2426h = bVar5;
        this.f2427i = bVar6;
        this.f2428j = z11;
    }

    @Override // k.b
    public c a(g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new n(gVar, aVar, this);
    }

    public j.b b() {
        return this.f2424f;
    }

    public j.b c() {
        return this.f2426h;
    }

    public String d() {
        return this.f2419a;
    }

    public j.b e() {
        return this.f2425g;
    }

    public j.b f() {
        return this.f2427i;
    }

    public j.b g() {
        return this.f2421c;
    }

    public m<PointF, PointF> h() {
        return this.f2422d;
    }

    public j.b i() {
        return this.f2423e;
    }

    public Type j() {
        return this.f2420b;
    }

    public boolean k() {
        return this.f2428j;
    }
}
