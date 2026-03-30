package com.tplink.hellotp.features.onboarding.featuretutorial.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.data.kasacare.model.KasaCarePlan;
import com.tplink.hellotp.features.kasacare.c;
import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;
import xi.f;
import xk.a;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareWelcomeFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18792p = KasaCareWelcomeFragment.class.getSimpleName() + "_EXTRA_DEVICE_ID";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f18793o;

    private void Od(View view) {
        b bVarSd = Sd();
        if (bVarSd == null) {
            return;
        }
        new a(view).d(bVarSd);
    }

    @Nullable
    private b Sd() {
        com.tplink.hellotp.features.kasacare.b bVar = (com.tplink.hellotp.features.kasacare.b) this.f21517a.h().get(com.tplink.hellotp.features.kasacare.b.class);
        return bVar.a(this.f18793o) ? je() ? fe() : ce() : me(bVar) ? de() : ce();
    }

    private void Wd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.f18793o = this.f21517a.c().z(arguments.getString(f18792p, ""));
    }

    private b ce() {
        return new f(getResources()).b(this.f18793o);
    }

    private b de() {
        return new b.C0802b().f0(getString(p.kasa_care_trial_unlocked_title)).c0(getString(p.kasa_care_coming_soon_description)).W("svg/featuretutorial/camera/kasacare/kasa_care.svg").E();
    }

    private b fe() {
        return new b.C0802b().f0(getString(p.kasa_care_trial_unlocked_title)).c0(getString(p.kasa_care_free_trial_description)).W("svg/featuretutorial/camera/kasacare/kasa_care.svg").E();
    }

    private boolean je() {
        h hVar = (h) this.f21517a.h().get(h.class);
        d dVar = (d) this.f21517a.h().get(d.class);
        c cVar = (c) this.f21517a.h().get(c.class);
        d.Companion companion = d.INSTANCE;
        if ("v3".equalsIgnoreCase(cVar.i())) {
            KasaCarePlan kasaCarePlanC = dVar.C();
            return kasaCarePlanC != null && kasaCarePlanC.getIncludedDevices().contains(this.f18793o.getDeviceId()) && kasaCarePlanC.isFreeTrial();
        }
        DeviceKasaCareInfo deviceKasaCareInfoF = hVar.f(this.f18793o);
        if (deviceKasaCareInfoF != null) {
            return deviceKasaCareInfoF.isDeviceOnFreeTrial();
        }
        return false;
    }

    public static KasaCareWelcomeFragment le(DeviceContext deviceContext) {
        KasaCareWelcomeFragment kasaCareWelcomeFragment = new KasaCareWelcomeFragment();
        Bundle bundle = new Bundle();
        bundle.putString(f18792p, deviceContext.getDeviceId());
        kasaCareWelcomeFragment.setArguments(bundle);
        return kasaCareWelcomeFragment;
    }

    private boolean me(com.tplink.hellotp.features.kasacare.b bVar) {
        return bVar.b(this.f18793o) && !Utils.O(((d) this.f21517a.h().get(d.class)).k0(), false) && "v2".equalsIgnoreCase(((c) this.f21517a.h().get(c.class)).i());
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Wd();
        Od(view);
    }
}
