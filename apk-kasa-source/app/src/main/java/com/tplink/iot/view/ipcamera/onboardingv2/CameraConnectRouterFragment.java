package com.tplink.iot.view.ipcamera.onboardingv2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCameraConnectRouterBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectRouterViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConnectRouterFragment extends OnBoardingFragment<FragmentCameraConnectRouterBinding, CameraConnectRouterViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV2 f51894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f51895f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraConnectRouterFragment.this.f51894e != null) {
                CameraConnectRouterFragment.this.f51894e.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.iot.view.quicksetup.base.wifi.d.g(CameraConnectRouterFragment.this.f51895f);
            if (CameraConnectRouterFragment.this.f51894e != null) {
                CameraConnectRouterFragment.this.f51894e.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() {
        this.f52016c.Od("CameraResetFragment.TAG", null);
    }

    private void pd() {
        ((FragmentCameraConnectRouterBinding) this.f52014a).f31603a.setImageResource(vv.c.h(this.f52017d.T0()));
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraConnectRouterViewModel Tc() {
        return (CameraConnectRouterViewModel) ViewModelProviders.of(this).get(CameraConnectRouterViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_connect_router;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f51895f = (Activity) context;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.quicksetup_introduce_commmon_next) {
            return;
        }
        boolean zC = r10.d.H0().c("has_refused_location_permission", false);
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(getActivity())) {
            uo.g.j();
            this.f52017d.r1();
            ((FragmentCameraConnectRouterBinding) this.f52014a).f31606d.g();
            this.f52016c.Od("CameraWiredConnectingFragment.TAG", null);
            return;
        }
        if (!zC) {
            ((FragmentCameraConnectRouterBinding) this.f52014a).f31606d.g();
            this.f52016c.Od("CameraLocationPermissionFragment.TAG", null);
            return;
        }
        uo.g.i();
        if (com.tplink.iot.view.quicksetup.base.wifi.d.f(this.f51895f)) {
            ((FragmentCameraConnectRouterBinding) this.f52014a).f31606d.g();
            this.f52016c.Od("CameraWiredConnectingFragment.TAG", null);
        } else {
            ((FragmentCameraConnectRouterBinding) this.f52014a).f31606d.g();
            qd();
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        pd();
        ((FragmentCameraConnectRouterBinding) this.f52014a).f31609g.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52075a.jd(view2);
            }
        });
        com.tplink.iot.Utils.w0.o(((FragmentCameraConnectRouterBinding) this.f52014a).f31610i, getString(R.string.camera_onboarding_led_not_solid_amber), ContextCompat.getColor(requireActivity(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.o
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f52079a.kd();
            }
        });
    }

    void qd() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f51894e;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this.f51895f).inflate(R.layout.layout_wifi_on_new, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new a());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new b());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this.f51895f);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f51894e = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }
}
