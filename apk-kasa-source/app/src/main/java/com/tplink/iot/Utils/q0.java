package com.tplink.iot.Utils;

import android.text.TextUtils;
import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: compiled from: QuickSetupNetworkUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class q0 {
    public static void a(String str, String str2, String str3) {
        boolean zEquals = TextUtils.equals(SSLClient.DOUBLE_QUOTATION + str + SSLClient.DOUBLE_QUOTATION, wc0.i.k().l());
        if (z70.b.c() && zEquals) {
            return;
        }
        wc0.i.k().d(str, str2, str3);
    }

    public static void b(String str, String str2, String str3) {
        if (z70.b.c()) {
            return;
        }
        wc0.i.k().d(str, str2, str3);
    }
}
