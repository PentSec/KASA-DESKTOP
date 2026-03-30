package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraV2InstructionBinding;
import com.tplink.iot.view.ipcamera.base.AutoRefreshTimer;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraInstructionViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraInstructionFragment extends OnBoardingFragment<FragmentCameraV2InstructionBinding, CameraInstructionViewModel> implements AutoRefreshTimer.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AutoRefreshTimer f51928e;

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            CameraInstructionFragment.this.rd();
        }
    }

    private void gd() {
        if (this.f52017d.q1()) {
            AutoRefreshTimer autoRefreshTimer = new AutoRefreshTimer(0L, 2000L, this);
            this.f51928e = autoRefreshTimer;
            autoRefreshTimer.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd() {
        this.f52016c.Od("CameraConnectingFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(String str) {
        this.f52017d.j3(str);
        this.f52016c.Od("CameraConnectingFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rd() {
        if (!this.f52017d.q1()) {
            this.f52016c.Od("CameraConnectingFragment.TAG", null);
        }
        String strL = wc0.i.k().l();
        if (TextUtils.isEmpty(((CameraInstructionViewModel) this.f52015b).o())) {
            sd(strL);
        }
    }

    private void sd(final String str) {
        if (isAdded()) {
            UniversalDialog universalDialogM = new UniversalDialog.a().r(getString(R.string.camera_onboarding_confirm_ssid, vv.c.l(this.f52017d.T0()))).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.l0
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52069a.qd(str);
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
            String strO = ((CameraInstructionViewModel) this.f52015b).o();
            if (TextUtils.isEmpty(strO) || getActivity() == null || !vv.e.a(getActivity())) {
                return;
            }
            this.f52017d.j3(strO);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.j0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f52062a.pd();
                    }
                });
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_instruction;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: jd, reason: merged with bridge method [inline-methods] */
    public CameraInstructionViewModel Tc() {
        return (CameraInstructionViewModel) ViewModelProviders.of(this).get(CameraInstructionViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.f8("CameraCheckStatusFragment.TAG");
        ((FragmentCameraV2InstructionBinding) this.f52014a).f32047c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52066a.kd(view2);
            }
        });
        com.tplink.iot.Utils.w0.o(((FragmentCameraV2InstructionBinding) this.f52014a).f32048d, getString(R.string.quicksetup_already_connected), ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new a());
        DeviceModel deviceModelT0 = this.f52017d.T0();
        ((FragmentCameraV2InstructionBinding) this.f52014a).f32049e.setText(getString(R.string.qs_connect_device_network_content_common, vv.c.l(deviceModelT0)));
        ((FragmentCameraV2InstructionBinding) this.f52014a).f32045a.setImageResource(vv.c.k(deviceModelT0));
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
