package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2RescanWifiBinding;
import com.tplink.iot.view.ipcamera.base.AutoRefreshTimer;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraRescanWifiViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraRescanWifiFragment extends OnBoardingFragment<FragmentCameraV2RescanWifiBinding, CameraRescanWifiViewModel> implements AutoRefreshTimer.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AutoRefreshTimer f51951e;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA == null) {
                return;
            }
            if (boolA.booleanValue()) {
                uo.g.S(CameraRescanWifiFragment.this.f52017d.R0());
            } else {
                uo.g.R(CameraRescanWifiFragment.this.f52017d.R0());
            }
            CameraRescanWifiFragment.this.f52016c.Od("CameraWifiListFragment.TAG", null);
        }
    }

    private void Wc() {
        if (this.f52017d.q1()) {
            AutoRefreshTimer autoRefreshTimer = new AutoRefreshTimer(0L, 3000L, this);
            this.f51951e = autoRefreshTimer;
            autoRefreshTimer.a(this);
        }
    }

    private void Zc() {
        ((FragmentCameraV2RescanWifiBinding) this.f52014a).f32184c.setImageResource(vv.c.i(this.f52017d.T0()));
    }

    private void cd() {
        com.tplink.iot.Utils.q0.b(this.f52017d.l1(), null, null);
    }

    @Override // com.tplink.iot.view.ipcamera.base.AutoRefreshTimer.a
    public void X() {
        if (this.f52017d.q1()) {
            CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
            if (cameraOnBoardingViewModel.x1(cameraOnBoardingViewModel.l1())) {
                return;
            }
            cd();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraRescanWifiViewModel Tc() {
        return (CameraRescanWifiViewModel) ViewModelProviders.of(this).get(CameraRescanWifiViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_rescan_wifi;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Wc();
        this.f52017d.S2();
        if (!this.f52017d.y1()) {
            this.f52017d.O0();
        }
        ((FragmentCameraV2RescanWifiBinding) this.f52014a).f32185d.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ((FragmentCameraV2RescanWifiBinding) this.f52014a).f32185d.f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Zc();
        this.f52016c.Le();
        this.f52017d.e1().observe(this, new a());
    }
}
