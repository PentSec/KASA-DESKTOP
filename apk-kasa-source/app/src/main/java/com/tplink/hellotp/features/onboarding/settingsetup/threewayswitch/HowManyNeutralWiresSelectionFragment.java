package com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.common.pager.navigation.b;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.features.onboarding.installguide.smartswitch.NumberOfSmartSwitchDataModel;
import ti.c;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class HowManyNeutralWiresSelectionFragment extends PagerStaticPageFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19495o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19496p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19497q = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NumberOfSmartSwitchDataModel.a().d(NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.ONE);
            if (((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k.Y4(view);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k == null) {
                return;
            }
            if (NumberOfSmartSwitchDataModel.a().b() == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO) {
                ((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k.L4(new si.c(13), view);
            } else {
                ((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k.Y4(view);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k == null) {
                return;
            }
            ((PagerStaticPageFragment) HowManyNeutralWiresSelectionFragment.this).f18695k.xb("NEUTRAL_REQUIRED");
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f18693g = new c.b().i(new b.C0802b().f0(getString(p.three_way_switch_how_many_swtiches_with_neutral_title)).c0(getString(p.three_way_switch_how_many_swtiches_with_neutral_detail)).V(getString(p.three_way_switch_how_many_swtiches_with_neutral_button_one)).b0(getString(p.three_way_switch_how_many_swtiches_with_neutral_button_both)).L(getString(p.tws_neither_have_neutrals)).T(this.f19495o).Z(this.f19496p).J(this.f19497q).S(h.ic_arrow_back).W("svg/wireinguide/common/wsd_06_1.svg").O(h.ic_close_cross).E()).h(new b.C0317b().e()).e();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_dual_seconday_buttons, viewGroup, false);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
