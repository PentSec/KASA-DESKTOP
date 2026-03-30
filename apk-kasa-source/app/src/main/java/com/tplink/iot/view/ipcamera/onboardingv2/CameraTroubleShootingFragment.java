package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2TroubleShootingBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTroubleShootingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraTroubleShootingFragment extends OnBoardingFragment<FragmentCameraV2TroubleShootingBinding, CameraTroubleShootingViewModel> {
    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Wc, reason: merged with bridge method [inline-methods] */
    public CameraTroubleShootingViewModel Tc() {
        return (CameraTroubleShootingViewModel) ViewModelProviders.of(this).get(CameraTroubleShootingViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_trouble_shooting;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_bottom && getActivity() != null) {
            uo.g.m(this.f52017d.R0());
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((CameraTroubleShootingViewModel) this.f52015b).o(this.f52017d.T0());
    }
}
