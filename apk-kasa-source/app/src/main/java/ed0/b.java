package ed0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import j80.h;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: WidgetCommonUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f75141a = "WidgetCommonUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<BaseALIoTDevice> f75142b = new c();

    public static final Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static List<BaseALIoTDevice> b() {
        return h.a();
    }

    public static int c(int i11) {
        return z70.b.d() ? i11 | 67108864 : i11;
    }

    public static int d(int i11) {
        return z70.b.d() ? i11 | 33554432 : i11;
    }

    public static void e(Context context, String str) {
        w00.a.c(context, str);
    }

    public static void f(Context context) {
        w00.a.h(context);
    }

    public static void g(Context context) {
        w00.a.j(context);
    }

    public static boolean h(String str) {
        List<BaseALIoTDevice> listB = b();
        qb0.a.d(f75141a, "devices size=" + listB.size());
        for (int i11 = 0; i11 < listB.size(); i11++) {
            if (str.equals(listB.get(i11).getDeviceIdMD5())) {
                qb0.a.d(f75141a, "deviceIdMD5==" + str);
                return true;
            }
        }
        return false;
    }

    public static boolean i() {
        return h.a() != null && h.a().size() == 0;
    }

    public static boolean j(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isAvailable();
    }

    public static void k(List<BaseALIoTDevice> list) {
        Collections.sort(list, f75142b);
    }
}
