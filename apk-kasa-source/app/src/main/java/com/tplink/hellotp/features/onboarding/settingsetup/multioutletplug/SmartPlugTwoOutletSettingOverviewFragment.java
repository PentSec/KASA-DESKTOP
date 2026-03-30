package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.common.deviceiconview.DevicePortraitAliasView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import qk.d;
import u7.i;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugTwoOutletSettingOverviewFragment extends AbstractMultiOutletSettingOverviewFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DevicePortraitAliasView f19433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DevicePortraitAliasView f19434s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private xk.a f19435v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View.OnClickListener f19436w = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = SmartPlugTwoOutletSettingOverviewFragment.this.f19419o;
            if (dVar != null) {
                dVar.a(0);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d dVar = SmartPlugTwoOutletSettingOverviewFragment.this.f19419o;
            if (dVar != null) {
                dVar.a(1);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.features.onboarding.settingsetup.a aVar = SmartPlugTwoOutletSettingOverviewFragment.this.f19418k;
            if (aVar != null) {
                aVar.a(null);
            }
        }
    }

    private String Ld() {
        return yd() ? com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.e(this.f19415f, getResources(), 2) : Ad() ? com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.e(this.f19415f, getResources(), 1) : com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.e(this.f19415f, getResources(), 0);
    }

    public static SmartPlugTwoOutletSettingOverviewFragment Od(Bundle bundle) {
        SmartPlugTwoOutletSettingOverviewFragment smartPlugTwoOutletSettingOverviewFragment = new SmartPlugTwoOutletSettingOverviewFragment();
        smartPlugTwoOutletSettingOverviewFragment.setArguments(bundle);
        return smartPlugTwoOutletSettingOverviewFragment;
    }

    private void Sd() {
        List<DeviceContext> list = this.f19416g;
        if (list == null || list.isEmpty()) {
            getActivity().finish();
            return;
        }
        if (qk.a.b(this.f19416g.get(0))) {
            this.f19433r.setDeviceIconAlias(this.f19416g.get(0), true);
        } else {
            this.f19433r.setDeviceIconAlias(getResources().getDrawable(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.d(this.f19415f, 0)), getString(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.c(this.f19415f), 1));
        }
        if (qk.a.b(this.f19416g.get(1))) {
            this.f19434s.setDeviceIconAlias(this.f19416g.get(1), true);
        } else {
            this.f19434s.setDeviceIconAlias(getResources().getDrawable(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.d(this.f19415f, 1)), getString(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.c(this.f19415f), 2));
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment, on.b
    public void X() {
        super.X();
        this.f19435v.d(new b.C0802b().f0(getString(p.plug_hs107_name_your_plugs_title)).c0(Ld()).W(com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.a(this.f19415f)).V(getString(p.button_next)).T(this.f19436w).E());
        Sd();
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19433r = (DevicePortraitAliasView) view.findViewById(i.view_plug_1);
        this.f19434s = (DevicePortraitAliasView) view.findViewById(i.view_plug_2);
        this.f19435v = new xk.a(view);
        this.f19433r.setOnClickListener(new a());
        this.f19434s.setOnClickListener(new b());
    }

    @Override // com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment
    public int ud() {
        return com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.b.b(this.f19415f);
    }
}
