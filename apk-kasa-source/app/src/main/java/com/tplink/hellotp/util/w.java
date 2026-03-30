package com.tplink.hellotp.util;

import android.content.Context;

/* JADX INFO: compiled from: ResourceUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {
    public static int a(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "string", context.getPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }
}
