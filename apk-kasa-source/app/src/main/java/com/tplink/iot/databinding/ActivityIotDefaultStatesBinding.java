package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityIotDefaultStatesBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessView f27165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutDefaultStatesSettingBinding f27166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LayoutRePowerSettingBinding f27167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f27168d;

    protected ActivityIotDefaultStatesBinding(Object obj, View view, int i11, BulbBrightnessView bulbBrightnessView, LayoutDefaultStatesSettingBinding layoutDefaultStatesSettingBinding, LayoutRePowerSettingBinding layoutRePowerSettingBinding) {
        super(obj, view, i11);
        this.f27165a = bulbBrightnessView;
        this.f27166b = layoutDefaultStatesSettingBinding;
        this.f27167c = layoutRePowerSettingBinding;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);
}
