package t5;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001J\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007J\u0016\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007J\u0016\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u0012"}, d2 = {"Lt5/g;", "", NotificationCompat.CATEGORY_MESSAGE, "Lpf0/j;", "c", "e", "a", "", "tag", "d", "f", "b", "Ljava/lang/String;", "", "Z", "logEnable", "<init>", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f89921a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static String tag = "EasyFloat--->";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean logEnable;

    private g() {
    }

    public final void a(Object msg) {
        j.h(msg, "msg");
        b(tag, msg.toString());
    }

    public final void b(String tag2, String msg) {
        j.h(tag2, "tag");
        j.h(msg, "msg");
        if (logEnable) {
            Log.e(tag2, msg);
        }
    }

    public final void c(Object msg) {
        j.h(msg, "msg");
        d(tag, msg.toString());
    }

    public final void d(String tag2, String msg) {
        j.h(tag2, "tag");
        j.h(msg, "msg");
        if (logEnable) {
            Log.i(tag2, msg);
        }
    }

    public final void e(Object msg) {
        j.h(msg, "msg");
        f(tag, msg.toString());
    }

    public final void f(String tag2, String msg) {
        j.h(tag2, "tag");
        j.h(msg, "msg");
        if (logEnable) {
            Log.w(tag2, msg);
        }
    }
}
