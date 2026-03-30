package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2IdentifyBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraIdentifyViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraIdentifyFragment extends OnBoardingFragment<FragmentCameraV2IdentifyBinding, CameraIdentifyViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraIdentifyViewModel Tc() {
        return (CameraIdentifyViewModel) ViewModelProviders.of(this).get(CameraIdentifyViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_identify;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraV2IdentifyBinding) this.f52014a).f31982a.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52048a.Zc(view2);
            }
        });
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
