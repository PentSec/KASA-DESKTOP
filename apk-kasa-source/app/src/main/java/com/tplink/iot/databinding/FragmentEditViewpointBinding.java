package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.setting.WheelPicker;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.ViewPointSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEditViewpointBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f32731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f32732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f32733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f32734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32736f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32737g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f32738i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f32739k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final WheelPicker f32740o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f32741p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f32742q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32743r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32744s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f32745v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f32746w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32747x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected ViewPointSettingViewModel f32748y;

    protected FragmentEditViewpointBinding(Object obj, View view, int i11, View view2, View view3, CameraLoadingView cameraLoadingView, Toolbar toolbar, TextView textView, FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, WheelPicker wheelPicker, TextView textView2, TextView textView3, DrawableEditText drawableEditText, LinearLayout linearLayout2, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f32731a = view2;
        this.f32732b = view3;
        this.f32733c = cameraLoadingView;
        this.f32734d = toolbar;
        this.f32735e = textView;
        this.f32736f = frameLayout;
        this.f32737g = linearLayout;
        this.f32738i = imageView;
        this.f32739k = imageView2;
        this.f32740o = wheelPicker;
        this.f32741p = textView2;
        this.f32742q = textView3;
        this.f32743r = drawableEditText;
        this.f32744s = linearLayout2;
        this.f32745v = textView4;
        this.f32746w = textView5;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable ViewPointSettingViewModel viewPointSettingViewModel);
}
