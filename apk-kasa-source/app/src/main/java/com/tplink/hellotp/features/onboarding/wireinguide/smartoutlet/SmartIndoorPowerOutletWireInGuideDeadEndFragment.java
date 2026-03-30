package com.tplink.hellotp.features.onboarding.wireinguide.smartoutlet;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideDeadEndFragment;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.util.o;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartIndoorPowerOutletWireInGuideDeadEndFragment extends WireInGuideDeadEndFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TextUtils.isEmpty(((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20025f)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(InstallGuideWithWebViewFragment.f20750b, ((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20025f);
            InstallGuideWithWebViewFragment.Jc(bundle).show(SmartIndoorPowerOutletWireInGuideDeadEndFragment.this.getChildFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k != null) {
                ((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k.ga();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k != null) {
                ((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k.o8();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k != null) {
                ((WireInGuideDeadEndFragment) SmartIndoorPowerOutletWireInGuideDeadEndFragment.this).f20028k.ga();
            }
        }
    }

    public static SmartIndoorPowerOutletWireInGuideDeadEndFragment Wd(xk.b bVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_EXTERNAL_URL", str);
        o.g(bundle, "EXTRA_PAGE_VIEW_MODEL", bVar);
        SmartIndoorPowerOutletWireInGuideDeadEndFragment smartIndoorPowerOutletWireInGuideDeadEndFragment = new SmartIndoorPowerOutletWireInGuideDeadEndFragment();
        smartIndoorPowerOutletWireInGuideDeadEndFragment.setArguments(bundle);
        return smartIndoorPowerOutletWireInGuideDeadEndFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.wireinguide.common.WireInGuideDeadEndFragment
    public xk.b td(xk.b bVar) {
        return new b.C0802b(bVar).R(new d()).T(new c()).Z(new b()).J(new a()).E();
    }
}
