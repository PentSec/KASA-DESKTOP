package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2ManualInputPwdBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraManualInputPwdFragment extends OnBoardingFragment<FragmentCameraV2ManualInputPwdBinding, CameraManualInputPwdViewModel> {
    private void Zc() {
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraWiredConnectApFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraConnectApFragment.TAG", null);
        }
    }

    private void gd() {
        ((FragmentCameraV2ManualInputPwdBinding) this.f52014a).f32114b.getEditText().addTextChangedListener(new a());
        ((FragmentCameraV2ManualInputPwdBinding) this.f52014a).f32115c.getEditText().addTextChangedListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() {
        Zc();
        uo.g.E(this.f52017d.R0(), false, this.f52017d.P0());
    }

    private void pd() {
        if (isAdded()) {
            new UniversalDialog.a().r(getString(R.string.quicksetup_ap_password_key_none)).v(getString(R.string.common_continue)).t(getString(R.string.action_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.n0
                @Override // com.tplink.iot.widget.UniversalDialog.d
                public final void a() {
                    this.f52076a.kd();
                }
            }).m().show(getChildFragmentManager(), "");
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] */
    public CameraManualInputPwdViewModel Tc() {
        return (CameraManualInputPwdViewModel) ViewModelProviders.of(this).get(CameraManualInputPwdViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_manual_input_pwd;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.btn_bottom) {
            return;
        }
        ((CameraManualInputPwdViewModel) this.f52015b).o();
        if (TextUtils.isEmpty(this.f52017d.f58955b.get())) {
            pd();
        } else {
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f52017d.f58954a.set("");
        this.f52017d.f58955b.set("");
        ((CameraManualInputPwdViewModel) this.f52015b).q(this.f52017d);
        gd();
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraV2ManualInputPwdBinding) this.f52014a).f32117e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52073a.jd(view2);
            }
        });
    }

    class a implements TextWatcher {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
            /*
                r0 = this;
                com.tplink.iot.view.ipcamera.onboardingv2.CameraManualInputPwdFragment r2 = com.tplink.iot.view.ipcamera.onboardingv2.CameraManualInputPwdFragment.this
                V extends com.tplink.iot.viewmodel.ipcamera.onboardingv2.OnBoardingFragmentViewModel r3 = r2.f52015b
                com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel r3 = (com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel) r3
                androidx.databinding.ObservableBoolean r3 = r3.f58953b
                com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel r2 = r2.f52017d
                java.lang.String r1 = r1.toString()
                boolean r1 = r2.D1(r1)
                if (r1 != 0) goto L2c
                com.tplink.iot.view.ipcamera.onboardingv2.CameraManualInputPwdFragment r1 = com.tplink.iot.view.ipcamera.onboardingv2.CameraManualInputPwdFragment.this
                V extends com.tplink.iot.viewmodel.ipcamera.onboardingv2.OnBoardingFragmentViewModel r2 = r1.f52015b
                com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel r2 = (com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraManualInputPwdViewModel) r2
                com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel r1 = r1.f52017d
                androidx.databinding.ObservableField<java.lang.String> r1 = r1.f58955b
                java.lang.Object r1 = r1.get()
                java.lang.String r1 = (java.lang.String) r1
                boolean r1 = r2.p(r1)
                if (r1 != 0) goto L2c
                r1 = 1
                goto L2d
            L2c:
                r1 = 0
            L2d:
                r3.set(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.ipcamera.onboardingv2.CameraManualInputPwdFragment.a.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            CameraManualInputPwdFragment cameraManualInputPwdFragment = CameraManualInputPwdFragment.this;
            ObservableBoolean observableBoolean = ((CameraManualInputPwdViewModel) cameraManualInputPwdFragment.f52015b).f58953b;
            CameraOnBoardingViewModel cameraOnBoardingViewModel = cameraManualInputPwdFragment.f52017d;
            observableBoolean.set((cameraOnBoardingViewModel.D1(cameraOnBoardingViewModel.f58954a.get()) || ((CameraManualInputPwdViewModel) CameraManualInputPwdFragment.this.f52015b).p(charSequence.toString())) ? false : true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
