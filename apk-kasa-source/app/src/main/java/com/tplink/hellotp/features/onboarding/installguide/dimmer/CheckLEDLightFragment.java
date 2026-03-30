package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.a;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import qi.h;
import si.c;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckLEDLightFragment extends PagerStaticPageFragment {
    public static CheckLEDLightFragment Od() {
        Bundle bundle = new Bundle();
        CheckLEDLightFragment checkLEDLightFragment = new CheckLEDLightFragment();
        checkLEDLightFragment.setArguments(bundle);
        return checkLEDLightFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, pn.d
    public boolean onBackPressed() {
        h hVar = this.f18695k;
        if (hVar == null) {
            return false;
        }
        hVar.L4(new c(2), null);
        return true;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_animation_template;
        this.f18693g = bVar.g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(getString(p.check_led_light_title)).c0(getString(p.device_check_led_light_msg, getString(p.main_dimmer_switch))).V(getString(p.button_orange_and_green)).L(getString(p.hs300_not_orange_green)).S(u7.h.ic_arrow_back).F("lottie/installguide/dimmer/threeway/install_guide_check_led_light.json").E()).h(new b.C0317b().h(new a(PageNavigation.Action.FINISH_NOW)).g(new a(PageNavigation.Action.NAVIGATE_FORWARD)).f(new a(PageNavigation.Action.NAVIGATE_JUMP, new si.c(2))).e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
