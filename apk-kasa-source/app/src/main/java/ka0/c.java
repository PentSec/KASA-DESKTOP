package ka0;

/* JADX INFO: compiled from: PacketHistoryWindow.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends ma0.a<Long> {
    public c(int size) {
        super(size);
    }

    public long b() {
        if (!this.f82632b) {
            return 0L;
        }
        int i11 = this.f82633c - 1;
        long[] jArr = new long[i11];
        int i12 = this.f82631a - 1;
        if (i12 < 0) {
            i12 = i11;
        }
        int i13 = 0;
        double d11 = 0.0d;
        do {
            long jLongValue = ((Long) this.f82634d.get(i12)).longValue();
            i12--;
            if (i12 < 0) {
                i12 = i11;
            }
            long jLongValue2 = jLongValue - ((Long) this.f82634d.get(i12)).longValue();
            jArr[i13] = jLongValue2;
            d11 += jLongValue2;
            i13++;
        } while (i13 < i11);
        double d12 = d11 / ((double) i11);
        int i14 = 0;
        double d13 = 0.0d;
        for (int i15 = 0; i15 < i11; i15++) {
            double d14 = jArr[i15];
            if (d14 > d12 / 8.0d && d14 < 8.0d * d12) {
                d13 += d14;
                i14++;
            }
        }
        return (long) Math.ceil(i14 > 8 ? (((double) i14) * 1000000.0d) / d13 : 0.0d);
    }
}
