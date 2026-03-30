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
import u7.f;
import u7.h;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class IdentifyWireFragment extends PagerStaticPageFragment {
    public static IdentifyWireFragment Od() {
        return new IdentifyWireFragment();
    }

    private String Sd() {
        return a.c() ? "svg/wireinguide/dimmer/threeway/identify_line_wire.svg" : "svg/wireinguide/dimmer/threeway/identify_line_wire_v2.svg";
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        c.b bVarG = bVar.g(Integer.valueOf(i11));
        b.C0802b c0802bF0 = new b.C0802b().f0(getString(p.ks230_qig_identify_line_wire));
        int i12 = p.ks230_qig_identify_line_wire_msg;
        int i13 = p.hs220_qig_line_wires_highlighted;
        this.f18693g = bVarG.i(c0802bF0.c0(getString(i12, getString(i13))).V(getString(p.ks230_qig_line_wires_identified)).S(h.ic_arrow_back).O(h.ic_close_cross).W(Sd()).e0(zn.c.e(getContext(), new d.b().d(Integer.valueOf(f.text_body_danger_highlight)).e("Roboto/Roboto-Medium.ttf").c(), getString(i12, getString(i13)), getString(i13))).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
