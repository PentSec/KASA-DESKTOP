package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.yinglan.scrolllayout.ScrollLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseIotDeviceDetailBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @Bindable
    protected IoTDetailBaseViewModel H;

    @Bindable
    protected View.OnClickListener I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LightBgAnimView f25729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsBinding f25730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f25731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f25732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollView f25733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ActivityBaseIotDeviceDetailBottomBinding f25734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25735g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25736i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25737k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25738o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f25739p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f25740q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f25741r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f25742s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f25743v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25744w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f25745x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ScrollLayout f25746y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f25747z;

    protected ActivityBaseIotDeviceDetailBinding(Object obj, View view, int i11, LightBgAnimView lightBgAnimView, LayoutDeviceOverheatTipsBinding layoutDeviceOverheatTipsBinding, CardView cardView, CardView cardView2, ScrollView scrollView, ActivityBaseIotDeviceDetailBottomBinding activityBaseIotDeviceDetailBottomBinding, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, LinearLayout linearLayout, TPSmartRefreshLayout tPSmartRefreshLayout, ScrollLayout scrollLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f25729a = lightBgAnimView;
        this.f25730b = layoutDeviceOverheatTipsBinding;
        this.f25731c = cardView;
        this.f25732d = cardView2;
        this.f25733e = scrollView;
        this.f25734f = activityBaseIotDeviceDetailBottomBinding;
        this.f25735g = frameLayout;
        this.f25736i = frameLayout2;
        this.f25737k = frameLayout3;
        this.f25738o = frameLayout4;
        this.f25739p = imageView;
        this.f25740q = imageView2;
        this.f25741r = imageView3;
        this.f25742s = imageView4;
        this.f25743v = imageView5;
        this.f25744w = linearLayout;
        this.f25745x = tPSmartRefreshLayout;
        this.f25746y = scrollLayout;
        this.f25747z = textView;
        this.A = textView2;
        this.B = textView3;
    }

    public abstract void d(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
