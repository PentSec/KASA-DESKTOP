package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetRemoveScaleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPCircleProgressBar f30347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f30348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30353g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30354i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f30355k;

    protected ActivityTrvSetRemoveScaleBinding(Object obj, View view, int i11, TPCircleProgressBar tPCircleProgressBar, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30347a = tPCircleProgressBar;
        this.f30348b = view2;
        this.f30349c = linearLayout;
        this.f30350d = linearLayout2;
        this.f30351e = relativeLayout;
        this.f30352f = tPSwitchCompat;
        this.f30353g = textView;
        this.f30354i = textView2;
        this.f30355k = textView3;
    }
}
