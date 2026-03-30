package com.tplink.libbaseui.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.ColorTempWrapView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentColorTemperatureSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f65303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ColorTempWrapView f65304b;

    protected FragmentColorTemperatureSettingBinding(Object obj, View view, int i11, BrightnessSeekBar brightnessSeekBar, ColorTempWrapView colorTempWrapView) {
        super(obj, view, i11);
        this.f65303a = brightnessSeekBar;
        this.f65304b = colorTempWrapView;
    }
}
