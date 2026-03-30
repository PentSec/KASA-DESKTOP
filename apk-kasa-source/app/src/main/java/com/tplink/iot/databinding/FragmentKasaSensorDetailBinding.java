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
public abstract class FragmentKasaSensorDetailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f33051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f33055g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LowBatteryView f33056i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f33057k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33059p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f33060q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f33061r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f33062s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f33063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33064w;

    protected FragmentKasaSensorDetailBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, FirmwareErrorStatusView firmwareErrorStatusView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LowBatteryView lowBatteryView, TPSmartRefreshLayout tPSmartRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f33049a = cardView;
        this.f33050b = cardView2;
        this.f33051c = firmwareErrorStatusView;
        this.f33052d = frameLayout;
        this.f33053e = imageView;
        this.f33054f = imageView2;
        this.f33055g = imageView3;
        this.f33056i = lowBatteryView;
        this.f33057k = tPSmartRefreshLayout;
        this.f33058o = relativeLayout;
        this.f33059p = recyclerView;
        this.f33060q = textView;
        this.f33061r = textView2;
        this.f33062s = textView3;
        this.f33063v = textView4;
    }
}
