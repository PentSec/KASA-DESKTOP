package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSensorDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f38073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f38074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f38075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f38076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f38077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f38078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f38079g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LowBatteryView f38080i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f38081k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38082o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RecyclerView f38083p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f38084q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f38085r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f38086s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f38087v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38088w;

    protected LayoutSensorDetailContentExtBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, FirmwareErrorStatusView firmwareErrorStatusView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LowBatteryView lowBatteryView, TPSmartRefreshLayout tPSmartRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f38073a = cardView;
        this.f38074b = cardView2;
        this.f38075c = firmwareErrorStatusView;
        this.f38076d = frameLayout;
        this.f38077e = imageView;
        this.f38078f = imageView2;
        this.f38079g = imageView3;
        this.f38080i = lowBatteryView;
        this.f38081k = tPSmartRefreshLayout;
        this.f38082o = relativeLayout;
        this.f38083p = recyclerView;
        this.f38084q = textView;
        this.f38085r = textView2;
        this.f38086s = textView3;
        this.f38087v = textView4;
    }
}
