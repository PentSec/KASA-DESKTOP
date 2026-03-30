package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.kasadevices.kasatrv.view.chart.HeatingTimeBarChartView;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityBarChartView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKe110HistoryDataMonthAndYearBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final HeatingTimeBarChartView f33418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TempHumidityBarChartView f33419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TempHumidityBarChartView f33421f;

    protected FragmentKe110HistoryDataMonthAndYearBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, HeatingTimeBarChartView heatingTimeBarChartView, TempHumidityBarChartView tempHumidityBarChartView, LinearLayout linearLayout, TempHumidityBarChartView tempHumidityBarChartView2) {
        super(obj, view, i11);
        this.f33416a = cardView;
        this.f33417b = cardView2;
        this.f33418c = heatingTimeBarChartView;
        this.f33419d = tempHumidityBarChartView;
        this.f33420e = linearLayout;
        this.f33421f = tempHumidityBarChartView2;
    }
}
