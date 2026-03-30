package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutKasaTrvOneSelectSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f37429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TitleBarView f37430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f37431c;

    protected LayoutKasaTrvOneSelectSettingsBinding(Object obj, View view, int i11, ItemSettingLayout2 itemSettingLayout2, TitleBarView titleBarView, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f37429a = itemSettingLayout2;
        this.f37430b = titleBarView;
        this.f37431c = textViewPlus;
    }
}
