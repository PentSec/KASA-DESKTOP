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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.ResetCameraViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2ResetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f32198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32199g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32200i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32201k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final PointTextView f32202o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final PointTextView f32203p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32204q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected ResetCameraViewModel f32205r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32206s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected f f32207v;

    protected FragmentCameraV2ResetBinding(Object obj, View view, int i11, Button button, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, PointTextView pointTextView, PointTextView pointTextView2, TextView textView5) {
        super(obj, view, i11);
        this.f32193a = button;
        this.f32194b = imageView;
        this.f32195c = linearLayout;
        this.f32196d = linearLayout2;
        this.f32197e = textView;
        this.f32198f = toolbar;
        this.f32199g = textView2;
        this.f32200i = textView3;
        this.f32201k = textView4;
        this.f32202o = pointTextView;
        this.f32203p = pointTextView2;
        this.f32204q = textView5;
    }
}
