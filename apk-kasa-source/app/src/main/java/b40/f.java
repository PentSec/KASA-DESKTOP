package b40;

/* JADX INFO: compiled from: UserEngagementTimer.java */
/* JADX INFO: loaded from: classes6.dex */
public class f extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static g40.d f1009d;

    private f(long j11, long j12) {
        super(j11, j12);
    }

    public static g40.d m() {
        if (f1009d == null) {
            synchronized (f.class) {
                if (f1009d == null) {
                    f1009d = new f(600000L, 1000L);
                }
            }
        }
        return f1009d;
    }
}
