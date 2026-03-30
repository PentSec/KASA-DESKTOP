package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f85191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f85192b;

    public u(long j11, byte[] bArr) {
        this.f85191a = j11;
        this.f85192b = bArr;
    }

    public static u a(InputStream inputStream) throws IOException {
        return new u(i1.g0(inputStream), i1.Y(inputStream));
    }
}
