package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.ths.view.chart.TempHumidityBarChart;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentThsHistoryDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f35877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f35878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TempHumidityBarChart f35879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChart f35880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35883g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TempHumidityBarChart f35884i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChart f35885k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f35886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f35887p;

    protected FragmentThsHistoryDataBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, TempHumidityBarChart tempHumidityBarChart, TempHumidityLineChart tempHumidityLineChart, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout, TempHumidityBarChart tempHumidityBarChart2, TempHumidityLineChart tempHumidityLineChart2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35877a = cardView;
        this.f35878b = cardView2;
        this.f35879c = tempHumidityBarChart;
        this.f35880d = tempHumidityLineChart;
        this.f35881e = imageView;
        this.f35882f = relativeLayout;
        this.f35883g = linearLayout;
        this.f35884i = tempHumidityBarChart2;
        this.f35885k = tempHumidityLineChart2;
        this.f35886o = textView;
        this.f35887p = textView2;
    }
}
