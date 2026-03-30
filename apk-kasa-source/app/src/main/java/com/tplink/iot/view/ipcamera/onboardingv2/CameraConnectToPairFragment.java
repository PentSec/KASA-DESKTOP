package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraV2ConnectToPairBinding;
import com.tplink.iot.view.ipcamera.base.AutoRefreshTimer;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectToPairViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectToPairFragment extends OnBoardingFragment<FragmentCameraV2ConnectToPairBinding, CameraConnectToPairViewModel> implements AutoRefreshTimer.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AutoRefreshTimer f51898e;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            CameraConnectToPairFragment.this.rd();
        }
    }

    private void gd() {
        if (this.f52017d.q1()) {
            AutoRefreshTimer autoRefreshTimer = new AutoRefreshTimer(0L, 2000L, this);
            this.f51898e = autoRefreshTimer;
            autoRefreshTimer.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() {
        this.f52016c.Od("CameraSearchAfterSetupFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd() {
        this.f52016c.Od("CameraSearchAfterSetupFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd() {
        uo.g.P(this.f52017d.R0());
        requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f52088a.pd();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rd() {
        if (!this.f52017d.q1()) {
            uo.g.z(this.f52017d.R0());
            this.f52016c.Od("CameraSearchAfterSetupFragment.TAG", null);
        }
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
        if (cameraOnBoardingViewModel.x1(cameraOnBoardingViewModel.f58954a.get())) {
            return;
        }
        sd(this.f52017d.f58954a.get());
    }

    private void sd(String str) {
        if (isAdded()) {
            UniversalDialog universalDialogM = new UniversalDialog.a().r(getString(R.string.camera_onboarding_confirm_ssid, str)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.p
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52082a.qd();
                }
            }).m();
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(universalDialogM, "");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.base.AutoRefreshTimer.a
    public void X() {
        if (this.f52017d.q1()) {
            CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
            if (cameraOnBoardingViewModel.x1(cameraOnBoardingViewModel.f58954a.get())) {
                requireActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f52085a.kd();
                    }
                });
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_connect_to_pair;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: jd, reason: merged with bridge method [inline-methods] */
    public CameraConnectToPairViewModel Tc() {
        return (CameraConnectToPairViewModel) ViewModelProviders.of(this).get(CameraConnectToPairViewModel.class);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_back && isAdded()) {
            this.f52017d.m3(20001);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        String str = this.f52017d.f58954a.get();
        TextView textView = ((FragmentCameraV2ConnectToPairBinding) this.f52014a).f31957e;
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        textView.setText(getString(R.string.quicksetup_settings_and_connect, objArr));
        com.tplink.iot.Utils.w0.o(((FragmentCameraV2ConnectToPairBinding) this.f52014a).f31956d, getString(R.string.quicksetup_already_connected), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new a());
    }
}
