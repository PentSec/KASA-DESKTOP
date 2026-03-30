package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.PageNavigation;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import lj.a;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class TurnOnPowerFragment extends PagerStaticPageFragment {
    public static TurnOnPowerFragment Od() {
        return new TurnOnPowerFragment();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (a.c()) {
            this.f18693g = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(getString(p.hs220_qig_turn_on_power)).c0(getString(p.ks230_qig_turn_on_power_detail)).V(getString(p.button_next)).S(h.ic_arrow_back).O(h.ic_close_cross).W("svg/wireinguide/common/wsd_16.svg").E()).h(new b.C0317b().e()).e();
        } else {
            this.f18693g = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(getString(p.hs220_qig_turn_on_power)).c0(getString(p.ks230_qig_turn_on_power_detail)).V(getString(p.button_next)).L(getString(p.light_not_on_and_off)).S(h.ic_arrow_back).O(h.ic_close_cross).W("svg/wireinguide/common/wsd_16.svg").E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "WireInGuideSwapTravelerFragment")).e()).e();
        }
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }
}
