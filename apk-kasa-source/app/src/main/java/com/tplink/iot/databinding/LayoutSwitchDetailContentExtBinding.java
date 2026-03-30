package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusView;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.iot.widget.LowBatteryView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSwitchDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f38160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FirmwareErrorStatusView f38161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LowBatteryView f38165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f38166g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f38167i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected SwitchDetailViewModel f38168k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38169o;

    protected LayoutSwitchDetailContentExtBinding(Object obj, View view, int i11, DiffuseViewV2 diffuseViewV2, FirmwareErrorStatusView firmwareErrorStatusView, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, LowBatteryView lowBatteryView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f38160a = diffuseViewV2;
        this.f38161b = firmwareErrorStatusView;
        this.f38162c = imageView;
        this.f38163d = linearLayout;
        this.f38164e = linearLayout2;
        this.f38165f = lowBatteryView;
        this.f38166g = textView;
        this.f38167i = textView2;
    }
}
