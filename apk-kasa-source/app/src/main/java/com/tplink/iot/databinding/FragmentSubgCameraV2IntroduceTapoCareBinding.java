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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgCameraV2IntroduceTapoCareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f35378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f35379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f35380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final Toolbar f35383g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35384i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f35385k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraTapoCareIntroduceViewModel f35386o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f35387p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f35388q;

    protected FragmentSubgCameraV2IntroduceTapoCareBinding(Object obj, View view, int i11, Button button, TextView textView, TextView textView2, TextView textView3, ImageView imageView, LinearLayout linearLayout, Toolbar toolbar, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f35377a = button;
        this.f35378b = textView;
        this.f35379c = textView2;
        this.f35380d = textView3;
        this.f35381e = imageView;
        this.f35382f = linearLayout;
        this.f35383g = toolbar;
        this.f35384i = textView4;
        this.f35385k = textView5;
    }
}
