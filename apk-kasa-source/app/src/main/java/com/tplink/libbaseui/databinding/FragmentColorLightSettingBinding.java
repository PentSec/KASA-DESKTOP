package com.tplink.libbaseui.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPlateWrapView;

/* JADX INFO: loaded from: classes6.dex */
public abstract class FragmentColorLightSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f65297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ColorPlateWrapView f65298b;

    protected FragmentColorLightSettingBinding(Object obj, View view, int i11, BrightnessSeekBar brightnessSeekBar, ColorPlateWrapView colorPlateWrapView) {
        super(obj, view, i11);
        this.f65297a = brightnessSeekBar;
        this.f65298b = colorPlateWrapView;
    }
}
