package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f85033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short f85034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f85035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f85036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f85037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f85038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f85039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f85040h;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f85041a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private short f85042b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f85043c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private h f85044d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f85045e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f85046f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f85047g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f85048h = false;

        private void j(boolean z11, String str) {
            if (z11) {
                return;
            }
            throw new IllegalStateException("Required session parameter '" + str + "' not configured");
        }

        public a0 a() {
            j(this.f85041a >= 0, "cipherSuite");
            j(this.f85042b >= 0, "compressionAlgorithm");
            j(this.f85043c != null, "masterSecret");
            return new a0(this.f85041a, this.f85042b, this.f85043c, this.f85044d, this.f85045e, this.f85046f, this.f85047g, this.f85048h);
        }

        public b b(int i11) {
            this.f85041a = i11;
            return this;
        }

        public b c(short s11) {
            this.f85042b = s11;
            return this;
        }

        public b d(boolean z11) {
            this.f85048h = z11;
            return this;
        }

        public b e(byte[] bArr) {
            this.f85043c = bArr;
            return this;
        }

        public b f(byte[] bArr) {
            this.f85045e = bArr;
            return this;
        }

        public b g(h hVar) {
            this.f85044d = hVar;
            return this;
        }

        public b h(byte[] bArr) {
            this.f85046f = bArr;
            return this;
        }

        public b i(Hashtable hashtable) throws IOException {
            if (hashtable == null) {
                this.f85047g = null;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                d1.V(byteArrayOutputStream, hashtable);
                this.f85047g = byteArrayOutputStream.toByteArray();
            }
            return this;
        }
    }

    private a0(int i11, short s11, byte[] bArr, h hVar, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z11) {
        this.f85037e = null;
        this.f85038f = null;
        this.f85033a = i11;
        this.f85034b = s11;
        this.f85035c = org.bouncycastle.util.a.g(bArr);
        this.f85036d = hVar;
        this.f85037e = org.bouncycastle.util.a.g(bArr2);
        this.f85038f = org.bouncycastle.util.a.g(bArr3);
        this.f85039g = bArr4;
        this.f85040h = z11;
    }

    public void a() {
        byte[] bArr = this.f85035c;
        if (bArr != null) {
            org.bouncycastle.util.a.u(bArr, (byte) 0);
        }
    }

    public a0 b() {
        return new a0(this.f85033a, this.f85034b, this.f85035c, this.f85036d, this.f85037e, this.f85038f, this.f85039g, this.f85040h);
    }

    public int c() {
        return this.f85033a;
    }

    public short d() {
        return this.f85034b;
    }

    public byte[] e() {
        return this.f85035c;
    }

    public boolean f() {
        return this.f85040h;
    }

    public Hashtable g() throws IOException {
        if (this.f85039g == null) {
            return null;
        }
        return d1.M(new ByteArrayInputStream(this.f85039g));
    }
}
