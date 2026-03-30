package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSetProgressCalibrationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton f27814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f27819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f27820g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27821i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27822k;

    protected ActivityKasaTrvSetProgressCalibrationBinding(Object obj, View view, int i11, TPRefreshableButton tPRefreshableButton, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, ToastTipBarView toastTipBarView, View view2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27814a = tPRefreshableButton;
        this.f27815b = imageView;
        this.f27816c = imageView2;
        this.f27817d = linearLayout;
        this.f27818e = linearLayout2;
        this.f27819f = toastTipBarView;
        this.f27820g = view2;
        this.f27821i = textViewPlus;
        this.f27822k = textViewPlus2;
    }
}
