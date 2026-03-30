package com.tplink.libbaseui.base.utils;

import f00.EventValuePair;

/* JADX INFO: compiled from: OtherFireBaseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class n {
    public static void a(boolean z11) {
        if (z11 && !w10.c.t()) {
            f00.c.i("time", "different_client_region", new EventValuePair("isDifferent", Boolean.valueOf(z11)));
            w10.c.L0();
        }
    }

    public static void b(String str) {
        f00.c.g("other", "sunrise_sunset_dialog", str, new EventValuePair[0]);
    }
}
