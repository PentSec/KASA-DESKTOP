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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraCompleteViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2CompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f31914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f31915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f31916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f31918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f31919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31920g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraCompleteViewModel f31921i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f31922k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected f f31923o;

    protected FragmentCameraV2CompleteBinding(Object obj, View view, int i11, Button button, TextView textView, ImageView imageView, LinearLayout linearLayout, Toolbar toolbar, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f31914a = button;
        this.f31915b = textView;
        this.f31916c = imageView;
        this.f31917d = linearLayout;
        this.f31918e = toolbar;
        this.f31919f = textView2;
        this.f31920g = textView3;
    }
}
