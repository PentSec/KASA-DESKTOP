package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2SaveSettingBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSaveSettingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSaveSettingFragment extends OnBoardingFragment<FragmentCameraV2SaveSettingBinding, CameraSaveSettingViewModel> {
    private void Yc() {
        ((FragmentCameraV2SaveSettingBinding) this.f52014a).f32242d.f();
    }

    private void Zc() {
        com.tplink.libbaseui.base.utils.f0.y(getActivity(), getString(R.string.firmware_checking));
        this.f52017d.D0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        this.f52017d.r3();
        if (bool.booleanValue()) {
            this.f52017d.Z0().removeObservers(this);
            if (this.f52017d.w1()) {
                Zc();
                return;
            } else {
                Pc();
                return;
            }
        }
        uo.g.l(this.f52017d.R0(), this.f52017d.P0(), this.f52017d.k1(), this.f52017d.f58958c.get());
        this.f52017d.j1().postValue(new p20.a<>(Boolean.TRUE));
        ObservableInt observableInt = this.f52017d.f58962g;
        observableInt.set(observableInt.get() + 1);
        this.f52017d.L0();
        if (this.f52017d.w1()) {
            this.f52016c.Od("CameraHubSetAvatarFragment", null);
        } else {
            this.f52016c.Od("CameraSetLocationFragment.TAG", null);
        }
    }

    private void initView() {
        if (isAdded()) {
            ((CameraSaveSettingViewModel) this.f52015b).f59009a.set(getString(R.string.oboarding_new_ipc_configuring));
        }
        ((FragmentCameraV2SaveSettingBinding) this.f52014a).f32242d.e();
    }

    private void jd(String str, String str2) {
        ((CameraSaveSettingViewModel) this.f52015b).q(str, str2);
    }

    private void kd() {
        ((FragmentCameraV2SaveSettingBinding) this.f52014a).f32241c.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] */
    public CameraSaveSettingViewModel Tc() {
        return (CameraSaveSettingViewModel) ViewModelProviders.of(this).get(CameraSaveSettingViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_save_setting;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Yc();
        com.tplink.libbaseui.base.utils.f0.j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f52017d.c3();
        this.f52017d.Z0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.c1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52032a.gd((p20.a) obj);
            }
        });
        this.f52017d.g1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.d1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52043a.Uc((p20.a) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView();
        kd();
        this.f52016c.Le();
        if (this.f52017d.f58981s.get()) {
            return;
        }
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
        jd(cameraOnBoardingViewModel.f58980r4, cameraOnBoardingViewModel.R0() != null ? this.f52017d.R0().getDeviceId() : null);
        this.f52017d.f58981s.set(true);
    }
}
