package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraV2CannotFindWifiBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraCannotWifiViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraCannotFindFragment extends OnBoardingFragment<FragmentCameraV2CannotFindWifiBinding, CameraCannotWifiViewModel> {

    class a implements w0.i {
        a() {
        }

        @Override // com.tplink.iot.Utils.w0.i
        public void d() {
            CameraCannotFindFragment.this.f52016c.Od("CameraManualInputPwdFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraCannotWifiViewModel Tc() {
        return (CameraCannotWifiViewModel) ViewModelProviders.of(this).get(CameraCannotWifiViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_cannot_find_wifi;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraV2CannotFindWifiBinding) this.f52014a).f31891c.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52026a.Zc(view2);
            }
        });
        com.tplink.iot.Utils.w0.h(getActivity(), ((FragmentCameraV2CannotFindWifiBinding) this.f52014a).f31892d, R.string.quicksetup_ap_can_not_find_wifi_name, getString(R.string.quicksetup_ap_other), new a());
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
