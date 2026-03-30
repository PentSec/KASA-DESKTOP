package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import qi.h;
import si.c;
import ti.c;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import zn.c;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class SmartThreeWayDimmerSwapTravelerWiresV2Fragment extends PagerStaticPageFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresV2Fragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresV2Fragment.this).f18695k.L4(new c(6), view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresV2Fragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresV2Fragment.this).f18695k.Ia();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fe() {
        h hVar = this.f18695k;
        if (hVar == null) {
            return;
        }
        hVar.xb("MODAL_SCREEN_EXTERNAL_LINK");
    }

    public static SmartThreeWayDimmerSwapTravelerWiresV2Fragment je() {
        Bundle bundle = new Bundle();
        SmartThreeWayDimmerSwapTravelerWiresV2Fragment smartThreeWayDimmerSwapTravelerWiresV2Fragment = new SmartThreeWayDimmerSwapTravelerWiresV2Fragment();
        smartThreeWayDimmerSwapTravelerWiresV2Fragment.setArguments(bundle);
        return smartThreeWayDimmerSwapTravelerWiresV2Fragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.ks230_check_wiring_state)).I(j.view_ks230_switch_traveler_wires_v2).S(u7.h.ic_arrow_back).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(i.subtitle);
        Context context = getContext();
        String string = getString(p.ks230_check_wiring_subtitle_v2_new);
        String string2 = getString(p.text_installation_guide);
        int color = ContextCompat.getColor(getContext(), f.text_body_highlight);
        c.e eVar = new c.e() { // from class: lj.f
            @Override // zn.c.e
            public final void d() {
                this.f81972a.fe();
            }
        };
        String string3 = getString(p.ks230_turn_off_circuit_breaker);
        Context context2 = getContext();
        int i11 = f.text_body_danger_highlight;
        zn.c.g(context, textView, string, string2, color, eVar, string3, ContextCompat.getColor(context2, i11));
        TextView textView2 = (TextView) view.findViewById(i.subtitle_1);
        Context context3 = getContext();
        d dVarC = new d.b().d(Integer.valueOf(i11)).e("Roboto/Roboto-Medium.ttf").c();
        int i12 = p.ks230_check_wiring_subtitle_seek_assistance_v2;
        int i13 = p.technical_support;
        textView2.setText(zn.c.b(context3, dVarC, getString(i12, getString(i13)), getString(i13)));
        ((TextView) view.findViewById(i.button_connected)).setOnClickListener(new a());
        ((TextView) view.findViewById(i.button_link_text)).setOnClickListener(new b());
    }
}
