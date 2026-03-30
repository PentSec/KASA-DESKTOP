package ka0;

/* JADX INFO: compiled from: PacketPairWindow.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends ma0.a<Long> {
    public d(int size) {
        super(size);
    }

    public double b() {
        int iMin = this.f82632b ? this.f82633c : Math.min(this.f82633c, this.f82631a);
        double d11 = 0.0d;
        double dDoubleValue = 0.0d;
        for (int i11 = 0; i11 < iMin; i11++) {
            dDoubleValue += ((Long) this.f82634d.get(i11)).doubleValue();
        }
        double d12 = dDoubleValue / ((double) iMin);
        double d13 = d12 * 8.0d;
        double d14 = d12 / 8.0d;
        int i12 = 0;
        for (int i13 = 0; i13 < iMin; i13++) {
            double dDoubleValue2 = ((Long) this.f82634d.get(i13)).doubleValue();
            if (dDoubleValue2 < d13 && dDoubleValue2 > d14) {
                d11 += dDoubleValue2;
                i12++;
            }
        }
        return d11 / ((double) i12);
    }

    public long c() {
        return (long) Math.ceil(1000000.0d / b());
    }
}
