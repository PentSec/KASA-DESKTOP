package com.tplink.hellotp.features.onboarding.wireinguide.dimmer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import lj.a;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class LabelTravelerWireFragment extends PagerStaticPageFragment {
    public static LabelTravelerWireFragment Od() {
        return new LabelTravelerWireFragment();
    }

    private int Sd() {
        return a.c() ? p.ks230_label_traveler_wires_msg : p.ks230_label_traveler_wires_msg_v2;
    }

    private String Wd() {
        return a.c() ? "svg/wireinguide/dimmer/threeway/label_traveler_wire.svg" : "svg/wireinguide/dimmer/threeway/label_traveler_wire_v2.svg";
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        this.f18693g = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(getString(p.tws_label_traveler_wire_title)).c0(getString(Sd())).V(getString(p.button_next)).S(h.ic_arrow_back).O(h.ic_close_cross).W(Wd()).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
