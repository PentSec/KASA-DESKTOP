package com.tplink.hellotp.features.devicesettings.smartiotrouter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.common.deviceinfo.DeviceInfoComponentView;
import com.tplink.hellotp.features.devicesettings.common.time.DeviceTimeView;
import com.tplink.hellotp.features.devicesettings.common.time.timezone.DeviceTimeZoneView;
import com.tplink.hellotp.features.devicesettings.smartiotrouter.screenaccesspin.SRSetPinActivity;
import com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting.SRWifiSettingActivity;
import com.tplink.hellotp.features.manualwansetup.ManualWanSetupActivity;
import com.tplink.hellotp.features.rules.rulelist.RuleListActivity;
import com.tplinkra.iot.devices.router.impl.RouterDeviceState;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SRDeviceSettingFragment extends AbstractDeviceSettingFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f17410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f17411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f17412s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceInfoComponentView f17413v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f17414w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f17415x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f17416y = new c();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View.OnClickListener f17417z = new d();
    private View.OnClickListener A = new e();
    private View.OnClickListener B = new f();
    private View.OnClickListener H = new g();

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRDeviceSettingFragment.this.getActivity().startActivity(new Intent(SRDeviceSettingFragment.this.getActivity(), (Class<?>) SRWifiSettingActivity.class));
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualWanSetupActivity.Ch(SRDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SRDeviceSettingFragment.this).f15838i.getDeviceId());
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRSetPinActivity.Dh(SRDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SRDeviceSettingFragment.this).f15838i.getDeviceId());
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            RuleListActivity.INSTANCE.a(SRDeviceSettingFragment.this.getActivity());
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BoundDeviceRemovePromptActivity.sh(SRDeviceSettingFragment.this.getActivity(), ((AbstractDeviceSettingFragment) SRDeviceSettingFragment.this).f15838i);
        }
    }

    public static SRDeviceSettingFragment Ld(Bundle bundle) {
        SRDeviceSettingFragment sRDeviceSettingFragment = new SRDeviceSettingFragment();
        sRDeviceSettingFragment.setArguments(bundle);
        return sRDeviceSettingFragment;
    }

    private void Od() {
        RouterDeviceState routerDeviceState = (RouterDeviceState) td0.b.e(this.f15838i, RouterDeviceState.class);
        if (routerDeviceState != null) {
            this.f17413v.setMacAddressView(td0.c.s(routerDeviceState.getLanMac()));
        }
    }

    @Override // on.b
    public void X() {
        this.f17413v.b(this.f15838i);
        Od();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        X();
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.wifi_setting_panel);
        this.f17410q = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f17416y);
        View viewFindViewById2 = view.findViewById(i.internet_setting_panel);
        this.f17411r = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f17417z);
        View viewFindViewById3 = view.findViewById(i.smart_actions_panel);
        this.f17415x = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this.B);
        View viewFindViewById4 = view.findViewById(i.screen_pin_panel);
        this.f17412s = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this.A);
        this.f17413v = (DeviceInfoComponentView) view.findViewById(i.device_info_component);
        View viewFindViewById5 = view.findViewById(i.delete_device_button);
        this.f17414w = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this.H);
        DeviceTimeView deviceTimeView = (DeviceTimeView) view.findViewById(i.device_time);
        deviceTimeView.setViewGroupMvpDelegateListener(new a(deviceTimeView));
        DeviceTimeZoneView deviceTimeZoneView = (DeviceTimeZoneView) view.findViewById(i.device_time_zone);
        deviceTimeZoneView.setViewGroupMvpDelegateListener(new b(deviceTimeZoneView));
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.old.AbstractDeviceSettingFragment
    protected int ud() {
        return j.fragment_sr_device_settings;
    }

    class a implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeView f17418a;

        a(DeviceTimeView deviceTimeView) {
            this.f17418a = deviceTimeView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17418a.k(((AbstractDeviceSettingFragment) SRDeviceSettingFragment.this).f15838i);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }

    class b implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeZoneView f17420a;

        b(DeviceTimeZoneView deviceTimeZoneView) {
            this.f17420a = deviceTimeZoneView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17420a.k(((AbstractDeviceSettingFragment) SRDeviceSettingFragment.this).f15838i);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }
}
