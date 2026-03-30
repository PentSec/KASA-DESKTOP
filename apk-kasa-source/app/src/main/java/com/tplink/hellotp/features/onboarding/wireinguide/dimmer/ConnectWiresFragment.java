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
public class ConnectWiresFragment extends PagerStaticPageFragment {
    public static ConnectWiresFragment Od() {
        return new ConnectWiresFragment();
    }

    private String Sd() {
        if (a.c()) {
            return getString(p.ks230_connect_wires_msg);
        }
        return getString(p.ks230_connect_wires_msg) + "\n" + getString(p.ks230_connect_wires_msg_note);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        this.f18693g = bVar.g(Integer.valueOf(i11)).i(new b.C0802b().f0(getString(p.tws_connect_wires_title)).c0(Sd()).V(getString(p.button_next)).S(h.ic_arrow_back).O(h.ic_close_cross).W("svg/wireinguide/dimmer/threeway/connect_wires_2.svg").E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
