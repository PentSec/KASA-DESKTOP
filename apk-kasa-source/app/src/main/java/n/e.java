package n;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements com.airbnb.lottie.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f83030a = new HashSet();

    @Override // com.airbnb.lottie.j
    public void a(String str) {
        b(str, null);
    }

    @Override // com.airbnb.lottie.j
    public void b(String str, Throwable th2) {
        Set<String> set = f83030a;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th2);
        set.add(str);
    }

    public void c(String str, Throwable th2) {
        if (com.airbnb.lottie.d.f2275a) {
            Log.d("LOTTIE", str, th2);
        }
    }

    @Override // com.airbnb.lottie.j
    public void debug(String str) {
        c(str, null);
    }

    @Override // com.airbnb.lottie.j
    public void error(String str, Throwable th2) {
        if (com.airbnb.lottie.d.f2275a) {
            Log.d("LOTTIE", str, th2);
        }
    }
}
