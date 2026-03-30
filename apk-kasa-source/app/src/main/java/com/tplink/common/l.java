package com.tplink.common;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: compiled from: UIHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {
    public static void a(Context context, int i11) {
        if (context == null) {
            return;
        }
        Toast.makeText(context, i11, 0).show();
    }

    public static void b(Context context, String str) {
        if (context == null) {
            return;
        }
        Toast.makeText(context, str, 1).show();
    }
}
