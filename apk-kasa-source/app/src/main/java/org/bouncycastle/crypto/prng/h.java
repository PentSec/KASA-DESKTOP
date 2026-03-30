package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;
import org.bouncycastle.crypto.j;

/* JADX INFO: loaded from: classes8.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureRandom f85020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f85021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f85022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f85023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f85024e;

    private static class a implements org.bouncycastle.crypto.prng.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f85025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f85026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f85027c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85028d;

        public a(j jVar, byte[] bArr, byte[] bArr2, int i11) {
            this.f85025a = jVar;
            this.f85026b = bArr;
            this.f85027c = bArr2;
            this.f85028d = i11;
        }

        @Override // org.bouncycastle.crypto.prng.b
        public wi0.c a(d dVar) {
            return new wi0.a(this.f85025a, this.f85028d, dVar, this.f85027c, this.f85026b);
        }
    }

    private static class b implements org.bouncycastle.crypto.prng.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.bouncycastle.crypto.g f85029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f85030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final byte[] f85031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f85032d;

        public b(org.bouncycastle.crypto.g gVar, byte[] bArr, byte[] bArr2, int i11) {
            this.f85029a = gVar;
            this.f85030b = bArr;
            this.f85031c = bArr2;
            this.f85032d = i11;
        }

        @Override // org.bouncycastle.crypto.prng.b
        public wi0.c a(d dVar) {
            return new wi0.b(this.f85029a, this.f85032d, dVar, this.f85031c, this.f85030b);
        }
    }

    public h(SecureRandom secureRandom, boolean z11) {
        this.f85023d = 256;
        this.f85024e = 256;
        this.f85020a = secureRandom;
        this.f85021b = new org.bouncycastle.crypto.prng.a(secureRandom, z11);
    }

    public SP800SecureRandom a(j jVar, byte[] bArr, boolean z11) {
        return new SP800SecureRandom(this.f85020a, this.f85021b.get(this.f85024e), new a(jVar, bArr, this.f85022c, this.f85023d), z11);
    }

    public SP800SecureRandom b(org.bouncycastle.crypto.g gVar, byte[] bArr, boolean z11) {
        return new SP800SecureRandom(this.f85020a, this.f85021b.get(this.f85024e), new b(gVar, bArr, this.f85022c, this.f85023d), z11);
    }

    public h c(byte[] bArr) {
        this.f85022c = org.bouncycastle.util.a.g(bArr);
        return this;
    }

    public h(e eVar) {
        this.f85023d = 256;
        this.f85024e = 256;
        this.f85020a = null;
        this.f85021b = eVar;
    }
}
