package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentDimmerDefaultStatesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView2 f32666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutDefaultStatesSettingKasaStyleBinding f32667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutRePowerSettingKasaStyleBinding f32668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f32670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f32671f;

    protected FragmentDimmerDefaultStatesBinding(Object obj, View view, int i11, BulbBrightnessView2 bulbBrightnessView2, LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding, LayoutRePowerSettingKasaStyleBinding layoutRePowerSettingKasaStyleBinding, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f32666a = bulbBrightnessView2;
        this.f32667b = layoutDefaultStatesSettingKasaStyleBinding;
        this.f32668c = layoutRePowerSettingKasaStyleBinding;
        this.f32669d = linearLayout;
        this.f32670e = textView;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);
}
