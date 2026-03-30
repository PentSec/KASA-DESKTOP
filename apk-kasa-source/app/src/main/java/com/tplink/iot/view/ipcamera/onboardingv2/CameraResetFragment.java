package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2ResetBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.ResetCameraViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraResetFragment extends OnBoardingFragment<FragmentCameraV2ResetBinding, ResetCameraViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public ResetCameraViewModel Tc() {
        return (ResetCameraViewModel) ViewModelProviders.of(this).get(ResetCameraViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_reset;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraConnectRouterFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraCheckStatusFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraV2ResetBinding) this.f52014a).f32198f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52117a.Zc(view2);
            }
        });
        ((FragmentCameraV2ResetBinding) this.f52014a).f32194b.setImageResource(vv.c.t(this.f52017d.T0()));
        if (this.f52017d.f58971p.get()) {
            ((FragmentCameraV2ResetBinding) this.f52014a).f32204q.setText(R.string.camera_onboarding_reset_tapo);
            ((FragmentCameraV2ResetBinding) this.f52014a).f32197e.setVisibility(0);
            ((FragmentCameraV2ResetBinding) this.f52014a).f32197e.setText(vv.c.A(this.f52017d.T0()));
            ((FragmentCameraV2ResetBinding) this.f52014a).f32196d.setVisibility(8);
        } else {
            ((FragmentCameraV2ResetBinding) this.f52014a).f32204q.setText(R.string.camera_onboarding_reset_tapo);
            ((FragmentCameraV2ResetBinding) this.f52014a).f32197e.setVisibility(8);
            ((FragmentCameraV2ResetBinding) this.f52014a).f32196d.setVisibility(0);
            if (DeviceModel.CAMERA_C100 == this.f52017d.T0() || DeviceModel.CAMERA_C200 == this.f52017d.T0()) {
                ((FragmentCameraV2ResetBinding) this.f52014a).f32196d.setVisibility(8);
                ((FragmentCameraV2ResetBinding) this.f52014a).f32197e.setVisibility(0);
            } else {
                ((FragmentCameraV2ResetBinding) this.f52014a).f32202o.setContent(getString(R.string.led_if_the_led_is_blinking, getString(R.string.led_amber)));
                ((FragmentCameraV2ResetBinding) this.f52014a).f32200i.setText(getString(R.string.ffs_preset_reset_button_once_to_exit_fss_and_led_blink, getString(vv.c.u(this.f52017d.T0()))));
            }
            ((FragmentCameraV2ResetBinding) this.f52014a).f32203p.setContent(getString(R.string.led_if_the_led_is_not_blinking, getString(R.string.led_amber)));
            ((FragmentCameraV2ResetBinding) this.f52014a).f32201k.setText(vv.c.A(this.f52017d.T0()));
        }
        if (this.f52017d.f58971p.get()) {
            this.f52016c.f8("CameraConnectRouterFragment.TAG");
        } else {
            this.f52016c.f8("CameraCheckStatusFragment.TAG");
        }
    }
}
