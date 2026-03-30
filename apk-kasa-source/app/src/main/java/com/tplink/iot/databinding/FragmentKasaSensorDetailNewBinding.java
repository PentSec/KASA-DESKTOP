package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
public abstract class FragmentKasaSensorDetailNewBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @Bindable
    protected View.OnClickListener I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f33070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f33071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f33073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f33074g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f33075i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33076k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LowBatteryView f33080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f33081s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TPSmartRefreshLayout f33082v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33083w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33084x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f33085y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f33086z;

    protected FragmentKasaSensorDetailNewBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, FirmwareErrorStatusView firmwareErrorStatusView, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, LowBatteryView lowBatteryView, View view2, TPSmartRefreshLayout tPSmartRefreshLayout, RelativeLayout relativeLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f33068a = cardView;
        this.f33069b = cardView2;
        this.f33070c = cardView3;
        this.f33071d = firmwareErrorStatusView;
        this.f33072e = frameLayout;
        this.f33073f = imageView;
        this.f33074g = imageView2;
        this.f33075i = imageView3;
        this.f33076k = linearLayout;
        this.f33077o = linearLayout2;
        this.f33078p = linearLayout3;
        this.f33079q = linearLayout4;
        this.f33080r = lowBatteryView;
        this.f33081s = view2;
        this.f33082v = tPSmartRefreshLayout;
        this.f33083w = relativeLayout;
        this.f33084x = recyclerView;
        this.f33085y = textView;
        this.f33086z = textView2;
        this.A = textView3;
        this.B = textView4;
        this.H = textView5;
    }
}
