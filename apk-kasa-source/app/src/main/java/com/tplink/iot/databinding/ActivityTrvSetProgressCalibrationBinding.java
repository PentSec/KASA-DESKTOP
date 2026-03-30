package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetProgressCalibrationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f30338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f30339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f30340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f30341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f30342e;

    protected ActivityTrvSetProgressCalibrationBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, ToastTipBarView toastTipBarView, View view2, PointTextView pointTextView, PointTextView pointTextView2) {
        super(obj, view, i11);
        this.f30338a = tPRefreshableButton2;
        this.f30339b = toastTipBarView;
        this.f30340c = view2;
        this.f30341d = pointTextView;
        this.f30342e = pointTextView2;
    }
}
