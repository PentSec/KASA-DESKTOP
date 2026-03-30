package com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import yk.d;

/* JADX INFO: loaded from: classes3.dex */
public class UnableConnectHomeWifiFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f19970p = "UnableConnectHomeWifiFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private yk.c f19971f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f19972g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AddDeviceViewType f19973i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f19974k = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19975o = new c();

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableConnectHomeWifiFragment.this.f19971f != null) {
                UnableConnectHomeWifiFragment.this.f19971f.Qb();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableConnectHomeWifiFragment.this.f19971f != null) {
                UnableConnectHomeWifiFragment.this.f19971f.P2();
            }
        }
    }

    @SuppressLint({"SetTextI18n"})
    private void Ad(View view) {
        TextView textView = (TextView) view.findViewById(i.text_bullet_one_title);
        TextView textView2 = (TextView) view.findViewById(i.text_bullet_one_text);
        TextView textView3 = (TextView) view.findViewById(i.text_bullet_two_title);
        TextView textView4 = (TextView) view.findViewById(i.text_bullet_two_text);
        if (textView != null && textView2 != null) {
            textView.setText(p.onboarding_error_page_check_led_state_title);
            AddDeviceViewType addDeviceViewType = this.f19973i;
            if (addDeviceViewType == null || !(addDeviceViewType == AddDeviceViewType.DEVICE_SMART_PLUG_MINI || addDeviceViewType == AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125)) {
                textView2.setText(getString(p.unable_connect_wifi_des_2) + "\n" + getString(p.unable_connect_wifi_des_1));
            } else if (td0.b.K(this.f19972g)) {
                textView2.setText(getString(p.unable_connect_wifi_des_2) + "\n" + getString(p.unable_connect_wifi_des_1));
            } else {
                textView2.setText(getString(p.unable_connect_plug_mini_wifi_des_2) + "\n" + getString(p.unable_connect_plug_mini_wifi_des_1));
            }
        }
        if (ud()) {
            if (textView3 == null || textView4 == null) {
                return;
            }
            textView3.setText(p.unable_connect_wifi_subtitle2);
            textView4.setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
            return;
        }
        if (textView3 != null && textView4 != null) {
            textView3.setText(p.check_for_wifi_encryption_title);
            textView4.setText(getString(p.check_for_wifi_encryption_msg));
        }
        TextView textView5 = (TextView) view.findViewById(i.text_bullet_three_title);
        TextView textView6 = (TextView) view.findViewById(i.text_bullet_three_text);
        if (textView5 == null || textView6 == null) {
            return;
        }
        textView5.setText(p.unable_connect_wifi_subtitle2);
        textView6.setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
    }

    private boolean ud() {
        ScanNetwork network;
        yk.c cVar = this.f19971f;
        return cVar == null || (network = cVar.getNetwork()) == null || network.getWpa3Support() != null;
    }

    private int yd() {
        return ud() ? j.fragment_unable_connect_home_wifi : j.fragment_unable_connect_home_wifi_with_wpa3;
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19971f = cVar;
    }

    @Override // yk.d
    public String f() {
        return f19970p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.c) {
            this.f19971f = (yk.c) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        yk.c cVar = this.f19971f;
        if (cVar != null) {
            this.f19972g = cVar.getDeviceContext();
            this.f19973i = this.f19971f.e0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        viewInflate.setOnTouchListener(new a());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.a aVar = new xk.a(view);
        aVar.d(new b.C0802b().f0(getString(p.unable_connect_wifi_title)).I(yd()).V(getString(p.button_restart_setup)).L(getString(p.button_exit_setup)).T(this.f19974k).J(this.f19975o).E());
        View viewG = aVar.g();
        if (viewG != null) {
            Ad(viewG);
        }
    }
}
