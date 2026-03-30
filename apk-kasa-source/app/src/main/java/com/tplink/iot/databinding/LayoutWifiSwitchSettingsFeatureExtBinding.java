package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutWifiSwitchSettingsFeatureExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f38535g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38536i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchSettingsViewModel f38537k;

    protected LayoutWifiSwitchSettingsFeatureExtBinding(Object obj, View view, int i11, View view2, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, ItemSettingLayout itemSettingLayout6) {
        super(obj, view, i11);
        this.f38529a = view2;
        this.f38530b = itemSettingLayout;
        this.f38531c = itemSettingLayout2;
        this.f38532d = itemSettingLayout3;
        this.f38533e = itemSettingLayout4;
        this.f38534f = itemSettingLayout5;
        this.f38535g = itemSettingLayout6;
    }
}
