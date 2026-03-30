package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tplink.iot.databinding.FragmentCameraV2LocationSetBinding;
import com.tplink.iot.view.ipcamera.setting.LocationSettingAdapter;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraLocationSetViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.bean.CameraAvatarInfo;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraSetLocationFragment extends OnBoardingFragment<FragmentCameraV2LocationSetBinding, CameraLocationSetViewModel> implements LocationSettingAdapter.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LocationSettingAdapter f51968e;

    class a implements Observer<p20.a<Boolean>> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable p20.a<Boolean> aVar) {
            Boolean boolA = aVar.a();
            if (boolA != null && boolA.booleanValue() && CameraSetLocationFragment.this.isAdded()) {
                com.tplink.libbaseui.base.utils.f0.E(CameraSetLocationFragment.this.getActivity(), CameraSetLocationFragment.this.getString(R.string.onboarding_new_ipc_network_unstable), 5000L);
            }
        }
    }

    private void Yc() {
        com.tplink.libbaseui.base.utils.f0.w(getActivity());
        this.f52017d.D0();
    }

    private void cd() {
        LocationSettingAdapter locationSettingAdapter = new LocationSettingAdapter(getActivity(), this.f52017d.F1());
        this.f51968e = locationSettingAdapter;
        locationSettingAdapter.v(this);
        ((FragmentCameraV2LocationSetBinding) this.f52014a).f32099d.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        ((FragmentCameraV2LocationSetBinding) this.f52014a).f32099d.setAdapter(this.f51968e);
        this.f51968e.x(this.f52017d.f58963i.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraLocationSetViewModel Tc() {
        return (CameraLocationSetViewModel) ViewModelProviders.of(this).get(CameraLocationSetViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.setting.LocationSettingAdapter.b
    public void c(View view, int i11) {
        if (this.f51968e.r(i11)) {
            return;
        }
        ((FragmentCameraV2LocationSetBinding) this.f52014a).f32102g.setEnabled(true);
        this.f51968e.x(i11);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_location_set;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.continue_tv) {
            CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
            cameraOnBoardingViewModel.R2(cameraOnBoardingViewModel.f58958c.get(), this.f52017d.N0());
            if (this.f52017d.w1()) {
                Yc();
                return;
            } else {
                Pc();
                return;
            }
        }
        if (id2 != R.id.next_btn) {
            return;
        }
        int iP = this.f51968e.p();
        CameraAvatarInfo cameraAvatarInfo = new CameraAvatarInfo();
        Boolean bool = Boolean.TRUE;
        cameraAvatarInfo.setAvatarDefault(bool);
        cameraAvatarInfo.setAvatarName(this.f51968e.n(iP));
        cameraAvatarInfo.setAvatarNameModified(bool);
        this.f52017d.X2(cameraAvatarInfo);
        this.f52016c.Od("CameraSaveSettingFragment.TAG", null);
        this.f52017d.i3(cameraAvatarInfo.getAvatarName());
        uo.g.w(this.f52017d.R0(), this.f52017d.P0(), this.f52017d.k1(), this.f52017d.f58958c.get());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.f52017d.j1().observe(this, new a());
        this.f52017d.g1().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.h1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52057a.Uc((p20.a) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        cd();
        ((FragmentCameraV2LocationSetBinding) this.f52014a).f32103i.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52054a.gd(view2);
            }
        });
        if (this.f52017d.F1()) {
            ((FragmentCameraV2LocationSetBinding) this.f52014a).f32101f.setText(R.string.quicksetup_device_select_icon);
            ((FragmentCameraV2LocationSetBinding) this.f52014a).f32100e.setVisibility(8);
        }
    }
}
