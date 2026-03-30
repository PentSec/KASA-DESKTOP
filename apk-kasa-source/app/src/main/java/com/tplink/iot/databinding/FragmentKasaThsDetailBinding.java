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
public abstract class FragmentKasaThsDetailBinding extends ViewDataBinding {

    @NonNull
    public final TempHumidityLineChart A;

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

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;

    @Bindable
    protected View.OnClickListener Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f33227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f33228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f33229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f33230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f33231g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33232i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChart f33233k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f33234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f33235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f33236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f33237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f33238s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f33239v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LayoutHubVersionLowerTipDetailCardBinding f33240w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33243z;

    protected FragmentKasaThsDetailBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, View view2, FirmwareErrorStatusView firmwareErrorStatusView, FrameLayout frameLayout, TempHumidityLineChart tempHumidityLineChart, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LayoutHubVersionLowerTipDetailCardBinding layoutHubVersionLowerTipDetailCardBinding, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TempHumidityLineChart tempHumidityLineChart2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i11);
        this.f33225a = cardView;
        this.f33226b = cardView2;
        this.f33227c = cardView3;
        this.f33228d = cardView4;
        this.f33229e = cardView5;
        this.f33230f = view2;
        this.f33231g = firmwareErrorStatusView;
        this.f33232i = frameLayout;
        this.f33233k = tempHumidityLineChart;
        this.f33234o = textView;
        this.f33235p = textView2;
        this.f33236q = imageView;
        this.f33237r = imageView2;
        this.f33238s = imageView3;
        this.f33239v = imageView4;
        this.f33240w = layoutHubVersionLowerTipDetailCardBinding;
        this.f33241x = linearLayout;
        this.f33242y = linearLayout2;
        this.f33243z = linearLayout3;
        this.A = tempHumidityLineChart2;
        this.B = textView3;
        this.H = textView4;
        this.I = textView5;
        this.L = textView6;
        this.M = textView7;
        this.P = textView8;
        this.Q = textView9;
        this.W = textView10;
        this.X = textView11;
        this.Y = textView12;
    }
}
