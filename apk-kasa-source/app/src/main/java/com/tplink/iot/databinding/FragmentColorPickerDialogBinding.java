package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPlateWrapView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentColorPickerDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f32446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ColorPlateWrapView f32447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f32448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f32449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f32450e;

    protected FragmentColorPickerDialogBinding(Object obj, View view, int i11, BrightnessSeekBar brightnessSeekBar, ColorPlateWrapView colorPlateWrapView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f32446a = brightnessSeekBar;
        this.f32447b = colorPlateWrapView;
        this.f32448c = imageView;
        this.f32449d = imageView2;
        this.f32450e = linearLayout;
    }
}
