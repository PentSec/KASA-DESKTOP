package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKe110HistoryDataDayBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f33402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f33403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChartView f33404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TempHumidityLineChartView f33407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33408g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33409i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33410k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33411o;

    protected FragmentKe110HistoryDataDayBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, TempHumidityLineChartView tempHumidityLineChartView, ImageView imageView, ImageView imageView2, TempHumidityLineChartView tempHumidityLineChartView2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f33402a = cardView;
        this.f33403b = cardView2;
        this.f33404c = tempHumidityLineChartView;
        this.f33405d = imageView;
        this.f33406e = imageView2;
        this.f33407f = tempHumidityLineChartView2;
        this.f33408g = textViewPlus;
        this.f33409i = textViewPlus2;
        this.f33410k = textViewPlus3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
