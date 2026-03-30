package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGMoreHelpBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f35201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f35203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f35206f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35207g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35208i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35209k;

    protected FragmentSubGMoreHelpBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, VariousImageViewLayout variousImageViewLayout, RelativeLayout relativeLayout, LinearLayout linearLayout, PointTextView pointTextView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f35201a = textView;
        this.f35202b = imageView;
        this.f35203c = variousImageViewLayout;
        this.f35204d = relativeLayout;
        this.f35205e = linearLayout;
        this.f35206f = pointTextView;
        this.f35207g = textView2;
        this.f35208i = textView3;
    }
}
