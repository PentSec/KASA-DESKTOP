package com.tplink.iot.view.ipcamera.onboardingv2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2CompleteBinding;
import com.tplink.iot.view.quicksetup.camera.installguide.CameraInstallGuideActivity;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraCompleteViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCompleteFragment extends OnBoardingFragment<FragmentCameraV2CompleteBinding, CameraCompleteViewModel> {
    @SuppressLint({"CheckResult"})
    private void cd() {
        if (!this.f52017d.o3()) {
            this.f52016c.Od("CameraTapoCareIntroduceNewFragment.TAG", null);
            return;
        }
        if (this.f52017d.w1()) {
            Rc();
            return;
        }
        if (!vv.c.R(this.f52017d.T0())) {
            this.f52016c.Od("CameraSdHintFragment.TAG", null);
        } else if (!this.f52017d.E1() || this.f52017d.z1()) {
            Rc();
        } else {
            this.f52016c.Od("CameraAutoUpdateHintFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void pd(Throwable th2) throws Exception {
        qb0.a.d("CameraCompleteFragment.TAG", "checkTrialResult error=" + th2.getMessage());
    }

    private void qd() {
        uo.g.a(this.f52017d.R0(), this.f52017d.P0());
    }

    private void rd() {
        uo.g.n(this.f52017d.R0(), this.f52017d.S0(), this.f52017d.f58958c.get(), this.f52017d.f58971p.get(), this.f52017d.f58977q.get());
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraCompleteViewModel Tc() {
        return (CameraCompleteViewModel) ViewModelProviders.of(this).get(CameraCompleteViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_done) {
            cd();
        } else if (id2 == R.id.btn_install_guide && this.f52017d.V0() != null) {
            CameraInstallGuideActivity.rh(requireContext(), this.f52017d.V0(), true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    @SuppressLint({"CheckResult"})
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.libbaseui.base.utils.f0.y(getActivity(), getString(R.string.common_waiting));
        this.f52016c.Le();
        ((FragmentCameraV2CompleteBinding) this.f52014a).f31916c.setImageResource(vv.c.a(this.f52017d.T0()));
        rd();
        qd();
        ((FragmentCameraV2CompleteBinding) this.f52014a).f31915b.setVisibility(Tc().o(this.f52017d.T0()));
        ((FragmentCameraV2CompleteBinding) this.f52014a).f31915b.getPaint().setFlags(8);
        this.f52017d.G0();
        this.f52017d.H0().H(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.e
            @Override // df0.g
            public final void accept(Object obj) {
                qb0.a.d("CameraCompleteFragment.TAG", "checkTrialResult doOnSubscribe");
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.f
            @Override // df0.g
            public final void accept(Object obj) {
                qb0.a.d("CameraCompleteFragment.TAG", "checkTrialResult success=ok");
            }
        }).E(new df0.g() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                CameraCompleteFragment.pd((Throwable) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.h
            @Override // df0.a
            public final void run() {
                com.tplink.libbaseui.base.utils.f0.j();
            }
        }).L0();
    }
}
