package com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.smartswitch.NumberOfSmartSwitchDataModel;
import com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupActivity;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ThreeWaySwitchCountSelectionFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f20044r = "ThreeWaySwitchCountSelectionFragment";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static d f20045s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f20046o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f20047p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f20048q = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.ONE);
            if (((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k.Y4(view);
            }
            if (ThreeWaySwitchCountSelectionFragment.f20045s != null) {
                ThreeWaySwitchCountSelectionFragment.f20045s.a();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k != null) {
                NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO);
                ((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k.Y4(view);
            }
            if (ThreeWaySwitchCountSelectionFragment.f20045s != null) {
                ThreeWaySwitchCountSelectionFragment.f20045s.b();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ThreeWaySwitchCountSelectionFragment.this.getActivity() != null && (ThreeWaySwitchCountSelectionFragment.this.getActivity() instanceof SettingSetupActivity)) {
                ThreeWaySwitchCountSelectionFragment.this.getActivity().onBackPressed();
            }
            if (((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k != null) {
                ((PagerStaticPageFragment) ThreeWaySwitchCountSelectionFragment.this).f18695k.C8(view);
            }
        }
    }

    public interface d {
        void a();

        void b();
    }

    public static ThreeWaySwitchCountSelectionFragment le(d dVar) {
        ThreeWaySwitchCountSelectionFragment threeWaySwitchCountSelectionFragment = new ThreeWaySwitchCountSelectionFragment();
        f20045s = dVar;
        return threeWaySwitchCountSelectionFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.three_way_switch_how_many_switches_title)).c0(getString(p.three_way_switch_how_many_switches_detail)).V(getString(p.three_way_switch_how_many_switches_button_one)).b0(getString(p.three_way_switch_how_many_switches_button_two)).T(this.f20046o).Z(this.f20047p).S(h.ic_arrow_back).R(this.f20048q).W("svg/wireinguide/smartswitch/threeway/how_many_switches.svg").O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_dual_seconday_buttons, viewGroup, false);
    }
}
