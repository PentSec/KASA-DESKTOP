package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f30706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f30707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchSettingsViewModel f30709d;

    protected ActivityWifiSwitchLightOnOffGraduallyKasaStyleBinding(Object obj, View view, int i11, ItemSettingLayout2 itemSettingLayout2, ItemSettingLayout2 itemSettingLayout22) {
        super(obj, view, i11);
        this.f30706a = itemSettingLayout2;
        this.f30707b = itemSettingLayout22;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable WiFiSwitchSettingsViewModel wiFiSwitchSettingsViewModel);
}
