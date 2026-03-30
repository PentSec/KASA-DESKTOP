package com.tplink.iot.view.ipcamera.onboardingv2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2LocationPermissionBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraLocationPermissionViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraLocationPermissionFragment extends OnBoardingFragment<FragmentCameraV2LocationPermissionBinding, CameraLocationPermissionViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Activity f51930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPMaterialDialogV2 f51931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TPMaterialDialogV2 f51932g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.iot.view.quicksetup.base.k f51933i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TPMaterialDialogV2 f51934k;

    class a implements com.tplink.iot.view.quicksetup.base.wifi.a {
        a() {
        }

        @Override // com.tplink.iot.view.quicksetup.base.wifi.a
        public void a() {
            CameraLocationPermissionFragment.this.qd();
        }

        @Override // com.tplink.iot.view.quicksetup.base.wifi.a
        public void b() {
            CameraLocationPermissionFragment.this.kd();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraLocationPermissionFragment.this.f51932g != null) {
                CameraLocationPermissionFragment.this.f51932g.dismiss();
                CameraLocationPermissionFragment.this.qd();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraLocationPermissionFragment.this.f51932g != null) {
                CameraLocationPermissionFragment.this.f51932g.dismiss();
            }
            ((CameraLocationPermissionViewModel) CameraLocationPermissionFragment.this.f52015b).p(true);
            CameraLocationPermissionFragment.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraLocationPermissionFragment.this.f51934k != null) {
                CameraLocationPermissionFragment.this.f51934k.dismiss();
            }
            CameraLocationPermissionFragment.this.qd();
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.iot.view.quicksetup.base.wifi.d.g(CameraLocationPermissionFragment.this.f51930e);
            if (CameraLocationPermissionFragment.this.f51934k != null) {
                CameraLocationPermissionFragment.this.f51934k.dismiss();
            }
            CameraLocationPermissionFragment.this.rd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kd() {
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.c(this.f51930e)) {
            com.tplink.iot.view.quicksetup.base.wifi.b.d(this);
            return;
        }
        if (!com.tplink.iot.view.quicksetup.base.wifi.d.e(this.f51930e)) {
            sd();
        } else if (com.tplink.iot.view.quicksetup.base.wifi.d.f(this.f51930e)) {
            rd();
        } else {
            td();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void qd() {
        this.f52017d.e3(false);
        r10.d.H0().h("has_refused_location_permission", true);
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraConnectRouterFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraInstructionFragment.TAG", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rd() {
        this.f52017d.e3(true);
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraConnectRouterFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraCheckStatusFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_location_permission;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f51930e = (Activity) context;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            kd();
        } else {
            if (id2 != R.id.img_back) {
                return;
            }
            this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f51931f;
        if (tPMaterialDialogV2 != null) {
            tPMaterialDialogV2.dismiss();
            this.f51931f = null;
        }
        TPMaterialDialogV2 tPMaterialDialogV22 = this.f51932g;
        if (tPMaterialDialogV22 != null) {
            tPMaterialDialogV22.dismiss();
            this.f51932g = null;
        }
        this.f51933i.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        com.tplink.iot.view.quicksetup.base.wifi.b.a(i11, strArr, iArr, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (((CameraLocationPermissionViewModel) this.f52015b).o()) {
            if (com.tplink.iot.view.quicksetup.base.wifi.d.e(this.f51930e)) {
                kd();
            } else {
                qd();
            }
        }
        if (com.tplink.iot.view.quicksetup.base.wifi.d.a(this.f51930e)) {
            rd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f51933i = new com.tplink.iot.view.quicksetup.base.k(this.f51930e);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: pd, reason: merged with bridge method [inline-methods] */
    public CameraLocationPermissionViewModel Tc() {
        return (CameraLocationPermissionViewModel) ViewModelProviders.of(this).get(CameraLocationPermissionViewModel.class);
    }

    void sd() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f51932g;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this.f51930e).inflate(R.layout.layout_ble_location_access, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new b());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new c());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this.f51930e);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f51932g = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }

    void td() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f51934k;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this.f51930e).inflate(R.layout.layout_wifi_on_new, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new d());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new e());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this.f51930e);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f51934k = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }
}
