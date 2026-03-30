package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPowerStripSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f37755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected PowerStripSettingsViewModel f37758f;

    protected LayoutPowerStripSettingsFeatureExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, RecyclerView recyclerView) {
        super(obj, view, i11);
        this.f37753a = itemSettingLayout;
        this.f37754b = itemSettingLayout2;
        this.f37755c = itemSettingLayout3;
        this.f37756d = recyclerView;
    }
}
