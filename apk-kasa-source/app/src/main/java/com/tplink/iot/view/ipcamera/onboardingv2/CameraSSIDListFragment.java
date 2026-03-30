package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.databinding.FragmentCameraV2SsidListBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.CameraSSIDAdapter;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSSIDListViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSSIDListFragment extends OnBoardingFragment<FragmentCameraV2SsidListBinding, CameraSSIDListViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraSSIDAdapter f51961e;

    private void cd() {
        this.f51961e = new CameraSSIDAdapter(new CameraSSIDAdapter.a() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.b1
            @Override // com.tplink.iot.view.ipcamera.onboardingv2.CameraSSIDAdapter.a
            public final void a(String str) {
                this.f52028a.gd(str);
            }
        });
        ((FragmentCameraV2SsidListBinding) this.f52014a).f32281c.setLayoutManager(new LinearLayoutManager(getActivity()));
        ((FragmentCameraV2SsidListBinding) this.f52014a).f32281c.setAdapter(this.f51961e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(String str) {
        com.tplink.iot.Utils.q0.a(str, null, null);
        this.f52017d.j3(str);
        this.f52016c.Od("CameraConnectingFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraSSIDListViewModel Tc() {
        return (CameraSSIDListViewModel) ViewModelProviders.of(this).get(CameraSSIDListViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_ssid_list;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.identify_tv) {
            return;
        }
        this.f52016c.Od("CameraIdentifyFragment.TAG", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        cd();
        ((FragmentCameraV2SsidListBinding) this.f52014a).f32282d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52024a.jd(view2);
            }
        });
    }
}
