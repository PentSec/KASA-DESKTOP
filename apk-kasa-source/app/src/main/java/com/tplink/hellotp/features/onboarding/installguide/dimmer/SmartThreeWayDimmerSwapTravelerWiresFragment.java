package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.ui.a;
import ti.c;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class SmartThreeWayDimmerSwapTravelerWiresFragment extends PagerStaticPageFragment {

    class a implements a.InterfaceC0353a {
        a() {
        }

        @Override // com.tplink.hellotp.ui.a.InterfaceC0353a
        public void d() {
            if (((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k.xb("MODAL_SCREEN_EXTERNAL_LINK");
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k.L4(new si.c(3), view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) SmartThreeWayDimmerSwapTravelerWiresFragment.this).f18695k.Ia();
        }
    }

    public static SmartThreeWayDimmerSwapTravelerWiresFragment je() {
        Bundle bundle = new Bundle();
        SmartThreeWayDimmerSwapTravelerWiresFragment smartThreeWayDimmerSwapTravelerWiresFragment = new SmartThreeWayDimmerSwapTravelerWiresFragment();
        smartThreeWayDimmerSwapTravelerWiresFragment.setArguments(bundle);
        return smartThreeWayDimmerSwapTravelerWiresFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.ks230_check_wiring_state)).I(j.view_ks230_switch_traveler_wires).S(h.ic_arrow_back).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_empty_template, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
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
        ((TextView) view.findViewById(i.button_link_text)).setOnClickListener(new c());
    }
}
