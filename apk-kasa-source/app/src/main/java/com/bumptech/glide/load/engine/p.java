package com.bumptech.glide.load.engine;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Jobs.java */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<y.b, j<?>> f2937a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<y.b, j<?>> f2938b = new HashMap();

    p() {
    }

    private Map<y.b, j<?>> b(boolean z11) {
        return z11 ? this.f2938b : this.f2937a;
    }

    j<?> a(y.b bVar, boolean z11) {
        return b(z11).get(bVar);
    }

    void c(y.b bVar, j<?> jVar) {
        b(jVar.p()).put(bVar, jVar);
    }

    void d(y.b bVar, j<?> jVar) {
        Map<y.b, j<?>> mapB = b(jVar.p());
        if (jVar.equals(mapB.get(bVar))) {
            mapB.remove(bVar);
        }
    }
}
