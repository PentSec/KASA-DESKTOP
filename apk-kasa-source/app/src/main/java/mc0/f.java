package mc0;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TSDataOutput.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f82761a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.libtpmux.tsmux.e f82762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f82763c;

    public f() {
        com.tplink.libtpmux.tsmux.e eVar = new com.tplink.libtpmux.tsmux.e();
        this.f82762b = eVar;
        eVar.p(true);
    }

    private int c() {
        return d(8000, 16);
    }

    private int d(int sampleRate, int bit) {
        return (sampleRate * (bit / 8)) / 1000;
    }

    public void a() {
        this.f82762b.n();
    }

    @Nullable
    public byte[] b(byte[] data) {
        byte[] bArrK;
        if (data == null || data.length == 0 || (bArrK = this.f82762b.k(data, data.length, (this.f82763c * 90000) / 1000000)) == null || bArrK.length == 0) {
            return null;
        }
        this.f82763c += ((long) (data.length / c())) * 1000;
        return bArrK;
    }
}
