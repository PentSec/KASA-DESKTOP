package com.tplink.hellotp.features.onboarding.softap;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.a;
import sk.k;
import sk.l;
import u7.f;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectingErrorWiringDeviceFragment extends TPFragment implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f19522f;

    class a implements a.InterfaceC0353a {
        a() {
        }

        @Override // com.tplink.hellotp.ui.a.InterfaceC0353a
        public void d() {
            Bundle bundle = new Bundle();
            bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/support/faq/3037");
            InstallGuideWithWebViewFragment.Jc(bundle).show(ConnectingErrorWiringDeviceFragment.this.getActivity().getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConnectingErrorWiringDeviceFragment.this.f19522f == null) {
                return;
            }
            ConnectingErrorWiringDeviceFragment.this.f19522f.a(3);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ConnectingErrorWiringDeviceFragment.this.f19522f == null) {
                return;
            }
            ConnectingErrorWiringDeviceFragment.this.f19522f.p();
        }
    }

    @Override // sk.l
    /* JADX INFO: renamed from: f */
    public String getTAG() {
        return "ConnectingErrorWiringDeviceFragment";
    }

    @Override // sk.l
    public void ma(k kVar) {
        this.f19522f = kVar;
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
        new xk.a(view).d(new b.C0802b().f0(getString(p.ks230_check_wiring_state)).I(j.view_ks230_switch_traveler_wires).E());
        TextView textView = (TextView) view.findViewById(i.subtitle);
        Context context = getContext();
        d dVarC = new d.b().d(Integer.valueOf(f.text_body_highlight)).e("Roboto/Roboto-Medium.ttf").c();
        int i11 = p.ks230_check_wiring_subtitle;
        int i12 = p.text_installation_guide;
        textView.setText(zn.c.c(context, dVarC, getString(i11, getString(i12)), zn.a.a(getString(i12), new a())));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView2 = (TextView) view.findViewById(i.subtitle_4);
        Context context2 = getContext();
        d.b bVar = new d.b();
        int i13 = f.text_body_danger_highlight;
        d dVarC2 = bVar.d(Integer.valueOf(i13)).e("Roboto/Roboto-Medium.ttf").c();
        int i14 = p.ks230_check_wiring_subtitle_swap_wires_2;
        int i15 = p.text_satellite_upper;
        textView2.setText(zn.c.b(context2, dVarC2, getString(i14, getString(i15)), getString(i15)));
        TextView textView3 = (TextView) view.findViewById(i.subtitle_7);
        Context context3 = getContext();
        d dVarC3 = new d.b().d(Integer.valueOf(i13)).e("Roboto/Roboto-Medium.ttf").c();
        int i16 = p.ks230_check_wiring_subtitle_seek_assistance;
        int i17 = p.technical_support;
        textView3.setText(zn.c.b(context3, dVarC3, getString(i16, getString(i17)), getString(i17)));
        ((TextView) view.findViewById(i.button_connected)).setOnClickListener(new b());
        TextView textView4 = (TextView) view.findViewById(i.button_link_text);
        textView4.setText(p.button_exit_setup);
        textView4.setOnClickListener(new c());
    }
}
