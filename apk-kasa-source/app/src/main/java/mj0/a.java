package mj0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: mj0.a$a, reason: collision with other inner class name */
    public static class C0608a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0608a f82984a = new C0608a();

        private C0608a() {
        }
    }

    public static void a(byte[] bArr, int i11, byte[] bArr2, int i12) {
        b(bArr, i11, bArr2, i12);
    }

    public static void b(byte[] bArr, int i11, byte[] bArr2, int i12) {
        int[] iArrF = b.f();
        int[] iArrF2 = b.f();
        nj0.a.v(C0608a.f82984a, bArr, i11, iArrF, iArrF2);
        b.b(iArrF2, iArrF, iArrF, iArrF2);
        b.k(iArrF2, iArrF2);
        b.l(iArrF, iArrF2, iArrF);
        b.m(iArrF);
        b.h(iArrF, bArr2, i12);
    }
}
