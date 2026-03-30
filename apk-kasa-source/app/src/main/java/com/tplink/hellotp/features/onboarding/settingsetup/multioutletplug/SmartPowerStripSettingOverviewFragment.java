package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.view.MultiOutletPlugOverviewComponentView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPowerStripSettingOverviewFragment extends AbstractMultiOutletSettingOverviewFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private xk.a f19440r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f19441s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private MultiOutletPlugOverviewComponentView f19442v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f19443w = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.features.onboarding.settingsetup.a aVar = SmartPowerStripSettingOverviewFragment.this.f19418k;
            if (aVar != null) {
                aVar.a(null);
            }
        }
    }

    public static SmartPowerStripSettingOverviewFragment Ld(Bundle bundle) {
        SmartPowerStripSettingOverviewFragment smartPowerStripSettingOverviewFragment = new SmartPowerStripSettingOverviewFragment();
        smartPowerStripSettingOverviewFragment.setArguments(bundle);
        return smartPowerStripSettingOverviewFragment;
    }

    private void Od() {
        List<DeviceContext> list = this.f19416g;
        if (list == null || list.isEmpty()) {
            getActivity().finish();
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment
    protected void Dd() {
        super.Dd();
        if (Ad()) {
            this.f19441s.setVisibility(4);
        } else {
            this.f19441s.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment, on.b
    public void X() {
        super.X();
        this.f19442v.y(this.f19415f);
        Od();
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19440r = new xk.a(view);
        this.f19440r.d(new b.C0802b().c0(getString(p.plug_hs300_customize_your_plugs_message1)).V(getString(p.button_next)).T(this.f19443w).L(getString(p.button_skip)).J(this.f19443w).E());
        MultiOutletPlugOverviewComponentView multiOutletPlugOverviewComponentView = (MultiOutletPlugOverviewComponentView) view.findViewById(i.outlet_component_view);
        this.f19442v = multiOutletPlugOverviewComponentView;
        multiOutletPlugOverviewComponentView.setSettingOverviewListener(this.f19419o);
        this.f19441s = (TextView) view.findViewById(i.button_link_text);
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment
    public int ud() {
        return j.fragment_powerstrip_setting_overview;
    }
}
