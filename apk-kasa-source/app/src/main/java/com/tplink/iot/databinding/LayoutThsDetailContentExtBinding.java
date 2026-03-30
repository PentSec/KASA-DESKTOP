package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutThsDetailContentExtBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @Bindable
    protected View.OnClickListener W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f38226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f38227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f38228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f38229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f38230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f38231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f38232g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f38233i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChart f38234k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f38235o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f38236p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f38237q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f38238r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f38239s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f38240v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LayoutHubVersionLowerTipDetailCardBinding f38241w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38242x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChart f38243y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f38244z;

    protected LayoutThsDetailContentExtBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, View view2, FirmwareErrorStatusView firmwareErrorStatusView, FrameLayout frameLayout, FrameLayout frameLayout2, TempHumidityLineChart tempHumidityLineChart, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LayoutHubVersionLowerTipDetailCardBinding layoutHubVersionLowerTipDetailCardBinding, LinearLayout linearLayout, TempHumidityLineChart tempHumidityLineChart2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11) {
        super(obj, view, i11);
        this.f38226a = cardView;
        this.f38227b = cardView2;
        this.f38228c = cardView3;
        this.f38229d = cardView4;
        this.f38230e = view2;
        this.f38231f = firmwareErrorStatusView;
        this.f38232g = frameLayout;
        this.f38233i = frameLayout2;
        this.f38234k = tempHumidityLineChart;
        this.f38235o = textView;
        this.f38236p = textView2;
        this.f38237q = imageView;
        this.f38238r = imageView2;
        this.f38239s = imageView3;
        this.f38240v = imageView4;
        this.f38241w = layoutHubVersionLowerTipDetailCardBinding;
        this.f38242x = linearLayout;
        this.f38243y = tempHumidityLineChart2;
        this.f38244z = textView3;
        this.A = textView4;
        this.B = textView5;
        this.H = textView6;
        this.I = textView7;
        this.L = textView8;
        this.M = textView9;
        this.P = textView10;
        this.Q = textView11;
    }
}
