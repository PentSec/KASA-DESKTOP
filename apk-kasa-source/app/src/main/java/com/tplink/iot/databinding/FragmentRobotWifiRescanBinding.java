package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotWifiRescanBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f34648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected f f34650f;

    protected FragmentRobotWifiRescanBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f34645a = imageView;
        this.f34646b = imageView2;
        this.f34647c = imageView3;
        this.f34648d = tPRippleBackground;
        this.f34649e = textView;
    }
}
