package com.tplink.hellotp.features.onboarding.wireinguide.dimmer;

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
public class GetStartedFragment extends PagerStaticPageFragment {
    public static GetStartedFragment Od() {
        return new GetStartedFragment();
    }

    private String Sd() {
        return a.c() ? "svg/wireinguide/dimmer/threeway/get_started.svg" : "svg/wireinguide/dimmer/threeway/get_started_v2.svg";
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        this.f18693g = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(getString(p.hs220_qig_get_started)).c0(getString(p.hs220_qig_get_started_detail)).V(getString(p.kc_obd_install_start_btn_text_lower)).L(getString(p.tws_lets_start_subtext)).S(h.ic_arrow_back).O(h.ic_close_cross).W(Sd()).E()).h(new b.C0317b().g(new com.tplink.hellotp.features.onboarding.common.pager.navigation.a(PageNavigation.Action.SHOW_MODAL, "MODAL_SAFETY_INFORMATION_SCREEN")).e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
