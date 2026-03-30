package rb0;

/* JADX INFO: compiled from: LoggerFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static r f87912a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f87913b = false;

    public static r a() {
        if (f87912a == null) {
            f87912a = b(f87913b);
        }
        return f87912a;
    }

    public static r b(boolean z11) {
        f87913b = z11;
        if (z11) {
            f87912a = com.tplink.libtputility.log.logger.a.G();
        } else {
            f87912a = q.q();
        }
        return f87912a;
    }
}
