package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvOneSelectSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f38388b;

    protected LayoutTrvOneSelectSettingsBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, TextView textView) {
        super(obj, view, i11);
        this.f38387a = itemSettingLayout;
        this.f38388b = textView;
    }
}
