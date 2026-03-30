package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogIntRangePickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f30860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f30861d;

    protected DialogIntRangePickerBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, NumberPickerView numberPickerView, NumberPickerView numberPickerView2) {
        super(obj, view, i11);
        this.f30858a = imageView;
        this.f30859b = imageView2;
        this.f30860c = numberPickerView;
        this.f30861d = numberPickerView2;
    }
}
