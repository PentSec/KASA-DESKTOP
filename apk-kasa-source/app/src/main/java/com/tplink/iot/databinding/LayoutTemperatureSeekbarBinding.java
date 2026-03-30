package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.trv.TemperaturePresetsView;
import com.tplink.iot.widget.trv.TemperatureSeekBar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTemperatureSeekbarBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TemperaturePresetsView f38212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TemperatureSeekBar f38213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f38214c;

    protected LayoutTemperatureSeekbarBinding(Object obj, View view, int i11, TemperaturePresetsView temperaturePresetsView, TemperatureSeekBar temperatureSeekBar, TextView textView) {
        super(obj, view, i11);
        this.f38212a = temperaturePresetsView;
        this.f38213b = temperatureSeekBar;
        this.f38214c = textView;
    }

    @NonNull
    public static LayoutTemperatureSeekbarBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutTemperatureSeekbarBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (LayoutTemperatureSeekbarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_temperature_seekbar, viewGroup, z11, obj);
    }
}
