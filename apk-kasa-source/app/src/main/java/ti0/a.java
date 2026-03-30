package ti0;

/* JADX INFO: loaded from: classes8.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f90139a;

    @Override // ti0.b
    public void a(long j11, byte[] bArr) {
        long[] jArrH = d.h();
        if (j11 > 0) {
            long[] jArrJ = org.bouncycastle.util.a.j(this.f90139a);
            do {
                if ((1 & j11) != 0) {
                    d.f(jArrH, jArrJ);
                }
                d.i(jArrJ, jArrJ);
                j11 >>>= 1;
            } while (j11 > 0);
        }
        d.a(jArrH, bArr);
    }

    @Override // ti0.b
    public void init(byte[] bArr) {
        this.f90139a = d.c(bArr);
    }
}
