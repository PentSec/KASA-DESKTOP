package va0;

import androidx.core.app.NotificationCompat;
import com.tplink.libtpmediastatistics.SSLClient;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: LogUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002J \u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\fJ\"\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fR\u0016\u0010\u0013\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0018\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0016\u0010\u0019\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012¨\u0006\u001e"}, d2 = {"Lva0/b;", "", "", "tag", "output", "Lpf0/j;", "g", "b", "className", "a", NotificationCompat.CATEGORY_MESSAGE, "c", "", "forceLog", "d", "", "error", "e", "Z", "mLoggerOn", "mCommonMethodLoggerOn", "mMapRenderLoggerOn", "mMapStoreLoggerOn", "f", "mMapParseLoggerOn", "mMapViewLoggerOn", "h", "mTestLoggerOn", "<init>", "()V", "libtprobotmapcommon_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean mCommonMethodLoggerOn;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static boolean mMapViewLoggerOn;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static boolean mTestLoggerOn;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f91293a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static boolean mLoggerOn = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static boolean mMapRenderLoggerOn = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static boolean mMapStoreLoggerOn = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static boolean mMapParseLoggerOn = true;

    private b() {
    }

    private final String a(String className) {
        String strSubstring = className.substring(StringsKt__StringsKt.V(className, ".", 0, false, 6, null) + 1);
        j.g(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    private final String b() {
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int length = stackTrace.length;
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            if (i11 >= length) {
                break;
            }
            String methodName = stackTrace[i11].getMethodName();
            if (z11 && !j.c(methodName, "logDebugMsg")) {
                b bVar = f91293a;
                String className = stackTrace[i11].getClassName();
                j.g(className, "get(i).className");
                sb2.append(bVar.a(className) + '.' + methodName);
                sb2.append(SSLClient.WHITE_SPACE);
                sb2.append('(' + stackTrace[i11].getFileName() + ':' + stackTrace[i11].getLineNumber() + ')');
                sb2.append("\n");
                sb2.append("┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb2.append("\n");
                break;
            }
            if (j.c(methodName, "logDebugMsg")) {
                z11 = true;
            } else if (i11 > 5) {
                break;
            }
            i11++;
        }
        String string = sb2.toString();
        j.g(string, "StringBuilder().apply {\n…   }\n        }.toString()");
        return string;
    }

    public static /* synthetic */ void f(b bVar, String str, String str2, Throwable th2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            th2 = null;
        }
        bVar.e(str, str2, th2);
    }

    private final void g(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b());
        if (str2 == null) {
            str2 = "";
        }
        sb2.append(str2);
        qb0.a.q(str, sb2.toString());
    }

    public final void c(String tag, String str) {
        j.h(tag, "tag");
        d(tag, str, false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void d(String tag, String str, boolean z11) {
        j.h(tag, "tag");
        if (mLoggerOn || z11) {
            switch (tag.hashCode()) {
                case -1084213146:
                    if (tag.equals("TPRobotMapRenderExample")) {
                        if (mMapRenderLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
                case -1082100780:
                    if (tag.equals("TestUtil")) {
                        if (mTestLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
                case -178367963:
                    if (tag.equals("TPRobotMapParse")) {
                        if (mMapParseLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
                case -175034285:
                    if (tag.equals("TPRobotMapStore")) {
                        if (mMapStoreLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
                case 97181388:
                    if (tag.equals("CommonMethod")) {
                        if (mCommonMethodLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
                case 548621555:
                    if (tag.equals("TPRobotMapView")) {
                        if (mMapViewLoggerOn) {
                            g(tag, str);
                            return;
                        }
                        return;
                    }
                    break;
            }
            g(tag, str);
        }
    }

    public final void e(String tag, String msg, Throwable th2) {
        j.h(tag, "tag");
        j.h(msg, "msg");
        qb0.a.g(tag, th2, msg, new Object[0]);
    }
}
