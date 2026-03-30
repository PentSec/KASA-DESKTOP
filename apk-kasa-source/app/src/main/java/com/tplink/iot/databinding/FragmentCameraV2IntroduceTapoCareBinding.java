package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2IntroduceTapoCareBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @Bindable
    protected CameraTapoCareIntroduceViewModel P;

    @Bindable
    protected f Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f32056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ViewPager2 f32058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PowerStripBottomDots f32061g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Button f32062i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ScrollView f32063k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Toolbar f32064o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32065p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32066q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f32067r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f32068s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f32069v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f32070w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f32071x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f32072y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f32073z;

    protected FragmentCameraV2IntroduceTapoCareBinding(Object obj, View view, int i11, TextView textView, Button button, Button button2, ViewPager2 viewPager2, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, PowerStripBottomDots powerStripBottomDots, Button button3, ScrollView scrollView, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16) {
        super(obj, view, i11);
        this.f32055a = textView;
        this.f32056b = button;
        this.f32057c = button2;
        this.f32058d = viewPager2;
        this.f32059e = cameraLoadingView;
        this.f32060f = linearLayout;
        this.f32061g = powerStripBottomDots;
        this.f32062i = button3;
        this.f32063k = scrollView;
        this.f32064o = toolbar;
        this.f32065p = textView2;
        this.f32066q = textView3;
        this.f32067r = textView4;
        this.f32068s = textView5;
        this.f32069v = textView6;
        this.f32070w = textView7;
        this.f32071x = textView8;
        this.f32072y = textView9;
        this.f32073z = textView10;
        this.A = textView11;
        this.B = textView12;
        this.H = textView13;
        this.I = textView14;
        this.L = textView15;
        this.M = textView16;
    }
}
