package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.InputPwdViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2InputPwdBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f31995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f31996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollView f31998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f31999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32000g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32001i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32002k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32003o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32004p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected InputPwdViewModel f32005q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32006r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected f f32007s;

    protected FragmentCameraV2InputPwdBinding(Object obj, View view, int i11, Button button, CheckBox checkBox, DrawableEditText drawableEditText, LinearLayout linearLayout, ScrollView scrollView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f31994a = button;
        this.f31995b = checkBox;
        this.f31996c = drawableEditText;
        this.f31997d = linearLayout;
        this.f31998e = scrollView;
        this.f31999f = toolbar;
        this.f32000g = textView;
        this.f32001i = textView2;
        this.f32002k = textView3;
        this.f32003o = textView4;
        this.f32004p = textView5;
    }
}
