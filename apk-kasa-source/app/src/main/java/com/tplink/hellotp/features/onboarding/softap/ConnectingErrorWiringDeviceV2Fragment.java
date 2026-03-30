package com.tplink.hellotp.features.onboarding.softap;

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
import sk.k;
import sk.l;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import zn.c;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectingErrorWiringDeviceV2Fragment extends TPFragment implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f19526f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConnectingErrorWiringDeviceV2Fragment.this.f19526f == null) {
                return;
            }
            ConnectingErrorWiringDeviceV2Fragment.this.f19526f.a(6);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConnectingErrorWiringDeviceV2Fragment.this.f19526f == null) {
                return;
            }
            ConnectingErrorWiringDeviceV2Fragment.this.f19526f.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/support/faq/3400");
        InstallGuideWithWebViewFragment.Jc(bundle).show(getActivity().getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return "ConnectingErrorWiringDeviceV2Fragment";
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19526f = kVar;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.ks230_check_wiring_state)).I(j.view_ks230_switch_traveler_wires_v2).E());
        TextView textView = (TextView) view.findViewById(i.subtitle);
        Context context = getContext();
        String string = getString(p.ks230_check_wiring_subtitle_v2_new);
        String string2 = getString(p.text_installation_guide);
        int color = ContextCompat.getColor(getContext(), f.text_body_highlight);
        c.e eVar = new c.e() { // from class: sk.a
            @Override // zn.c.e
            public final void d() {
                this.f89090a.yd();
            }
        };
        String string3 = getString(p.ks230_turn_off_circuit_breaker);
        Context context2 = getContext();
        int i11 = f.text_body_danger_highlight;
        c.g(context, textView, string, string2, color, eVar, string3, ContextCompat.getColor(context2, i11));
        TextView textView2 = (TextView) view.findViewById(i.subtitle_1);
        Context context3 = getContext();
        d dVarC = new d.b().d(Integer.valueOf(i11)).e("Roboto/Roboto-Medium.ttf").c();
        int i12 = p.ks230_check_wiring_subtitle_seek_assistance_v2;
        int i13 = p.technical_support;
        textView2.setText(c.b(context3, dVarC, getString(i12, getString(i13)), getString(i13)));
        ((TextView) view.findViewById(i.button_connected)).setOnClickListener(new a());
        TextView textView3 = (TextView) view.findViewById(i.button_link_text);
        textView3.setText(p.button_exit_setup);
        textView3.setOnClickListener(new b());
    }
}
