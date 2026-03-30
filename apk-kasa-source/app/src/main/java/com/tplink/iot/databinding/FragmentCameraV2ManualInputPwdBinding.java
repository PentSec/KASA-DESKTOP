package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2ManualInputPwdBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32119g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32120i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32121k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraManualInputPwdViewModel f32122o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f32124q;

    protected FragmentCameraV2ManualInputPwdBinding(Object obj, View view, int i11, Button button, DrawableEditText drawableEditText, DrawableEditText drawableEditText2, RelativeLayout relativeLayout, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f32113a = button;
        this.f32114b = drawableEditText;
        this.f32115c = drawableEditText2;
        this.f32116d = relativeLayout;
        this.f32117e = toolbar;
        this.f32118f = textView;
        this.f32119g = textView2;
        this.f32120i = textView3;
        this.f32121k = textView4;
    }
}
