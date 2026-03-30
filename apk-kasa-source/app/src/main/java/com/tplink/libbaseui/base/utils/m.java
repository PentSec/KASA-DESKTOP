package com.tplink.libbaseui.base.utils;

import androidx.annotation.DrawableRes;

/* JADX INFO: compiled from: NextEventBaseUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class m {
    @DrawableRes
    public static int a(int i11) {
        return i11 != 1 ? i11 != 2 ? rz.h.ic_away_small_gray : rz.h.ic_timer_small_gray : rz.h.ic_schedule_small_gray;
    }

    public static boolean b(int i11) {
        return i11 >= 1 && i11 <= 3;
    }
}
