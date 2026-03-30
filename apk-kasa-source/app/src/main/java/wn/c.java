package wn;

/* JADX INFO: compiled from: SingleSelector.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends a {
    @Override // wn.a
    public void i(int i11, long j11, boolean z11) {
        if (z11) {
            for (Integer num : d()) {
                if (num.intValue() != i11) {
                    super.i(num.intValue(), 0L, false);
                }
            }
        }
        super.i(i11, j11, z11);
    }
}
