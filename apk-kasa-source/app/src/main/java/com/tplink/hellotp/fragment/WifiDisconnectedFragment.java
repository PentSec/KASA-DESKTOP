package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tplink.hellotp.model.DeviceType;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class WifiDisconnectedFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21534f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WifiDisconnectedFragment.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    public static WifiDisconnectedFragment td(int i11) {
        WifiDisconnectedFragment wifiDisconnectedFragment = new WifiDisconnectedFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("deviceTypeOrdinal", i11);
        wifiDisconnectedFragment.setArguments(bundle);
        return wifiDisconnectedFragment;
    }

    private void ud() {
        TextView textView = (TextView) this.f21518b.findViewById(i.tv_desc);
        if (this.f21534f == DeviceType.SMART_SWITCH.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_switch)));
        } else if (this.f21534f == DeviceType.SMART_BULB.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_bulb)));
        } else if (this.f21534f == DeviceType.SMART_PLUG.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_plug)));
        } else if (this.f21534f == DeviceType.SMART_PLUG_MINI.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_plug_mini)));
        } else if (this.f21534f == DeviceType.RANGE_EXTENDER.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.range_extender)));
        } else if (this.f21534f == DeviceType.SMART_ROUTER.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_router_start_onboarding_image_desc_router)));
        } else if (this.f21534f == DeviceType.EXTENDER_SMART_PLUG.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.wifi_extender)));
        } else if (this.f21534f == DeviceType.IP_CAMERA.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.ip_camera)));
        } else if (this.f21534f == DeviceType.SMART_DIMMER.ordinal()) {
            textView.setText(getString(p.wifi_disconnected_message, getString(p.smart_dimmer)));
        }
        this.f21518b.findViewById(i.button_settings).setOnClickListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_disconnected, viewGroup, false);
        if (getArguments() != null) {
            this.f21534f = getArguments().getInt("deviceTypeOrdinal");
        }
        ud();
        return this.f21518b;
    }
}
