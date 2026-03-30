package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRoomSelectViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraV2RoomSelectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f32229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f32230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected CameraRoomSelectViewModel f32231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected CameraOnBoardingViewModel f32232g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f32233i;

    protected FragmentCameraV2RoomSelectBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, Button button, Toolbar toolbar) {
        super(obj, view, i11);
        this.f32226a = relativeLayout;
        this.f32227b = recyclerView;
        this.f32228c = textView;
        this.f32229d = button;
        this.f32230e = toolbar;
    }
}
