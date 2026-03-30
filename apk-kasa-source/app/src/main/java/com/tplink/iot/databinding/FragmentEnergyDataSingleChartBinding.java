package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.EnergyBarChart;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentEnergyDataSingleChartBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final EnergyBarChart f32778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f32779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32781d;

    protected FragmentEnergyDataSingleChartBinding(Object obj, View view, int i11, EnergyBarChart energyBarChart, CardView cardView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32778a = energyBarChart;
        this.f32779b = cardView;
        this.f32780c = textView;
        this.f32781d = textView2;
    }
}
