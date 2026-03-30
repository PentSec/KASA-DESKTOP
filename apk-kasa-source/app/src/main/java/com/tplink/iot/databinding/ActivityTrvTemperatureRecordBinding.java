package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.devices.trv.view.chart.TemperatureRecordChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvTemperatureRecordBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f30402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TemperatureRecordChart f30403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TabLayout f30404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30407g;

    protected ActivityTrvTemperatureRecordBinding(Object obj, View view, int i11, LinearLayout linearLayout, CardView cardView, TemperatureRecordChart temperatureRecordChart, TabLayout tabLayout, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30401a = linearLayout;
        this.f30402b = cardView;
        this.f30403c = temperatureRecordChart;
        this.f30404d = tabLayout;
        this.f30405e = textView;
        this.f30406f = textView2;
        this.f30407g = textView3;
    }
}
