package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2SdHintBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSdHintViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSdHintFragment extends OnBoardingFragment<FragmentCameraV2SdHintBinding, CameraSdHintViewModel> {
    private void Wc() {
        if (!this.f52017d.E1() || this.f52017d.z1()) {
            Rc();
        } else {
            this.f52016c.Od("CameraAutoUpdateHintFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraSdHintViewModel Tc() {
        return (CameraSdHintViewModel) ViewModelProviders.of(this).get(CameraSdHintViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_sd_hint;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        Wc();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        ((FragmentCameraV2SdHintBinding) this.f52014a).f32253b.setImageResource(vv.c.w(this.f52017d.T0()));
        ((FragmentCameraV2SdHintBinding) this.f52014a).f32255d.setContent(String.format(getString(R.string.camera_onboarding_sd_hint1), Integer.valueOf(vv.c.v(this.f52017d.T0()))));
    }
}
