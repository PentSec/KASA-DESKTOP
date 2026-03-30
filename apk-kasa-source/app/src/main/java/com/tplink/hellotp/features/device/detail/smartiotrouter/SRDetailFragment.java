package com.tplink.hellotp.features.device.detail.smartiotrouter;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.clientlist.smartrouter.SRWifiClientListActivity;
import com.tplink.hellotp.features.devicesettings.base.DeviceSettingActivity;
import com.tplink.hellotp.features.devicesettings.smartiotrouter.guestwifisetting.SRGuestWifiSettingActivity;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.common.utils.TextUtils;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRDetailFragment extends TPFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f14456s = "SRDetailFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Toolbar f14457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f14458g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f14459i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f14460k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f14461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f14462p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f14463q = new c();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f14464r = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRDetailFragment.this.getActivity().finish();
            w00.a.i(SRDetailFragment.this.getActivity());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRDetailFragment.this.f14460k != null) {
                String string = ((TextView) SRDetailFragment.this.f14460k.findViewById(i.guest_network_ssid_view)).getText().toString();
                String string2 = SRDetailFragment.this.getString(p.statistics_not_available);
                if (!TextUtils.a(string2) && string2.equals(string)) {
                    return;
                }
            }
            SRDetailFragment.this.getActivity().startActivity(new Intent(SRDetailFragment.this.getActivity(), (Class<?>) SRGuestWifiSettingActivity.class));
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DeviceSettingActivity.zh(SRDetailFragment.this.getActivity(), zd0.c.i().c());
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRDetailFragment.this.getActivity().startActivity(SRWifiClientListActivity.ph(SRDetailFragment.this.getActivity(), zd0.c.i().c().getDeviceId()));
        }
    }

    private void ud() {
        this.f14461o.setText(zd0.c.i().c().getDeviceAlias());
    }

    private void yd() {
        Toolbar toolbar = this.f14457f;
        if (toolbar != null) {
            toolbar.setNavigationIcon(h.icon_back);
            this.f14457f.setNavigationOnClickListener(new a());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_sr_detail, viewGroup, false);
        this.f21518b = viewInflate;
        this.f14457f = (Toolbar) viewInflate.findViewById(i.toolbar);
        this.f14458g = this.f21518b.findViewById(i.device_setting);
        this.f14459i = this.f21518b.findViewById(i.clients_view);
        this.f14460k = this.f21518b.findViewById(i.guest_network_view);
        this.f14461o = (TextView) this.f21518b.findViewById(i.device_alias);
        this.f14458g.setOnClickListener(this.f14463q);
        this.f14460k.setOnClickListener(this.f14462p);
        this.f14459i.setOnClickListener(this.f14464r);
        ud();
        yd();
        return this.f21518b;
    }
}
