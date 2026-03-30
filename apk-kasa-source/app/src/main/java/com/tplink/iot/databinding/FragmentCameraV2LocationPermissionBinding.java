package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2LocationPermissionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected f f32091d;

    protected FragmentCameraV2LocationPermissionBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f32088a = button;
        this.f32089b = imageView;
        this.f32090c = linearLayout;
    }
}
