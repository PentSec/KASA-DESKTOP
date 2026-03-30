package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BulbBrightnessView2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityIotDefaultStatesKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView2 f27174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutDefaultStatesSettingKasaStyleBinding f27175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutRePowerSettingKasaStyleBinding f27176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f27177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f27178e;

    protected ActivityIotDefaultStatesKasaStyleBinding(Object obj, View view, int i11, BulbBrightnessView2 bulbBrightnessView2, LayoutDefaultStatesSettingKasaStyleBinding layoutDefaultStatesSettingKasaStyleBinding, LayoutRePowerSettingKasaStyleBinding layoutRePowerSettingKasaStyleBinding, TextView textView) {
        super(obj, view, i11);
        this.f27174a = bulbBrightnessView2;
        this.f27175b = layoutDefaultStatesSettingKasaStyleBinding;
        this.f27176c = layoutRePowerSettingKasaStyleBinding;
        this.f27177d = textView;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);
}
