package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraConnectTypeBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectTypeViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectTypeFragment extends OnBoardingFragment<FragmentCameraConnectTypeBinding, CameraConnectTypeViewModel> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    private void cd(boolean z11) {
        this.f52017d.f58971p.set(z11);
        this.f52017d.f58982s4 = z11;
        ((CameraConnectTypeViewModel) this.f52015b).f58949a.set(z11);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraConnectTypeViewModel Tc() {
        return (CameraConnectTypeViewModel) ViewModelProviders.of(this).get(CameraConnectTypeViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_connect_type;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.quicksetup_introduce_commmon_next /* 2131367259 */:
                if (!((CameraConnectTypeViewModel) this.f52015b).f58949a.get()) {
                    ((FragmentCameraConnectTypeBinding) this.f52014a).f31623d.h();
                    this.f52016c.Od("CameraCheckStatusFragment.TAG", null);
                } else {
                    ((FragmentCameraConnectTypeBinding) this.f52014a).f31623d.h();
                    this.f52016c.Od("CameraConnectRouterFragment.TAG", null);
                }
                break;
            case R.id.type_wired /* 2131370295 */:
                cd(true);
                break;
            case R.id.type_wireless /* 2131370296 */:
                cd(false);
                break;
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraConnectTypeBinding) this.f52014a).f31625f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52091a.Zc(view2);
            }
        });
        cd(this.f52017d.f58982s4);
    }
}
