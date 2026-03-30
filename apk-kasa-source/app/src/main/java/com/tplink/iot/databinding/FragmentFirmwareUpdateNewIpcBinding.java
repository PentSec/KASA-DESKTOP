package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.FirmwareUpdateViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentFirmwareUpdateNewIpcBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f32860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f32861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f32862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f32865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f32866g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f32867i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f32868k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32870p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected FirmwareUpdateViewModel f32871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32872r;

    protected FragmentFirmwareUpdateNewIpcBinding(Object obj, View view, int i11, TextView textView, TextView textView2, Button button, TextView textView3, TextView textView4, TextView textView5, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, CameraLoadingView cameraLoadingView, TextView textView6) {
        super(obj, view, i11);
        this.f32860a = textView;
        this.f32861b = textView2;
        this.f32862c = button;
        this.f32863d = textView3;
        this.f32864e = textView4;
        this.f32865f = textView5;
        this.f32866g = imageView;
        this.f32867i = imageView2;
        this.f32868k = relativeLayout;
        this.f32869o = cameraLoadingView;
        this.f32870p = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable FirmwareUpdateViewModel firmwareUpdateViewModel);
}
