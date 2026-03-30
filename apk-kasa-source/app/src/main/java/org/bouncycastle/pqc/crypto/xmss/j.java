package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes8.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f85395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.bouncycastle.crypto.g f85396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f85397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f85398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f85399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f85400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f85401g;

    protected j(org.bouncycastle.crypto.g gVar) {
        if (gVar == null) {
            throw new NullPointerException("digest == null");
        }
        this.f85396b = gVar;
        int iH = w.h(gVar);
        this.f85397c = iH;
        this.f85398d = 16;
        int iCeil = (int) Math.ceil(((double) (iH * 8)) / ((double) w.n(16)));
        this.f85400f = iCeil;
        int iFloor = ((int) Math.floor(w.n((16 - 1) * iCeil) / w.n(16))) + 1;
        this.f85401g = iFloor;
        int i11 = iCeil + iFloor;
        this.f85399e = i11;
        i iVarB = i.b(gVar.b(), iH, 16, i11);
        this.f85395a = iVarB;
        if (iVarB != null) {
            return;
        }
        throw new IllegalArgumentException("cannot find OID for digest algorithm: " + gVar.b());
    }

    protected org.bouncycastle.crypto.g a() {
        return this.f85396b;
    }

    protected int b() {
        return this.f85397c;
    }

    protected int c() {
        return this.f85399e;
    }

    protected int d() {
        return this.f85398d;
    }
}
