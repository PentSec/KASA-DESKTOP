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
import com.tplink.iot.viewmodel.ipcamera.setting.LineCrossingViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLineCrossingRegionSettingBinding extends ViewDataBinding {

    @Nullable
    public final ImageView A;

    @Nullable
    public final ImageView B;

    @NonNull
    public final View H;

    @NonNull
    public final FrameLayout I;

    @NonNull
    public final ImageView L;

    @Nullable
    public final TextView M;

    @Nullable
    public final Toolbar P;

    @Bindable
    protected LineCrossingViewModel Q;

    @Bindable
    protected View.OnClickListener W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f28146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View f28147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f28149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ImageView f28151g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final View f28152i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28153k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final ImageView f28154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final View f28155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final View f28156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final ImageView f28157r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28158s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public final ImageView f28159v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final View f28160w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    public final FrameLayout f28161x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    public final ImageView f28162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    public final RelativeLayout f28163z;

    protected ActivityLineCrossingRegionSettingBinding(Object obj, View view, int i11, View view2, View view3, View view4, FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, ImageView imageView2, View view5, FrameLayout frameLayout3, ImageView imageView3, View view6, View view7, ImageView imageView4, FrameLayout frameLayout4, ImageView imageView5, View view8, FrameLayout frameLayout5, ImageView imageView6, RelativeLayout relativeLayout, ImageView imageView7, ImageView imageView8, View view9, FrameLayout frameLayout6, ImageView imageView9, TextView textView, Toolbar toolbar) {
        super(obj, view, i11);
        this.f28145a = view2;
        this.f28146b = view3;
        this.f28147c = view4;
        this.f28148d = frameLayout;
        this.f28149e = imageView;
        this.f28150f = frameLayout2;
        this.f28151g = imageView2;
        this.f28152i = view5;
        this.f28153k = frameLayout3;
        this.f28154o = imageView3;
        this.f28155p = view6;
        this.f28156q = view7;
        this.f28157r = imageView4;
        this.f28158s = frameLayout4;
        this.f28159v = imageView5;
        this.f28160w = view8;
        this.f28161x = frameLayout5;
        this.f28162y = imageView6;
        this.f28163z = relativeLayout;
        this.A = imageView7;
        this.B = imageView8;
        this.H = view9;
        this.I = frameLayout6;
        this.L = imageView9;
        this.M = textView;
        this.P = toolbar;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable LineCrossingViewModel lineCrossingViewModel);
}
