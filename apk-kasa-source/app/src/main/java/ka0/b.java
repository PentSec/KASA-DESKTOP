package ka0;

/* JADX INFO: compiled from: AckHistoryWindow.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends ma0.a<a> {
    public b(int size) {
        super(size);
    }

    public a b(long ackNumber) {
        for (T t11 : this.f82634d) {
            if (t11.a() == ackNumber) {
                return t11;
            }
        }
        return null;
    }

    public long c(long ackNumber) {
        for (T t11 : this.f82634d) {
            if (t11.a() == ackNumber) {
                return t11.c();
            }
        }
        return -1L;
    }
}
