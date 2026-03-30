package com.tplink.hellotp.ui.tab.impl;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;

/* JADX INFO: compiled from: AnimationUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Interpolator f22922a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Interpolator f22923b = new FastOutSlowInInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Interpolator f22924c = new FastOutLinearInInterpolator();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Interpolator f22925d = new LinearOutSlowInInterpolator();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Interpolator f22926e = new DecelerateInterpolator();

    static int a(int i11, int i12, float f11) {
        return i11 + Math.round(f11 * (i12 - i11));
    }
}
