package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWifiListViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2WifiListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f32330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32335g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32336i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f32337k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f32338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected CameraWifiListViewModel f32339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32340q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected f f32341r;

    protected FragmentCameraV2WifiListBinding(Object obj, View view, int i11, Button button, Button button2, LinearLayout linearLayout, RecyclerView recyclerView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f32329a = button;
        this.f32330b = button2;
        this.f32331c = linearLayout;
        this.f32332d = recyclerView;
        this.f32333e = toolbar;
        this.f32334f = textView;
        this.f32335g = textView2;
        this.f32336i = textView3;
        this.f32337k = textView4;
        this.f32338o = textView5;
    }
}
