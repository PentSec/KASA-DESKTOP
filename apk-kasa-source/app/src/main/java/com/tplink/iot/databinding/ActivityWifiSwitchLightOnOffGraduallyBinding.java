package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchSettingsViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWifiSwitchLightOnOffGraduallyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30699g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f30700i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchSettingsViewModel f30701k;

    protected ActivityWifiSwitchLightOnOffGraduallyBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TPSwitchCompat tPSwitchCompat, TPSwitchCompat tPSwitchCompat2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30693a = relativeLayout;
        this.f30694b = relativeLayout2;
        this.f30695c = relativeLayout3;
        this.f30696d = relativeLayout4;
        this.f30697e = tPSwitchCompat;
        this.f30698f = tPSwitchCompat2;
        this.f30699g = textView;
        this.f30700i = textView2;
    }
}
