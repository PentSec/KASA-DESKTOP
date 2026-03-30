package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;

/* JADX INFO: compiled from: ImageTransitionUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class k {
    public static void a(Context context, View view, int i11, int i12, int i13) {
        if (context == null || view == null) {
            return;
        }
        try {
            TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{context.getResources().getDrawable(i11), context.getResources().getDrawable(i12)});
            view.setBackground(transitionDrawable);
            transitionDrawable.startTransition(i13);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
