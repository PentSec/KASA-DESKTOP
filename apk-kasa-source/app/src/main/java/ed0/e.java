package ed0;

import android.content.Context;
import android.text.TextUtils;
import com.tplink.hellotp.appwidget.camera.CameraWidgetData;

/* JADX INFO: compiled from: WidgetPersistenceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b8.b f75143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c8.c f75144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a8.b f75145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static d8.b f75146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e8.b f75147e;

    private static void a(Context context) {
        if (f75145c == null) {
            f75145c = new a8.b(new a8.a(context));
        }
    }

    private static void b(Context context) {
        if (f75147e == null) {
            f75147e = new e8.b(new e8.a(context));
        }
    }

    private static void c(Context context) {
        if (f75143a == null) {
            f75143a = new b8.b(new b8.a(context));
        }
    }

    private static void d(Context context) {
        if (f75144b == null) {
            f75144b = new c8.c(new c8.b(context));
        }
    }

    private static void e(Context context) {
        if (f75146d == null) {
            f75146d = new d8.b(new d8.a(context));
        }
    }

    public static void f(Context context, int i11) {
        a(context);
        f75145c.d(i11);
    }

    public static void g(Context context, int i11) {
        b(context);
        f75147e.d(i11);
    }

    public static void h(Context context, int i11) {
        c(context);
        f75143a.d(i11);
    }

    public static void i(Context context, int i11) {
        d(context);
        f75144b.d(i11);
    }

    public static void j(Context context, int i11) {
        e(context);
        f75146d.d(i11);
    }

    public static String k(Context context, int i11) {
        a(context);
        CameraWidgetData cameraWidgetDataG = f75145c.g(i11);
        String deviceId = cameraWidgetDataG != null ? cameraWidgetDataG.getDeviceId() : null;
        if (TextUtils.isEmpty(deviceId)) {
            return null;
        }
        return deviceId;
    }

    public static String l(Context context, int i11) {
        b(context);
        String strB = f75147e.b(i11);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB;
    }

    public static String m(Context context, int i11) {
        c(context);
        String strB = f75143a.b(i11);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB;
    }

    public static String n(Context context, int i11) {
        d(context);
        String strB = f75144b.b(i11);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB;
    }

    public static String o(Context context, int i11) {
        e(context);
        Long lG = f75146d.g(i11);
        if (lG == null) {
            return null;
        }
        j(context, i11);
        return lG.toString();
    }

    public static void p(Context context, int i11, String str) {
        a(context);
        f75145c.f(i11, new CameraWidgetData(i11, str));
    }

    public static void q(Context context, int i11, String str) {
        b(context);
        f75147e.f(i11, str);
    }

    public static void r(Context context, int i11, String str) {
        c(context);
        f75143a.f(i11, str);
    }

    public static void s(Context context, int i11, String str) {
        d(context);
        f75144b.f(i11, str);
    }
}
