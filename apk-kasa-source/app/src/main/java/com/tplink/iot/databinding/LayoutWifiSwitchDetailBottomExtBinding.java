package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutWifiSwitchDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f38490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ThingNextEventView f38491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ThingUsageView f38492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchDetailViewModel f38494e;

    protected LayoutWifiSwitchDetailBottomExtBinding(Object obj, View view, int i11, MultiFeaturesGridView multiFeaturesGridView, ThingNextEventView thingNextEventView, ThingUsageView thingUsageView) {
        super(obj, view, i11);
        this.f38490a = multiFeaturesGridView;
        this.f38491b = thingNextEventView;
        this.f38492c = thingUsageView;
    }
}
