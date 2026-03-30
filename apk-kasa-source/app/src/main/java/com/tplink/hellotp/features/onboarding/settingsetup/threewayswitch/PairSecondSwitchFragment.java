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
public class PairSecondSwitchFragment extends TPFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f19501o = "PairSecondSwitchFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private xk.a f19502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f19504i = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f19505k = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PairSecondSwitchFragment.this.f19503g != null) {
                PairSecondSwitchFragment.this.f19503g.a(null);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PairSecondSwitchFragment.this.getActivity() != null) {
                PairSecondSwitchFragment.this.getActivity().onBackPressed();
            }
        }
    }

    public static PairSecondSwitchFragment ud() {
        Bundle bundle = new Bundle();
        PairSecondSwitchFragment pairSecondSwitchFragment = new PairSecondSwitchFragment();
        pairSecondSwitchFragment.setArguments(bundle);
        return pairSecondSwitchFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_animation_full_bleed_button_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19502f = new xk.a(view);
        this.f19502f.d(new b.C0802b().f0(getString(p.smart_tws_pair_your_switch_title)).c0(getString(p.smart_tws_pair_your_switch_detail)).F("lottie/settingsetup/threewayswitch/pair_your_switches.json").V(getString(p.button_next)).T(this.f19504i).S(h.ic_arrow_back).R(this.f19505k).E());
    }

    public void yd(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19503g = aVar;
    }
}
