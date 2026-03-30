package com.tplink.hellotp.features.onboarding.softble;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.fragment.TPFragment;
import sk.k;
import sk.l;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class UnableToConnectBleDeviceFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f19669w = "UnableToConnectBleDeviceFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f19670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f19671g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19672i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f19673k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f19674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f19675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f19676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f19677r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f19678s = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View.OnClickListener f19679v = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableToConnectBleDeviceFragment.this.f19670f != null) {
                UnableToConnectBleDeviceFragment.this.f19670f.a0();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (UnableToConnectBleDeviceFragment.this.f19670f != null) {
                UnableToConnectBleDeviceFragment.this.f19670f.p();
            }
        }
    }

    private void Ad() {
        com.tplink.hellotp.features.onboarding.b bVar = this.f19672i;
        if (bVar == null || AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A != bVar.e0()) {
            this.f19676q.setText(yd());
        } else {
            Cd();
        }
        this.f19677r.setText(getString(p.wifi_setup_unable_to_connect_bullet_three_text, getString(p.wifi_setup_unable_to_connect_bullet_three_text_placeholder)));
    }

    private void Cd() {
        this.f19673k.setText(p.wifi_setup_unable_to_connect_bullet_two_title);
        this.f19674o.setText(yd());
        this.f19675p.setText(p.wifi_setup_unable_to_connect_bullet_one_title);
        this.f19676q.setText(p.try_different_location_description_ble);
    }

    public static UnableToConnectBleDeviceFragment ud(com.tplink.hellotp.features.onboarding.b bVar) {
        UnableToConnectBleDeviceFragment unableToConnectBleDeviceFragment = new UnableToConnectBleDeviceFragment();
        Bundle bundle = new Bundle();
        d.d(bundle, bVar);
        unableToConnectBleDeviceFragment.setArguments(bundle);
        return unableToConnectBleDeviceFragment;
    }

    private String yd() {
        com.tplink.hellotp.features.onboarding.b bVar = this.f19672i;
        return bVar == null ? getString(p.restart_ble_device_description) : AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A == bVar.e0() ? getString(p.wifi_setup_unable_to_connect_bullet_two_text_plug, this.f19672i.e0().getDisplayString(getContext())) : getString(p.restart_ble_device_description);
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return f19669w;
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19670f = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19672i = d.b(getArguments());
        return layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19671g = new xk.a(view);
        this.f19671g.d(new b.C0802b().f0(getString(p.tws_unable_to_find_your_device_title)).I(j.view_bullet_points_ble_device_content).V(getString(p.button_try_again)).L(getString(p.button_exit_setup)).T(this.f19678s).J(this.f19679v).E());
        View viewG = this.f19671g.g();
        if (viewG != null) {
            this.f19673k = (TextView) viewG.findViewById(i.text_bullet_one_title);
            this.f19674o = (TextView) viewG.findViewById(i.text_bullet_one_text);
            this.f19675p = (TextView) viewG.findViewById(i.text_bullet_three_title);
            this.f19676q = (TextView) viewG.findViewById(i.text_bullet_three_text);
            this.f19677r = (TextView) viewG.findViewById(i.text_bullet_four_text);
        }
        Ad();
    }
}
