package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel;
import com.tplink.iot.widget.PirRangeView;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPirSettingBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @Bindable
    protected PirSettingViewModel B;

    @Bindable
    protected View.OnClickListener H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PirRangeView f28703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f28704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28709g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28710i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28711k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28712o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f28713p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28714q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28715r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28716s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28717v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f28718w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28719x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f28720y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f28721z;

    protected ActivityPirSettingBinding(Object obj, View view, int i11, PirRangeView pirRangeView, ImageView imageView, ImageView imageView2, CameraLoadingView cameraLoadingView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, RelativeLayout relativeLayout, SmoothSeekbar smoothSeekbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i11);
        this.f28703a = pirRangeView;
        this.f28704b = imageView;
        this.f28705c = imageView2;
        this.f28706d = cameraLoadingView;
        this.f28707e = constraintLayout;
        this.f28708f = constraintLayout2;
        this.f28709g = linearLayout;
        this.f28710i = linearLayout2;
        this.f28711k = linearLayout3;
        this.f28712o = relativeLayout;
        this.f28713p = smoothSeekbar;
        this.f28714q = textView;
        this.f28715r = textView2;
        this.f28716s = textView3;
        this.f28717v = textView4;
        this.f28718w = textView5;
        this.f28719x = textView6;
        this.f28720y = textView7;
        this.f28721z = textView8;
        this.A = textView9;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PirSettingViewModel pirSettingViewModel);
}
