package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.AreaIntrusionViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAreaIntrusionRegionSettingBinding extends ViewDataBinding {

    @Nullable
    public final TextView A;

    @Nullable
    public final TextView B;

    @Nullable
    public final Toolbar H;

    @Bindable
    protected AreaIntrusionViewModel I;

    @Bindable
    protected View.OnClickListener L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f25585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f25586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View f25587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FrameLayout f25588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f25589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final FrameLayout f25590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ImageView f25591g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final View f25592i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final View f25593k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final ImageView f25594o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final FrameLayout f25595p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final ImageView f25596q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final RelativeLayout f25597r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final ImageView f25598s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final ImageView f25599v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final View f25600w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25601x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public final TextView f25602y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f25603z;

    protected ActivityAreaIntrusionRegionSettingBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, View view5, View view6, ImageView imageView3, FrameLayout frameLayout3, ImageView imageView4, RelativeLayout relativeLayout, ImageView imageView5, ImageView imageView6, View view7, FrameLayout frameLayout4, TextView textView, ImageView imageView7, TextView textView2, TextView textView3, Toolbar toolbar) {
        super(obj, view, i11);
        this.f25585a = view2;
        this.f25586b = view3;
        this.f25587c = view4;
        this.f25588d = frameLayout;
        this.f25589e = imageView;
        this.f25590f = frameLayout2;
        this.f25591g = imageView2;
        this.f25592i = view5;
        this.f25593k = view6;
        this.f25594o = imageView3;
        this.f25595p = frameLayout3;
        this.f25596q = imageView4;
        this.f25597r = relativeLayout;
        this.f25598s = imageView5;
        this.f25599v = imageView6;
        this.f25600w = view7;
        this.f25601x = frameLayout4;
        this.f25602y = textView;
        this.f25603z = imageView7;
        this.A = textView2;
        this.B = textView3;
        this.H = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AreaIntrusionViewModel areaIntrusionViewModel);
}
