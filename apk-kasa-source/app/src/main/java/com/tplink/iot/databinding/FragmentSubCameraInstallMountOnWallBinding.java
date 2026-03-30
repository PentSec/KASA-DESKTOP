package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraInstallMountOnWallBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f34978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected f f34981e;

    protected FragmentSubCameraInstallMountOnWallBinding(Object obj, View view, int i11, Button button, FrameLayout frameLayout, ImageView imageView, ImageView imageView2) {
        super(obj, view, i11);
        this.f34977a = button;
        this.f34978b = frameLayout;
        this.f34979c = imageView;
        this.f34980d = imageView2;
    }
}
