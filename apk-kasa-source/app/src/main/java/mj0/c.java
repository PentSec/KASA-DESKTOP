package mj0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f82986a = new a();

        private a() {
        }
    }

    public static void a(byte[] bArr, int i11, byte[] bArr2, int i12) {
        b(bArr, i11, bArr2, i12);
    }

    public static void b(byte[] bArr, int i11, byte[] bArr2, int i12) {
        int[] iArrE = d.e();
        int[] iArrE2 = d.e();
        nj0.b.s(a.f82986a, bArr, i11, iArrE, iArrE2);
        d.j(iArrE, iArrE);
        d.l(iArrE, iArrE2, iArrE);
        d.r(iArrE, iArrE);
        d.m(iArrE);
        d.f(iArrE, bArr2, i12);
    }
}
