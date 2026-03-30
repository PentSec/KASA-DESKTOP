package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.iot.widget.trv.TemperatureSlider;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LowBatteryView f38356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TemperatureSlider f38357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ToastTipBarView f38358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f38359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f38360g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f38361i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38362k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected TRVDetailViewModel f38363o;

    protected LayoutTrvDetailContentExtBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, LowBatteryView lowBatteryView, TemperatureSlider temperatureSlider, ToastTipBarView toastTipBarView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38354a = imageView;
        this.f38355b = imageView2;
        this.f38356c = lowBatteryView;
        this.f38357d = temperatureSlider;
        this.f38358e = toastTipBarView;
        this.f38359f = textView;
        this.f38360g = textView2;
        this.f38361i = textView3;
    }
}
