package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPlugPowerStatisticBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PowerLineChart f28749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TabLayout f28751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28753f;

    protected ActivityPlugPowerStatisticBinding(Object obj, View view, int i11, LinearLayout linearLayout, PowerLineChart powerLineChart, CardView cardView, TabLayout tabLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28748a = linearLayout;
        this.f28749b = powerLineChart;
        this.f28750c = cardView;
        this.f28751d = tabLayout;
        this.f28752e = textView;
        this.f28753f = textView2;
    }
}
