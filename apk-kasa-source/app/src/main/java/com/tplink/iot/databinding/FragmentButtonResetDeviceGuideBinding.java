package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentButtonResetDeviceGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f31541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f31543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f31546f;

    protected FragmentButtonResetDeviceGuideBinding(Object obj, View view, int i11, View view2, ImageView imageView, PAGView pAGView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f31541a = view2;
        this.f31542b = imageView;
        this.f31543c = pAGView;
        this.f31544d = textView;
        this.f31545e = textView2;
        this.f31546f = textView3;
    }
}
