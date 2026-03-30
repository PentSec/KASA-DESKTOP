package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSSIDListViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2SsidListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f32282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected CameraSSIDListViewModel f32283e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32284f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f32285g;

    protected FragmentCameraV2SsidListBinding(Object obj, View view, int i11, TextView textView, LinearLayout linearLayout, RecyclerView recyclerView, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32279a = textView;
        this.f32280b = linearLayout;
        this.f32281c = recyclerView;
        this.f32282d = toolbar;
    }
}
