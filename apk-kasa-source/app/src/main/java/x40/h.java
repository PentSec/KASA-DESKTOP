package x40;

/* JADX INFO: compiled from: NetworkMediaUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class h {
    public static String a() {
        return b(t40.b.f89910a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String b(android.content.Context r4) {
        /*
            java.lang.String r0 = "other"
            if (r4 != 0) goto L5
            return r0
        L5:
            java.lang.String r1 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r1)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()
            if (r4 == 0) goto L5b
            int r1 = r4.getType()
            r2 = 1
            if (r1 != r2) goto L1d
            java.lang.String r4 = "wifi"
            goto L5d
        L1d:
            int r1 = r4.getType()
            if (r1 != 0) goto L5b
            java.lang.String r1 = r4.getSubtypeName()
            int r4 = r4.getSubtype()
            java.lang.String r2 = "4G"
            java.lang.String r3 = "3G"
            switch(r4) {
                case 1: goto L4f;
                case 2: goto L4f;
                case 3: goto L4d;
                case 4: goto L4f;
                case 5: goto L4d;
                case 6: goto L4d;
                case 7: goto L4f;
                case 8: goto L4d;
                case 9: goto L4d;
                case 10: goto L4d;
                case 11: goto L4f;
                case 12: goto L4d;
                case 13: goto L4b;
                case 14: goto L4d;
                case 15: goto L4d;
                default: goto L32;
            }
        L32:
            java.lang.String r4 = "TD-SCDMA"
            boolean r4 = r1.equalsIgnoreCase(r4)
            if (r4 != 0) goto L4d
            java.lang.String r4 = "WCDMA"
            boolean r4 = r1.equalsIgnoreCase(r4)
            if (r4 != 0) goto L4d
            java.lang.String r4 = "CDMA2000"
            boolean r4 = r1.equalsIgnoreCase(r4)
            if (r4 == 0) goto L52
            goto L4d
        L4b:
            r4 = r2
            goto L5d
        L4d:
            r4 = r3
            goto L5d
        L4f:
            java.lang.String r4 = "2G"
            goto L5d
        L52:
            java.lang.String r4 = "LTE"
            boolean r4 = r1.contains(r4)
            if (r4 == 0) goto L5b
            goto L4b
        L5b:
            java.lang.String r4 = ""
        L5d:
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto L64
            goto L65
        L64:
            r0 = r4
        L65:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x40.h.b(android.content.Context):java.lang.String");
    }
}
