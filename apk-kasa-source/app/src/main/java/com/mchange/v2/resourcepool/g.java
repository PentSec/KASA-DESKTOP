package com.mchange.v2.resourcepool;

/* JADX INFO: compiled from: ResourcePoolUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i6.g f10225a = i6.d.e(g.class);

    g() {
    }

    static final ResourcePoolException a(String str, Throwable th2) {
        i6.g gVar = f10225a;
        i6.c cVar = i6.c.f77861f;
        if (gVar.f(cVar)) {
            gVar.i(cVar, "Converting throwable to ResourcePoolException...", th2);
        }
        return th2 instanceof ResourcePoolException ? (ResourcePoolException) th2 : new ResourcePoolException(str, th2);
    }

    static final ResourcePoolException b(Throwable th2) {
        return a("Ouch! " + th2.toString(), th2);
    }
}
