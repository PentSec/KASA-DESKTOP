package com.tplink.hellotp.features.onboarding.wireinguide.dimmer;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.fragment.TPFragment;
import pn.d;
import qi.g;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import zn.c;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class WireInGuideSwapTravelerFragment extends TPFragment implements g, d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private qi.d f20036f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WireInGuideSwapTravelerFragment.this.f20036f == null) {
                return;
            }
            WireInGuideSwapTravelerFragment.this.f20036f.ga();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (WireInGuideSwapTravelerFragment.this.f20036f == null) {
                return;
            }
            WireInGuideSwapTravelerFragment.this.f20036f.ga();
        }
    }

    public static WireInGuideSwapTravelerFragment Ad() {
        return new WireInGuideSwapTravelerFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/support/faq/3400");
        InstallGuideWithWebViewFragment.Jc(bundle).show(getActivity().getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
    }

    @Override // pn.d
    public boolean onBackPressed() {
        qi.d dVar = this.f20036f;
        if (dVar == null) {
            return true;
        }
        dVar.ga();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xk.b bVarE = new b.C0802b().f0(getString(p.ks230_check_wiring_state)).I(j.view_ks230_switch_traveler_wires_v2).S(h.ic_arrow_back).O(h.ic_close_cross).N(new b()).R(new a()).E();
        xk.a aVar = new xk.a(view);
        aVar.n(getActivity());
        aVar.d(bVarE);
        TextView textView = (TextView) view.findViewById(i.subtitle);
        Context context = getContext();
        String string = getString(p.ks230_check_wiring_subtitle_v2_new);
        String string2 = getString(p.text_installation_guide);
        int color = ContextCompat.getColor(getContext(), f.text_body_highlight);
        c.e eVar = new c.e() { // from class: hl.e
            @Override // zn.c.e
            public final void d() {
                this.f77458a.yd();
            }
        };
        String string3 = getString(p.ks230_turn_off_circuit_breaker);
        Context context2 = getContext();
        int i11 = f.text_body_danger_highlight;
        zn.c.g(context, textView, string, string2, color, eVar, string3, ContextCompat.getColor(context2, i11));
        TextView textView2 = (TextView) view.findViewById(i.subtitle_1);
        Context context3 = getContext();
        zn.d dVarC = new d.b().d(Integer.valueOf(i11)).e("Roboto/Roboto-Medium.ttf").c();
        int i12 = p.ks230_check_wiring_subtitle_seek_assistance_v2;
        int i13 = p.technical_support;
        textView2.setText(zn.c.b(context3, dVarC, getString(i12, getString(i13)), getString(i13)));
        ((TextView) view.findViewById(i.button_connected)).setOnClickListener(new c());
    }

    @Override // qi.g
    public void q8(qi.d dVar) {
        this.f20036f = dVar;
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
