package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.DeviceDetailInfoViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDeviceDetailInfoNewIpcBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final LinearLayout H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final FrameLayout M;

    @NonNull
    public final Toolbar P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final RelativeLayout W;

    @NonNull
    public final TextView X;

    @Bindable
    protected DeviceDetailInfoViewModel Y;

    @Bindable
    protected View.OnClickListener Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f26414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26417g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26418i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26419k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f26421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f26423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f26424s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26425v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f26426w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f26427x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26428y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26429z;

    protected ActivityDeviceDetailInfoNewIpcBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, ImageView imageView2, TextView textView3, RelativeLayout relativeLayout3, TextView textView4, TextView textView5, RelativeLayout relativeLayout4, TextView textView6, ImageView imageView3, RelativeLayout relativeLayout5, TextView textView7, TextView textView8, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout6, TextView textView9, TextView textView10, LinearLayout linearLayout2, TextView textView11, TextView textView12, FrameLayout frameLayout, Toolbar toolbar, TextView textView13, RelativeLayout relativeLayout7, TextView textView14) {
        super(obj, view, i11);
        this.f26411a = relativeLayout;
        this.f26412b = relativeLayout2;
        this.f26413c = linearLayout;
        this.f26414d = imageView;
        this.f26415e = textView;
        this.f26416f = textView2;
        this.f26417g = imageView2;
        this.f26418i = textView3;
        this.f26419k = relativeLayout3;
        this.f26420o = textView4;
        this.f26421p = textView5;
        this.f26422q = relativeLayout4;
        this.f26423r = textView6;
        this.f26424s = imageView3;
        this.f26425v = relativeLayout5;
        this.f26426w = textView7;
        this.f26427x = textView8;
        this.f26428y = cameraLoadingView;
        this.f26429z = relativeLayout6;
        this.A = textView9;
        this.B = textView10;
        this.H = linearLayout2;
        this.I = textView11;
        this.L = textView12;
        this.M = frameLayout;
        this.P = toolbar;
        this.Q = textView13;
        this.W = relativeLayout7;
        this.X = textView14;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable DeviceDetailInfoViewModel deviceDetailInfoViewModel);
}
