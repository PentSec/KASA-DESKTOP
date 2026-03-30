package ma0;

import androidx.work.WorkRequest;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes6.dex */
public class j {
    public static long a() {
        return System.nanoTime() / 1000;
    }

    public static final long b() {
        return WorkRequest.MIN_BACKOFF_MILLIS;
    }

    public static double c() {
        return 10000.0d;
    }
}
