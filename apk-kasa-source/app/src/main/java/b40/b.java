package b40;

/* JADX INFO: compiled from: CommitEventsTimer.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g40.d f1005d;

    private b(long j11, long j12) {
        super(j11, j12);
    }

    public static g40.d m() {
        if (f1005d == null) {
            synchronized (b.class) {
                if (f1005d == null) {
                    f1005d = new b(3600000L, 1000L);
                }
            }
        }
        return f1005d;
    }
}
