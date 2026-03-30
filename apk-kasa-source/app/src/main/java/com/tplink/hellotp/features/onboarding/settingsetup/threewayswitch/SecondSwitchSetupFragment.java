package com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SecondSwitchSetupFragment extends TPFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f19515o = "SecondSwitchSetupFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private xk.a f19516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19517g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f19518i = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f19519k = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SecondSwitchSetupFragment.this.f19517g != null) {
                SecondSwitchSetupFragment.this.f19517g.a(null);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SecondSwitchSetupFragment.this.getActivity() != null) {
                SecondSwitchSetupFragment.this.getActivity().onBackPressed();
            }
        }
    }

    public static SecondSwitchSetupFragment ud() {
        Bundle bundle = new Bundle();
        SecondSwitchSetupFragment secondSwitchSetupFragment = new SecondSwitchSetupFragment();
        secondSwitchSetupFragment.setArguments(bundle);
        return secondSwitchSetupFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_full_bleed_button_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19516f = new xk.a(view);
        this.f19516f.d(new b.C0802b().f0(getString(p.tws_one_down_one_to_go_title)).c0(getString(p.tws_one_down_one_to_go_detail)).W("svg/devicesetting/threewayswitch/second_switch_setup.svg").V(getString(p.button_start)).T(this.f19518i).S(h.ic_arrow_back).R(this.f19519k).E());
    }

    public void yd(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19517g = aVar;
    }
}
