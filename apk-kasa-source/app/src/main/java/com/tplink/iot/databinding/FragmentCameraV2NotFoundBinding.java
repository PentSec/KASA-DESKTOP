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
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2NotFoundBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f32151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f32152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f32155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32156g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32157i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f32158k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View f32159o;

    protected FragmentCameraV2NotFoundBinding(Object obj, View view, int i11, Button button, View view2, View view3, ImageView imageView, LinearLayout linearLayout, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f32150a = button;
        this.f32151b = view2;
        this.f32152c = view3;
        this.f32153d = imageView;
        this.f32154e = linearLayout;
        this.f32155f = toolbar;
        this.f32156g = textView;
    }
}
