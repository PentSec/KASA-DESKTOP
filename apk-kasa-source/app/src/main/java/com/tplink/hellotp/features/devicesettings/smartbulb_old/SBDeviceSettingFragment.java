package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.devicesettings.DeviceSettingSetNameFragment;
import com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceComponentView;
import com.tplink.hellotp.features.devicesettings.common.remotecontrol.RemoteControlComponentView;
import com.tplink.hellotp.features.devicesettings.common.time.DeviceTimeView;
import com.tplink.hellotp.features.devicesettings.common.time.timezone.DeviceTimeZoneView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SBDeviceSettingFragment extends TPFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f17111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f17112g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f17113i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ve.a f17114k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RemoteControlComponentView f17115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeleteDeviceComponentView f17116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f17117q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeleteDeviceComponentView.b f17118r = new d();

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SBDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            SBDeviceSettingFragment.this.f17116p.y((AppCompatActivity) SBDeviceSettingFragment.this.getActivity(), SBDeviceSettingFragment.this.f17112g);
        }
    }

    class d implements DeleteDeviceComponentView.b {
        d() {
        }

        @Override // com.tplink.hellotp.features.devicesettings.common.deletedevice.DeleteDeviceComponentView.b
        public void a() {
            if (SBDeviceSettingFragment.this.getActivity() == null) {
                return;
            }
            ((TPActivity) SBDeviceSettingFragment.this.getActivity()).hh();
        }
    }

    private void Ad(View view) {
        this.f17112g = td0.c.h(this.f21517a.c(), this.f17111f);
        TextView textView = (TextView) view.findViewById(u7.i.device_name_text);
        this.f17113i = textView;
        textView.setText(td0.c.h(this.f21517a.c(), this.f17111f).getDeviceAlias());
        this.f17116p = (DeleteDeviceComponentView) view.findViewById(u7.i.delete_device_component);
        ((TextView) view.findViewById(u7.i.model_text)).setText(DiscoveryUtils.a(this.f17112g.getModel(), this.f17112g.getHardwareVersion()));
        ((TextView) view.findViewById(u7.i.mac_address_text)).setText(td0.c.s(this.f17112g.getDeviceAddress()));
        ((TextView) view.findViewById(u7.i.hardware_version_text)).setText(this.f17112g.getHardwareVersion());
        ((TextView) view.findViewById(u7.i.firmware_version_text)).setText(com.tplink.common.i.f(this.f17112g.getSoftwareVersion()));
        view.findViewById(u7.i.device_setting_name_panel).setOnClickListener(this);
        view.findViewById(u7.i.device_setting_pic_panel).setOnClickListener(this);
        View viewFindViewById = view.findViewById(u7.i.device_setting_light_preset_panel);
        Ld(viewFindViewById, view.findViewById(u7.i.preset_bottom_divider));
        viewFindViewById.setOnClickListener(this);
        view.findViewById(u7.i.device_setting_light_default_state_panel).setOnClickListener(this);
        view.findViewById(u7.i.back_exit).setOnClickListener(this);
        RemoteControlComponentView remoteControlComponentView = (RemoteControlComponentView) view.findViewById(u7.i.remote_control_panel);
        this.f17115o = remoteControlComponentView;
        remoteControlComponentView.y(this.f17112g);
        DeviceTimeView deviceTimeView = (DeviceTimeView) view.findViewById(u7.i.device_time);
        deviceTimeView.setViewGroupMvpDelegateListener(new a(deviceTimeView));
        DeviceTimeZoneView deviceTimeZoneView = (DeviceTimeZoneView) view.findViewById(u7.i.device_time_zone);
        deviceTimeZoneView.setViewGroupMvpDelegateListener(new b(deviceTimeZoneView));
        DeleteDeviceComponentView deleteDeviceComponentView = this.f17116p;
        if (deleteDeviceComponentView != null) {
            deleteDeviceComponentView.setDeleteDeviceListener(this.f17118r);
            this.f17116p.setOnClickListener(this.f17117q);
        }
    }

    public static SBDeviceSettingFragment Cd(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", str);
        SBDeviceSettingFragment sBDeviceSettingFragment = new SBDeviceSettingFragment();
        sBDeviceSettingFragment.setArguments(bundle);
        return sBDeviceSettingFragment;
    }

    private void Dd() {
        SBCustomizeIconActivity.ph(getActivity(), this.f17112g.getDeviceId());
    }

    private void Ed() {
        if (this.f17114k != null) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) td0.c.h(this.f21517a.c(), this.f17111f);
            deviceContextImpl.setDeviceType("IOT.SMARTBULB");
            this.f17114k.jf(DeviceSettingSetNameFragment.Wd(deviceContextImpl), "SBPowerUsageActivity.TAG_SET_NAME_FRAGMENT");
        }
    }

    private void Gd() {
        this.f17113i.setText(td0.c.h(this.f21517a.c(), this.f17111f).getDeviceAlias());
    }

    private void Ld(View view, View view2) {
        boolean zA = nb.b.b(this.f17112g, getContext()).a(this.f17112g, "SUPPORTS_NEW_UI");
        view.setVisibility(zA ? 8 : 0);
        view2.setVisibility(zA ? 8 : 0);
    }

    private void yd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f17111f = arguments.getString("EXTRA_KEY_DEVICE_ID");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ve.a) {
            this.f17114k = (ve.a) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.device_setting_name_panel) {
            Ed();
            return;
        }
        if (id2 == u7.i.device_setting_pic_panel) {
            Dd();
            return;
        }
        if (id2 == u7.i.device_setting_light_preset_panel) {
            Intent intent = new Intent(getActivity(), (Class<?>) SBEditPresetActivity.class);
            intent.putExtra("EXTRA_KEY_DEVICE_ID", this.f17111f);
            startActivity(intent);
        } else if (id2 == u7.i.device_setting_light_default_state_panel) {
            startActivity(new Intent(getActivity(), (Class<?>) SBDefaultStateActivity.class));
        } else if (id2 == u7.i.back_exit) {
            getActivity().onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_detail_device_settings_lb, viewGroup, false);
        yd();
        Ad(this.f21518b);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Gd();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    class a implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeView f17119a;

        a(DeviceTimeView deviceTimeView) {
            this.f17119a = deviceTimeView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17119a.k(SBDeviceSettingFragment.this.f17112g);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }

    class b implements com.tplink.hellotp.ui.mvp.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceTimeZoneView f17121a;

        b(DeviceTimeZoneView deviceTimeZoneView) {
            this.f17121a = deviceTimeZoneView;
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onAttachedToWindow() {
            this.f17121a.k(SBDeviceSettingFragment.this.f17112g);
        }

        @Override // com.tplink.hellotp.ui.mvp.f
        public void onDetachedFromWindow() {
        }
    }
}
