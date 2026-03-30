package com.tplink.iot.view.ipcamera.onboardingv2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraV2CheckStatusBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CheckStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCheckStatusFragment extends OnBoardingFragment<FragmentCameraV2CheckStatusBinding, CheckStatusViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BroadcastReceiver f51887e;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                if ("android.net.wifi.SCAN_RESULTS".equals(intent.getAction())) {
                    CameraCheckStatusFragment.this.rd();
                }
            } catch (Exception e11) {
                qb0.a.f("OnBoardingActivity", "Exception: " + e11.toString());
            }
        }
    }

    private void gd() {
        ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31897a.setImageResource(vv.c.f(this.f52017d.T0()));
        Drawable drawable = ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31897a.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).start();
        }
    }

    private void jd() {
        this.f51887e = new a();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
        if (getActivity() != null) {
            k10.a.a(getActivity(), this.f51887e, intentFilter);
        }
    }

    private void kd() {
        DeviceModel deviceModelT0 = this.f52017d.T0();
        ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31901e.setText(vv.c.g(deviceModelT0));
        ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31898b.setText(vv.c.e(deviceModelT0));
        if (DeviceModel.CAMERA_C310.equals(deviceModelT0) || DeviceModel.CAMERA_TC65.equals(deviceModelT0)) {
            ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31904i.setText(R.string.camera_onboarding_check_status_unplug_router_note);
        } else {
            ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31904i.setText(R.string.quicksetup_keep_phone_close_device);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd() {
        this.f52016c.Od("CameraResetFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rd() {
        if (((FragmentCameraV2CheckStatusBinding) this.f52014a).f31900d.d()) {
            ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31900d.h();
            this.f52017d.f58966k.clear();
            this.f52017d.f58966k.addAll(((CheckStatusViewModel) this.f52015b).o(wc0.i.k().m().getScanResults()));
            if (((CheckStatusViewModel) this.f52015b).f59037a.get() <= 0) {
                this.f52016c.Od("CameraInstructionFragment.TAG", null);
                return;
            }
            if (((CheckStatusViewModel) this.f52015b).f59037a.get() != 1) {
                this.f52016c.Od("CameraSSIDListFragment.TAG", null);
                return;
            }
            CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
            cameraOnBoardingViewModel.j3(cameraOnBoardingViewModel.f58966k.get(0).SSID);
            com.tplink.iot.Utils.q0.a(this.f52017d.l1(), null, null);
            this.f52016c.Od("CameraConnectingFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] */
    public CheckStatusViewModel Tc() {
        return (CheckStatusViewModel) ViewModelProviders.of(this).get(CheckStatusViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_check_status;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.quicksetup_introduce_commmon_next) {
            return;
        }
        boolean zC = r10.d.H0().c("has_refused_location_permission", false);
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(getActivity())) {
            this.f52017d.e3(true);
            uo.g.j();
            this.f52017d.r1();
            wc0.i.k().s();
            return;
        }
        uo.g.i();
        if (zC) {
            this.f52017d.e3(false);
            this.f52016c.Od("CameraInstructionFragment.TAG", null);
        } else {
            ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31900d.h();
            this.f52016c.Od("CameraLocationPermissionFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        jd();
        return viewOnCreateView;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getActivity() == null || this.f51887e == null) {
            return;
        }
        getActivity().unregisterReceiver(this.f51887e);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        gd();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Drawable drawable = ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31897a.getDrawable();
        if (drawable instanceof AnimationDrawable) {
            ((AnimationDrawable) drawable).stop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.iot.Utils.w0.o(((FragmentCameraV2CheckStatusBinding) this.f52014a).f31903g, getString(vv.c.d(this.f52017d.T0())), ContextCompat.getColor(requireActivity(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.c
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f52030a.pd();
            }
        });
        ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31902f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52041a.qd(view2);
            }
        });
        this.f52017d.Q2();
        if (DeviceModel.CAMERA_C720 == this.f52017d.T0()) {
            ((FragmentCameraV2CheckStatusBinding) this.f52014a).f31900d.setText(requireContext().getString(R.string.led_already_red_and_green));
        }
        kd();
    }
}
