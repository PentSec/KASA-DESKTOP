package z70;

import android.content.Context;
import android.location.LocationManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplinkra.iot.authentication.AuthenticationConstants;

/* JADX INFO: compiled from: SystemTools.java */
/* JADX INFO: loaded from: classes6.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f93679a;

    public static int a(Context context, float f11) {
        return (int) ((f11 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(android.content.Context r3) {
        /*
            java.lang.String r0 = "connectivity"
            java.lang.Object r3 = r3.getSystemService(r0)
            android.net.ConnectivityManager r3 = (android.net.ConnectivityManager) r3
            android.net.NetworkInfo r3 = r3.getActiveNetworkInfo()
            if (r3 == 0) goto L56
            int r0 = r3.getType()
            r1 = 1
            if (r0 != r1) goto L18
            java.lang.String r3 = "wifi"
            goto L58
        L18:
            int r0 = r3.getType()
            if (r0 != 0) goto L56
            java.lang.String r0 = r3.getSubtypeName()
            int r3 = r3.getSubtype()
            java.lang.String r1 = "4G"
            java.lang.String r2 = "3G"
            switch(r3) {
                case 1: goto L4a;
                case 2: goto L4a;
                case 3: goto L48;
                case 4: goto L4a;
                case 5: goto L48;
                case 6: goto L48;
                case 7: goto L4a;
                case 8: goto L48;
                case 9: goto L48;
                case 10: goto L48;
                case 11: goto L4a;
                case 12: goto L48;
                case 13: goto L46;
                case 14: goto L48;
                case 15: goto L48;
                default: goto L2d;
            }
        L2d:
            java.lang.String r3 = "TD-SCDMA"
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 != 0) goto L48
            java.lang.String r3 = "WCDMA"
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 != 0) goto L48
            java.lang.String r3 = "CDMA2000"
            boolean r3 = r0.equalsIgnoreCase(r3)
            if (r3 == 0) goto L4d
            goto L48
        L46:
            r3 = r1
            goto L58
        L48:
            r3 = r2
            goto L58
        L4a:
            java.lang.String r3 = "2G"
            goto L58
        L4d:
            java.lang.String r3 = "LTE"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L56
            goto L46
        L56:
            java.lang.String r3 = ""
        L58:
            boolean r0 = org.apache.commons.lang.e.d(r3)
            if (r0 == 0) goto L60
            java.lang.String r3 = "other"
        L60:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: z70.t.b(android.content.Context):java.lang.String");
    }

    public static int c(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class).invoke(defaultDisplay, displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public static int d(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getWidth();
    }

    public static boolean e(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled(AuthenticationConstants.FACET_NETWORK);
    }

    public static void f(String str) {
        f93679a = str;
    }
}
