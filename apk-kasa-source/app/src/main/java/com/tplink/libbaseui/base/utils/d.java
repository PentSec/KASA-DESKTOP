package com.tplink.libbaseui.base.utils;

import android.view.View;

/* JADX INFO: compiled from: ConnerItemBackgroundUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {
    private static boolean a() {
        return com.tplink.libbaseui.base.core.m.i();
    }

    public static void b(View view) {
        if (view == null || !a()) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_bottom_conner);
    }

    public static void c(View view) {
        if (view == null) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_bottom_conner_ripple);
    }

    public static void d(View view, boolean z11, boolean z12) {
        if (z11 && z12) {
            h(view);
            return;
        }
        if (z11) {
            j(view);
        } else if (z12) {
            c(view);
        } else {
            f(view);
        }
    }

    public static void e(View view) {
        if (view == null || !a()) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_no_selection_bgd);
    }

    public static void f(View view) {
        if (view == null) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_no_selection_bgd_ripple);
    }

    public static void g(View view) {
        if (view == null || !a()) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_top_bottom_conner);
    }

    public static void h(View view) {
        if (view == null) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_top_bottom_conner_ripple);
    }

    public static void i(View view) {
        if (view == null || !a()) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_top_conner);
    }

    public static void j(View view) {
        if (view == null) {
            return;
        }
        view.setBackgroundResource(rz.e.button_white_selection_bg_top_conner_ripple);
    }
}
