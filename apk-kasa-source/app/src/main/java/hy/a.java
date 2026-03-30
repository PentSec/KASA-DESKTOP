package hy;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* JADX INFO: compiled from: GoogleSuitCheckUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r6) {
        /*
            java.lang.String r0 = "GoogleSuitCheck"
            java.lang.String r1 = "com.android.vending"
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            r2 = 0
            r3 = 1
            android.content.pm.PackageInfo r4 = r6.getPackageInfo(r1, r3)     // Catch: java.lang.Exception -> L5a
            if (r4 == 0) goto L45
            android.content.pm.ApplicationInfo r4 = r4.applicationInfo     // Catch: java.lang.Exception -> L5a
            if (r4 == 0) goto L45
            java.lang.CharSequence r4 = r4.loadLabel(r6)     // Catch: java.lang.Exception -> L5a
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L5a
            if (r4 == 0) goto L25
            java.lang.String r5 = "Market"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Exception -> L5a
            if (r4 != 0) goto L25
            goto L26
        L25:
            r3 = r2
        L26:
            if (r3 == 0) goto L44
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Exception -> L42
            java.lang.String r5 = "android.intent.action.VIEW"
            r4.<init>(r5)     // Catch: java.lang.Exception -> L42
            java.lang.String r5 = "https://play.google.com/store/apps/details?id=com.tplink.iot"
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L42
            r4.setData(r5)     // Catch: java.lang.Exception -> L42
            r4.setPackage(r1)     // Catch: java.lang.Exception -> L42
            android.content.ComponentName r6 = r4.resolveActivity(r6)     // Catch: java.lang.Exception -> L42
            if (r6 != 0) goto L44
            goto L45
        L42:
            r2 = r3
            goto L5a
        L44:
            r2 = r3
        L45:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5a
            r6.<init>()     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = "googlePlay is installed="
            r6.append(r1)     // Catch: java.lang.Exception -> L5a
            r6.append(r2)     // Catch: java.lang.Exception -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Exception -> L5a
            qb0.a.d(r0, r6)     // Catch: java.lang.Exception -> L5a
            goto L5f
        L5a:
            java.lang.String r6 = "not install googlePlay"
            qb0.a.d(r0, r6)
        L5f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: hy.a.a(android.content.Context):boolean");
    }

    public static boolean b(Context context) {
        if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context) == 0) {
            qb0.a.d("GoogleSuitCheck", "google service ok");
            return true;
        }
        qb0.a.d("GoogleSuitCheck", "google service error");
        return false;
    }
}
