package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraWpsQuickPairGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f35134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f35135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35136g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f35137i;

    protected FragmentSubCameraWpsQuickPairGuideBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, FrameLayout frameLayout, PointTextView pointTextView, PointTextView pointTextView2) {
        super(obj, view, i11);
        this.f35130a = button;
        this.f35131b = imageView;
        this.f35132c = imageView2;
        this.f35133d = frameLayout;
        this.f35134e = pointTextView;
        this.f35135f = pointTextView2;
    }
}
