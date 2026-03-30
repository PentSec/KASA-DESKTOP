package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2PairingFailedBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.PairingFailedViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraPairingFailedFragment extends OnBoardingFragment<FragmentCameraV2PairingFailedBinding, PairingFailedViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(View view) {
        this.f52017d.m3(20001);
    }

    private void cd() {
        ((FragmentCameraV2PairingFailedBinding) this.f52014a).f32169d.setContent(getString(vv.c.q(this.f52017d.T0(), this.f52017d.Y0()), this.f52017d.f58954a.get()));
        ((FragmentCameraV2PairingFailedBinding) this.f52014a).f32170e.setContent(getString(vv.c.s(this.f52017d.T0(), this.f52017d.Y0(), this.f52017d.f58979r.get())));
        ((FragmentCameraV2PairingFailedBinding) this.f52014a).f32171f.setContent(getString(vv.c.r(this.f52017d.T0(), this.f52017d.Y0())));
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public PairingFailedViewModel Tc() {
        return (PairingFailedViewModel) ViewModelProviders.of(this).get(PairingFailedViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_pairing_failed;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        this.f52016c.Od("CameraSearchAfterSetupFragment.TAG", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        com.tplink.iot.view.quicksetup.base.j.k0(getActivity(), ((FragmentCameraV2PairingFailedBinding) this.f52014a).f32173i, this.f52017d.T0(), this.f52017d.R0());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        cd();
        ((FragmentCameraV2PairingFailedBinding) this.f52014a).f32172g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52114a.Zc(view2);
            }
        });
    }
}
