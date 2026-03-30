package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.g;
import com.airbnb.lottie.model.content.ShapeStroke;
import f.i;
import j.c;
import j.d;
import j.f;
import java.util.List;
import k.b;

/* JADX INFO: compiled from: GradientStroke.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GradientType f2448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f2449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f2450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f2451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f f2452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j.b f2453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ShapeStroke.LineCapType f2454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ShapeStroke.LineJoinType f2455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f2456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<j.b> f2457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private final j.b f2458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f2459m;

    public a(String str, GradientType gradientType, c cVar, d dVar, f fVar, f fVar2, j.b bVar, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f11, List<j.b> list, @Nullable j.b bVar2, boolean z11) {
        this.f2447a = str;
        this.f2448b = gradientType;
        this.f2449c = cVar;
        this.f2450d = dVar;
        this.f2451e = fVar;
        this.f2452f = fVar2;
        this.f2453g = bVar;
        this.f2454h = lineCapType;
        this.f2455i = lineJoinType;
        this.f2456j = f11;
        this.f2457k = list;
        this.f2458l = bVar2;
        this.f2459m = z11;
    }

    @Override // k.b
    public f.c a(g gVar, com.airbnb.lottie.model.layer.a aVar) {
        return new i(gVar, aVar, this);
    }

    public ShapeStroke.LineCapType b() {
        return this.f2454h;
    }

    @Nullable
    public j.b c() {
        return this.f2458l;
    }

    public f d() {
        return this.f2452f;
    }

    public c e() {
        return this.f2449c;
    }

    public GradientType f() {
        return this.f2448b;
    }

    public ShapeStroke.LineJoinType g() {
        return this.f2455i;
    }

    public List<j.b> h() {
        return this.f2457k;
    }

    public float i() {
        return this.f2456j;
    }

    public String j() {
        return this.f2447a;
    }

    public d k() {
        return this.f2450d;
    }

    public f l() {
        return this.f2451e;
    }

    public j.b m() {
        return this.f2453g;
    }

    public boolean n() {
        return this.f2459m;
    }
}
