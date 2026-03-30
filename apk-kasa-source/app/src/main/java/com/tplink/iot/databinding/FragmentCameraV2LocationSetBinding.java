package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraLocationSetViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2LocationSetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f32096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Button f32102g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final Toolbar f32103i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CameraLocationSetViewModel f32104k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32105o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32106p;

    protected FragmentCameraV2LocationSetBinding(Object obj, View view, int i11, ImageView imageView, RelativeLayout relativeLayout, TextView textView, RecyclerView recyclerView, TextView textView2, TextView textView3, Button button, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32096a = imageView;
        this.f32097b = relativeLayout;
        this.f32098c = textView;
        this.f32099d = recyclerView;
        this.f32100e = textView2;
        this.f32101f = textView3;
        this.f32102g = button;
        this.f32103i = toolbar;
    }
}
