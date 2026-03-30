package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetFrostProtectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f30331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30333c;

    protected ActivityTrvSetFrostProtectionBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30331a = itemSettingLayout;
        this.f30332b = textView;
        this.f30333c = textView2;
    }
}
