package com.tplink.libtpcontrols.materialnormalcompat.edittext;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: compiled from: Density.java */
/* JADX INFO: loaded from: classes6.dex */
class a {
    public static int a(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics()));
    }
}
