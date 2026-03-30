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
import com.tplink.iot.databinding.FragmentCameraV2NotFoundBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraNotFoundViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libtapocameranetwork.bean.DeviceModel;

/* JADX INFO: loaded from: classes5.dex */
public class CameraNotFoundFragment extends OnBoardingFragment<FragmentCameraV2NotFoundBinding, CameraNotFoundViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV2 f51942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Activity f51943f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CameraNotFoundFragment.this.f51942e != null) {
                CameraNotFoundFragment.this.f51942e.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.iot.view.quicksetup.base.wifi.d.g(CameraNotFoundFragment.this.f51943f);
            if (CameraNotFoundFragment.this.f51942e != null) {
                CameraNotFoundFragment.this.f51942e.dismiss();
            }
        }
    }

    private void jd() {
        if (this.f52017d.f58971p.get()) {
            ((FragmentCameraV2NotFoundBinding) this.f52014a).f32151b.setVisibility(8);
            ((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.setVisibility(0);
        } else {
            ((FragmentCameraV2NotFoundBinding) this.f52014a).f32151b.setVisibility(0);
            ((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.setVisibility(8);
        }
        DeviceModel deviceModelT0 = this.f52017d.T0();
        pd();
        ((FragmentCameraV2NotFoundBinding) this.f52014a).f32156g.setVisibility(0);
        if (qd()) {
            com.tplink.iot.view.quicksetup.base.j.m0(getActivity(), ((FragmentCameraV2NotFoundBinding) this.f52014a).f32156g);
        } else {
            com.tplink.iot.view.quicksetup.base.j.k0(getActivity(), ((FragmentCameraV2NotFoundBinding) this.f52014a).f32156g, deviceModelT0, this.f52017d.R0());
        }
        com.tplink.iot.Utils.extension.w.d(((FragmentCameraV2NotFoundBinding) this.f52014a).f32151b.findViewById(R.id.tv_device_network_content), getString(R.string.qs_connect_device_network_content_check, vv.c.l(deviceModelT0)));
        kd();
    }

    private void kd() {
        boolean zQd = qd();
        View viewFindViewById = ((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.findViewById(R.id.tv_camera_hub_tip_1);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(zQd ? 0 : 8);
        }
        View viewFindViewById2 = ((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.findViewById(R.id.tv_tip2);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(zQd ? 8 : 0);
        }
        com.tplink.iot.Utils.extension.w.d(((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.findViewById(R.id.tv_ethernet_cable), getString(zQd ? R.string.camera_hub_obd_wired_no_found_make_sure_ethernet_cable_and_network : R.string.camera_onboarding_wired_no_find_connect_same_network));
        com.tplink.iot.Utils.extension.w.d(((FragmentCameraV2NotFoundBinding) this.f52014a).f32152c.findViewById(R.id.tv_reset_hint), getString(vv.c.D(this.f52017d.T0())));
    }

    private void pd() {
        PointTextView pointTextView = (PointTextView) ((FragmentCameraV2NotFoundBinding) this.f52014a).f32151b.findViewById(R.id.tv_ffs_hint);
        String string = getString(R.string.ffs_set_it_up_again);
        com.tplink.iot.Utils.w0.j(pointTextView.getContentTextView(), getString(R.string.ffs_check_led_status_or_troubleshooting_camera, getString(R.string.led_amber), string), string, ContextCompat.getColor(requireContext(), R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.p0
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f52083a.rd();
            }
        });
    }

    private boolean qd() {
        return vv.c.E(this.f52017d.T0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rd() {
        this.f52016c.f8("CameraResetFragment.TAG");
        this.f52016c.Od("CameraResetFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sd(View view) {
        this.f52017d.m3(20001);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public CameraNotFoundViewModel Tc() {
        return (CameraNotFoundViewModel) ViewModelProviders.of(this).get(CameraNotFoundViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_not_found;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f51943f = (Activity) context;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_done) {
            return;
        }
        if (!this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraCheckStatusFragment.TAG", null);
        } else if (com.tplink.iot.view.quicksetup.base.wifi.d.f(this.f51943f)) {
            this.f52016c.Od("CameraWiredConnectingFragment.TAG", null);
        } else {
            td();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        ((FragmentCameraV2NotFoundBinding) this.f52014a).f32155f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.o0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52080a.sd(view2);
            }
        });
        jd();
    }

    void td() {
        TPMaterialDialogV2 tPMaterialDialogV2 = this.f51942e;
        if (tPMaterialDialogV2 == null || !tPMaterialDialogV2.isShowing()) {
            View viewInflate = LayoutInflater.from(this.f51943f).inflate(R.layout.layout_wifi_on_new, (ViewGroup) null, false);
            viewInflate.findViewById(R.id.tv_permission_cancel).setOnClickListener(new a());
            viewInflate.findViewById(R.id.tv_permission_allow).setOnClickListener(new b());
            TPMaterialDialogV2.Builder builder = new TPMaterialDialogV2.Builder(this.f51943f);
            builder.e(viewInflate);
            builder.c(false);
            builder.setCancelable(false);
            builder.g(8, 8);
            TPMaterialDialogV2 tPMaterialDialogV2Create = builder.create();
            this.f51942e = tPMaterialDialogV2Create;
            tPMaterialDialogV2Create.show();
        }
    }
}
