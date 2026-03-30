package com.tplink.iot.view.ipcamera.onboardingv2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libtapocameranetwork.bean.DeviceModel;
import com.tplink.libtdp.bean.TDPCameraDevice;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraTapoCareIntroduceNewFragment extends CameraTapoCareIntroduceCommonFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraOnBoardingViewModel f51971e;

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    @NonNull
    protected ze0.q<Pair<DeviceCloudProductV2, List<OrderInfo>>> Rc() {
        return this.f51971e.H0();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected TDPCameraDevice Tc() {
        return this.f51971e.R0();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    @NonNull
    protected DeviceModel Uc() {
        return this.f51971e.T0();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    @NonNull
    protected String Vc() {
        return this.f51971e.R0() != null ? this.f51971e.R0().getDeviceId() : "";
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    @NonNull
    protected String Wc() {
        return this.f51971e.W0().getDeviceType();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected Pair<DeviceCloudProductV2, List<OrderInfo>> cd() {
        return this.f51971e.m1();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment
    protected void gd() {
        if (!vv.c.R(this.f51971e.T0())) {
            this.f52036c.Od("CameraSdHintFragment.TAG", null);
        } else if (!this.f51971e.E1() || this.f51971e.z1()) {
            rd();
        } else {
            this.f52036c.Od("CameraAutoUpdateHintFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.common.CameraTapoCareIntroduceCommonFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f51971e = (CameraOnBoardingViewModel) new ViewModelProvider(requireActivity()).get(CameraOnBoardingViewModel.class);
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    protected void rd() {
        if (getActivity() != null) {
            startActivity(new Intent(getActivity(), (Class<?>) MainActivity.class));
        }
    }
}
