package com.tplink.hellotp.features.onboarding.installguide.dimmer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.common.CustomAnimationViewPagerFragment;
import qi.h;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckDimmerLedFragment extends PagerStaticPageFragment {

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k.L4(new si.c(0), view);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (lj.a.b().a() == null || !lj.a.c()) {
                lj.a.b().d("1.0");
            }
            if (((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k.Y4(view);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (lj.a.b().a() == null || lj.a.c()) {
                lj.a.b().d("2.0");
            }
            if (((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) CheckDimmerLedFragment.this).f18695k.L4(new si.c(6), view);
            }
        }
    }

    public static CheckDimmerLedFragment je() {
        return new CheckDimmerLedFragment();
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, pn.d
    public boolean onBackPressed() {
        h hVar = this.f18695k;
        if (hVar == null) {
            return false;
        }
        hVar.L4(new si.c(0), null);
        return true;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        c.b bVar = new c.b();
        int i11 = j.fragment_common_page_with_svg_template;
        this.f18693g = bVar.g(Integer.valueOf(i11)).f(CustomAnimationViewPagerFragment.class.getName()).i(new b.C0802b().f0(getString(p.check_main_dimmer_led)).c0(getString(p.check_main_dimmer_led_subtitle)).V(getString(p.button_no)).L(getString(p.button_yes)).S(u7.h.ic_arrow_back).W("svg/installguide/dimmer/check_dimmer_led.svg").T(new c()).J(new b()).R(new a()).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(i11, viewGroup, false);
    }
}
