package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTroubleShootingViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2TroubleShootingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f32316g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f32317i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final Toolbar f32318k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected CameraTroubleShootingViewModel f32319o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f32320p;

    protected FragmentCameraV2TroubleShootingBinding(Object obj, View view, int i11, Button button, FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32310a = button;
        this.f32311b = frameLayout;
        this.f32312c = frameLayout2;
        this.f32313d = relativeLayout;
        this.f32314e = linearLayout;
        this.f32315f = linearLayout2;
        this.f32316g = textView;
        this.f32317i = textView2;
        this.f32318k = toolbar;
    }
}
