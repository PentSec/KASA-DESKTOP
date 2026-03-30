package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.sensor.viewmodel.SensorSettingViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSensorSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f38094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38096e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38098g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SensorSettingViewModel f38099i;

    protected LayoutSensorSettingsFeatureExtBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemInfoLayout itemInfoLayout, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5) {
        super(obj, view, i11);
        this.f38092a = itemSettingLayout;
        this.f38093b = itemSettingLayout2;
        this.f38094c = itemInfoLayout;
        this.f38095d = itemSettingLayout3;
        this.f38096e = itemSettingLayout4;
        this.f38097f = itemSettingLayout5;
    }
}
