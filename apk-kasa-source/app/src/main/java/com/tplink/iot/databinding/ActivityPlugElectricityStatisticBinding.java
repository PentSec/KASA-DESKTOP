package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.view.iotplug.energymonitor.chart.ElectricityBarChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPlugElectricityStatisticBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ElectricityBarChart f28738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TabLayout f28741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28743f;

    protected ActivityPlugElectricityStatisticBinding(Object obj, View view, int i11, ElectricityBarChart electricityBarChart, LinearLayout linearLayout, CardView cardView, TabLayout tabLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28738a = electricityBarChart;
        this.f28739b = linearLayout;
        this.f28740c = cardView;
        this.f28741d = tabLayout;
        this.f28742e = textView;
        this.f28743f = textView2;
    }
}
