package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.PairingFailedViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2PairingFailedBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PointTextView f32169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final PointTextView f32170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final PointTextView f32171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f32172g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32173i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected PairingFailedViewModel f32174k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32175o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32176p;

    protected FragmentCameraV2PairingFailedBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f32166a = button;
        this.f32167b = imageView;
        this.f32168c = linearLayout;
        this.f32169d = pointTextView;
        this.f32170e = pointTextView2;
        this.f32171f = pointTextView3;
        this.f32172g = toolbar;
        this.f32173i = textView;
    }
}
