package org.bouncycastle.crypto.prng;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SecureRandom f85010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f85011b;

    /* JADX INFO: renamed from: org.bouncycastle.crypto.prng.a$a, reason: collision with other inner class name */
    class C0657a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f85012a;

        C0657a(int i11) {
            this.f85012a = i11;
        }

        @Override // org.bouncycastle.crypto.prng.d
        public byte[] a() {
            if (!(a.this.f85010a instanceof SP800SecureRandom) && !(a.this.f85010a instanceof X931SecureRandom)) {
                return a.this.f85010a.generateSeed((this.f85012a + 7) / 8);
            }
            byte[] bArr = new byte[(this.f85012a + 7) / 8];
            a.this.f85010a.nextBytes(bArr);
            return bArr;
        }

        @Override // org.bouncycastle.crypto.prng.d
        public int b() {
            return this.f85012a;
        }
    }

    public a(SecureRandom secureRandom, boolean z11) {
        this.f85010a = secureRandom;
        this.f85011b = z11;
    }

    @Override // org.bouncycastle.crypto.prng.e
    public d get(int i11) {
        return new C0657a(i11);
    }
}
