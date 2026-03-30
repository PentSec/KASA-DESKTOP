package com.tplink.iot.Utils;

import android.text.TextUtils;

/* JADX INFO: compiled from: RegexUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class s0 {
    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$");
    }
}
