package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessPicker;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBrightnessPickerViewBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessPicker f31510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31514e;

    protected FragmentBrightnessPickerViewBinding(Object obj, View view, int i11, BrightnessPicker brightnessPicker, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, TextView textView) {
        super(obj, view, i11);
        this.f31510a = brightnessPicker;
        this.f31511b = imageView;
        this.f31512c = textViewPlus;
        this.f31513d = textViewPlus2;
        this.f31514e = textView;
    }
}
