package i40;

/* JADX INFO: compiled from: MemoryUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f77807a = false;

    public static boolean a() {
        if (!f77807a) {
            return true;
        }
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long j11 = runtime.totalMemory();
        runtime.freeMemory();
        return ((double) (((float) j11) / ((float) jMaxMemory))) < 0.8d;
    }
}
