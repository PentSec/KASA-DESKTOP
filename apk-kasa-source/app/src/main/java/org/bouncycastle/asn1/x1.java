package org.bouncycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
abstract class x1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final InputStream f84975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84976b;

    x1(InputStream inputStream, int i11) {
        this.f84975a = inputStream;
        this.f84976b = i11;
    }

    int a() {
        return this.f84976b;
    }

    protected void b(boolean z11) {
        InputStream inputStream = this.f84975a;
        if (inputStream instanceof u1) {
            ((u1) inputStream).d(z11);
        }
    }
}
