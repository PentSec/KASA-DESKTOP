package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraWiredSetWirelessFailedBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredSetWirelessFailedViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWiredSetWirelessFailedFragment extends OnBoardingFragment<FragmentCameraWiredSetWirelessFailedBinding, CameraWiredSetWirelessFailedViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(View view) {
        this.f52017d.m3(20001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd() {
        this.f52016c.Od("CameraSdHintFragment.TAG", null);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraWiredSetWirelessFailedViewModel Tc() {
        return (CameraWiredSetWirelessFailedViewModel) ViewModelProviders.of(this).get(CameraWiredSetWirelessFailedViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_wired_set_wireless_failed;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        this.f52016c.Od("CameraWiredConnectApFragment.TAG", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        ((FragmentCameraWiredSetWirelessFailedBinding) this.f52014a).f32401f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52044a.cd(view2);
            }
        });
        com.tplink.iot.Utils.w0.o(((FragmentCameraWiredSetWirelessFailedBinding) this.f52014a).f32402g, getString(R.string.camera_onboarding_wired_skip_wireless), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.e2
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f52047a.gd();
            }
        });
    }
}
