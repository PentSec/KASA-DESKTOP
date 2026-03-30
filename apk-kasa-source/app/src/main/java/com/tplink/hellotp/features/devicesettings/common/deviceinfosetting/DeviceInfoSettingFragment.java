package com.tplink.hellotp.features.devicesettings.common.deviceinfosetting;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.common.deviceinfo.DeviceInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.networkinfo.NetworkInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.thirdpartsetup.HomeKitSetupInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.time.DeviceTimeView;
import com.tplink.hellotp.features.devicesettings.common.time.location.DeviceTimeLocationView;
import com.tplink.hellotp.features.devicesettings.common.time.timezone.DeviceTimeZoneView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import gh.a;
import gh.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceInfoSettingFragment extends TPFragment {
    public static final String A = "DeviceInfoSettingFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected DeviceContext f16863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f16864g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f16865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f16866k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceTimeZoneView f16867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceTimeLocationView f16868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceTimeView f16869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private NetworkInfoComponentView f16870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f16871s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a f16872v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private a f16873w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f16874x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private DeviceInfoComponentView f16875y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private HomeKitSetupInfoComponentView f16876z;

    private void Cd(View view) {
        this.f16875y = (DeviceInfoComponentView) view.findViewById(i.component_view_device_info);
        a aVar = new a(view.findViewById(i.layout_model_view));
        this.f16871s = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_settings_device_model)).n());
        this.f16871s.E(true);
        a aVar2 = new a(view.findViewById(i.layout_hardware_version_view));
        this.f16872v = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_hardware_version)).n());
        this.f16872v.E(true);
        a aVar3 = new a(view.findViewById(i.layout_firmware_version_view));
        this.f16873w = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.device_settings_firmware_version)).n());
        this.f16873w.E(true);
        a aVar4 = new a(view.findViewById(i.layout_mac_address_view));
        this.f16874x = aVar4;
        aVar4.a(new b.C0502b().o(getString(p.device_settings_mac_address)).n());
        this.f16874x.E(true);
    }

    private void Dd(View view) {
        DeviceTimeZoneView deviceTimeZoneView = (DeviceTimeZoneView) view.findViewById(i.view_timezone);
        this.f16867o = deviceTimeZoneView;
        a aVar = new a(deviceTimeZoneView);
        this.f16864g = aVar;
        aVar.a(new b.C0502b().o(getString(p.device_settings_time_zone)).n());
        this.f16864g.E(true);
        DeviceTimeLocationView deviceTimeLocationView = (DeviceTimeLocationView) view.findViewById(i.view_location);
        this.f16868p = deviceTimeLocationView;
        a aVar2 = new a(deviceTimeLocationView);
        this.f16865i = aVar2;
        aVar2.a(new b.C0502b().o(getString(p.device_settings_location)).n());
        this.f16865i.E(true);
        DeviceTimeView deviceTimeView = (DeviceTimeView) view.findViewById(i.view_device_time);
        this.f16869q = deviceTimeView;
        a aVar3 = new a(deviceTimeView);
        this.f16866k = aVar3;
        aVar3.a(new b.C0502b().o(getString(p.device_settings_device_time)).n());
        this.f16866k.E(true);
    }

    private void Ed(View view) {
        this.f16870r = (NetworkInfoComponentView) view.findViewById(i.component_view_network_info);
    }

    private void td() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f16863f = x7.i.u().c().z(string);
            }
        }
        if (this.f16863f == null) {
            this.f16863f = new DeviceContextImpl();
        }
    }

    public static DeviceInfoSettingFragment yd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        DeviceInfoSettingFragment deviceInfoSettingFragment = new DeviceInfoSettingFragment();
        deviceInfoSettingFragment.setArguments(bundle);
        return deviceInfoSettingFragment;
    }

    public void Ad(DeviceContext deviceContext) {
        NetworkInfoComponentView networkInfoComponentView = this.f16870r;
        if (networkInfoComponentView != null) {
            networkInfoComponentView.p(deviceContext);
        }
        this.f16875y.b(deviceContext);
        this.f16875y.setMacAddressView(deviceContext.getDeviceAddress());
        this.f16867o.k(deviceContext);
        this.f16869q.k(deviceContext);
        this.f16876z.w(deviceContext);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        td();
        return layoutInflater.inflate(ud(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Dd(view);
        Ed(view);
        Cd(view);
        View viewFindViewById = view.findViewById(i.image_nav_icon);
        if (viewFindViewById != null) {
            viewFindViewById.setFocusable(true);
            viewFindViewById.setFocusableInTouchMode(true);
            viewFindViewById.requestFocus();
        }
        this.f16876z = (HomeKitSetupInfoComponentView) view.findViewById(i.view_homekit_setup_info_container);
        Ad(this.f16863f);
    }

    public int ud() {
        return j.fragment_device_info_setting;
    }
}
