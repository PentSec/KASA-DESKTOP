package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerDataBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PowerLineChartV2 f33784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f33785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f33786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f33787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f33788f;

    protected FragmentPowerDataBinding(Object obj, View view, int i11, ImageView imageView, PowerLineChartV2 powerLineChartV2, CardView cardView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f33783a = imageView;
        this.f33784b = powerLineChartV2;
        this.f33785c = cardView;
        this.f33786d = textView;
        this.f33787e = textView2;
        this.f33788f = textView3;
    }
}
