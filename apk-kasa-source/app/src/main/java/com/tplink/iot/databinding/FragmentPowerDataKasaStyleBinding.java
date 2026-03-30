package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerDataKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PowerLineChartV2 f33793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f33795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f33796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f33797e;

    protected FragmentPowerDataKasaStyleBinding(Object obj, View view, int i11, PowerLineChartV2 powerLineChartV2, CardView cardView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f33793a = powerLineChartV2;
        this.f33794b = cardView;
        this.f33795c = textView;
        this.f33796d = textView2;
        this.f33797e = textView3;
    }
}
