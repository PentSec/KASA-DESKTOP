package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySleepModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f29759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29760b;

    protected ActivitySleepModeBinding(Object obj, View view, int i11, NumberPickerView numberPickerView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f29759a = numberPickerView;
        this.f29760b = textViewPlus;
    }
}
