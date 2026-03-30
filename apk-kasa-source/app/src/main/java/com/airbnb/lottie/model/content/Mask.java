package com.airbnb.lottie.model.content;

import j.d;
import j.h;

/* JADX INFO: loaded from: classes.dex */
public class Mask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaskMode f2412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f2413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f2414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2415d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, h hVar, d dVar, boolean z11) {
        this.f2412a = maskMode;
        this.f2413b = hVar;
        this.f2414c = dVar;
        this.f2415d = z11;
    }

    public MaskMode a() {
        return this.f2412a;
    }

    public h b() {
        return this.f2413b;
    }

    public d c() {
        return this.f2414c;
    }

    public boolean d() {
        return this.f2415d;
    }
}
