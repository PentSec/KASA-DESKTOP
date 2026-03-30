package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomCustomViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2RoomCustomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f32214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f32215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected CameraRoomCustomViewModel f32218g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32219i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f32220k;

    protected FragmentCameraV2RoomCustomBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, Button button, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f32212a = relativeLayout;
        this.f32213b = drawableEditText;
        this.f32214c = flowTagLayout;
        this.f32215d = button;
        this.f32216e = toolbar;
        this.f32217f = textView;
    }
}
