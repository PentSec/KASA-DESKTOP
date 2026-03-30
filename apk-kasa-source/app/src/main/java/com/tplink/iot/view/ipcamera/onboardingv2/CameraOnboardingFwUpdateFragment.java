package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentCameraOnboardingFwUpdateBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnboardingFwUpdateViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;

/* JADX INFO: loaded from: classes5.dex */
public class CameraOnboardingFwUpdateFragment extends OnBoardingFragment<FragmentCameraOnboardingFwUpdateBinding, CameraOnboardingFwUpdateViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public void cd(@Nullable p20.a<Boolean> aVar) {
        Boolean boolA = aVar != null ? aVar.a() : null;
        if (boolA == null) {
            return;
        }
        if (org.apache.commons.lang.b.d(boolA)) {
            Pc();
        } else {
            TSnackbar.z(TSnackbar.t(this), R.string.firmware_update_fail, -1).O();
        }
    }

    private void gd() {
        ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31784b.setText(this.f52017d.f58958c.get());
        ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31790i.setText(this.f52017d.f58980r4);
        LatestFirmwareInfo latestFirmwareInfoF1 = this.f52017d.f1();
        if (latestFirmwareInfoF1 != null) {
            ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31789g.setText(latestFirmwareInfoF1.getVersion());
            ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31788f.setText(latestFirmwareInfoF1.getRelease_log());
        }
    }

    private void jd() {
        ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31787e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f52092a.kd(view);
            }
        });
        ((FragmentCameraOnboardingFwUpdateBinding) this.f52014a).f31785c.setText(this.f52017d.w1() ? R.string.camera_hub_firmware_update_tip : R.string.firmware_update_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(View view) {
        this.f52017d.m3(20001);
    }

    private void pd() {
        this.f52017d.q3();
    }

    private void qd() {
        this.f52017d.f58956b1.observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52095a.cd((p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraOnboardingFwUpdateViewModel Tc() {
        return (CameraOnboardingFwUpdateViewModel) new ViewModelProvider(this).get(CameraOnboardingFwUpdateViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_onboarding_fw_update;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btn_firmware_update) {
            pd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        jd();
        gd();
        qd();
    }
}
