package com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch;

import android.animation.Animator;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.airbnb.lottie.e;
import com.airbnb.lottie.o;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CheckWifiLightFragment extends TPFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f19481r = "CheckWifiLightFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private xk.a f19482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19483g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private KasaLottieAnimationView f19484i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f19485k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f19486o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f19487p = new c();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f19488q = new d();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CheckWifiLightFragment.this.f19484i.q();
            CheckWifiLightFragment.this.f19484i.setVisibility(0);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CheckWifiLightFragment.this.f19483g != null) {
                CheckWifiLightFragment.this.f19483g.a(null);
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CheckWifiLightFragment.this.getActivity() != null) {
                CheckWifiLightFragment.this.getActivity().onBackPressed();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FragmentManager fragmentManager = CheckWifiLightFragment.this.getFragmentManager();
            ResetSwitchFragment resetSwitchFragmentTc = ResetSwitchFragment.Tc();
            resetSwitchFragmentTc.Uc(CheckWifiLightFragment.this.f19483g);
            resetSwitchFragmentTc.show(fragmentManager, ResetSwitchFragment.f19508e);
        }
    }

    private class e implements Animator.AnimatorListener {

        class a implements o {
            a() {
            }

            @Override // com.airbnb.lottie.o
            public void a(@Nullable com.airbnb.lottie.e eVar) {
                if (eVar == null) {
                    return;
                }
                CheckWifiLightFragment.this.f19484i.setComposition(eVar);
                CheckWifiLightFragment.this.f19484i.o(true);
                CheckWifiLightFragment.this.f19484i.q();
            }
        }

        private e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (CheckWifiLightFragment.this.getActivity() == null) {
                return;
            }
            e.b.a(CheckWifiLightFragment.this.getActivity(), "lottie/installguide/smartswitch/threeway/install_guide_wifi_led_blinking.json", new a());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (CheckWifiLightFragment.this.getUserVisibleHint()) {
                return;
            }
            CheckWifiLightFragment.this.f19484i.h();
            CheckWifiLightFragment.this.f19484i.clearAnimation();
            CheckWifiLightFragment.this.f19484i.s(CheckWifiLightFragment.this.f19485k);
        }

        /* synthetic */ e(CheckWifiLightFragment checkWifiLightFragment, a aVar) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static CheckWifiLightFragment Ad() {
        Bundle bundle = new Bundle();
        CheckWifiLightFragment checkWifiLightFragment = new CheckWifiLightFragment();
        checkWifiLightFragment.setArguments(bundle);
        return checkWifiLightFragment;
    }

    public void Cd(com.tplink.hellotp.features.onboarding.settingsetup.a aVar) {
        this.f19483g = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19482f = new xk.a(view);
        this.f19482f.d(new b.C0802b().f0(getString(p.smart_switch_qig_check_wifi_light_title)).c0(getString(p.device_wifi_light_blinking, getString(p.smart_switch))).V(getString(p.button_orange_and_green)).T(this.f19486o).L(getString(p.button_i_need_help)).J(this.f19488q).S(h.ic_arrow_back).R(this.f19487p).E());
        this.f19484i = (KasaLottieAnimationView) view.findViewById(i.view_animation);
        this.f19485k = new e(this, null);
        this.f19484i.setAnimation("lottie/installguide/smartswitch/threeway/install_guide_check_wifi_led_light.json");
        this.f19484i.o(false);
        this.f19484i.d(this.f19485k);
        new Handler().postDelayed(new a(), 100L);
    }
}
