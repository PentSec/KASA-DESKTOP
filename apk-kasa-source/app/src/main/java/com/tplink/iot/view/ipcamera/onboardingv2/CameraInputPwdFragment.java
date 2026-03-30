package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2InputPwdBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.InputPwdViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;

/* JADX INFO: loaded from: classes5.dex */
public class CameraInputPwdFragment extends OnBoardingFragment<FragmentCameraV2InputPwdBinding, InputPwdViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TPMaterialDialogV2 f51926e;

    private void cd() {
        if (this.f52017d.f58971p.get()) {
            this.f52016c.Od("CameraWiredConnectApFragment.TAG", null);
        } else {
            this.f52016c.Od("CameraConnectApFragment.TAG", null);
        }
    }

    private void jd() {
        ((FragmentCameraV2InputPwdBinding) this.f52014a).f31996c.getEditText().addTextChangedListener(new a());
        if (this.f52017d.P0() == null || this.f52017d.P0().getAuth() != 0) {
            return;
        }
        ((InputPwdViewModel) this.f52015b).f59038a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd(p20.a aVar) {
        String str = (String) aVar.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TextUtils.equals(str, getString(R.string.camera_onboarding_network_unstable))) {
            sd();
        } else {
            com.tplink.libbaseui.base.utils.f0.E(getActivity(), str, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pd(View view) {
        this.f52016c.Od("CameraWifiListFragment.TAG", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qd(View view) {
        ((InputPwdViewModel) this.f52015b).o();
        uo.g.E(this.f52017d.R0(), this.f52017d.f58961f.get(), this.f52017d.P0());
        cd();
    }

    private void rd() {
        String str = this.f52017d.f58954a.get();
        String str2 = this.f52017d.f58955b.get();
        View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.layout_name_password, (ViewGroup) null, false);
        ((TextView) viewInflate.findViewById(R.id.tv_ssid)).setText(str);
        ((TextView) viewInflate.findViewById(R.id.tv_password)).setText(str2);
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(requireActivity()).setView(viewInflate).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.common_next, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.g0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f52053a.qd(view);
            }
        }).g(8, 8).create();
        this.f51926e = tPMaterialDialogV2Create;
        tPMaterialDialogV2Create.show();
    }

    private void sd() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.dialog_camera_onboarding_network_unstable, (ViewGroup) null);
        if (!this.f52017d.f58979r.get()) {
            viewInflate.findViewById(R.id.tv_wpa3).setVisibility(0);
        }
        new TPMaterialDialogV2.Builder(getContext()).setTitle(R.string.camera_onboarding_network_unstable_title).setView(viewInflate).g(8, 8).o(R.string.common_ok, R.color.common_iot_main_blue, null).show();
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: gd, reason: merged with bridge method [inline-methods] */
    public InputPwdViewModel Tc() {
        return (InputPwdViewModel) ViewModelProviders.of(this).get(InputPwdViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_input_pwd;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_bottom) {
            rd();
        } else {
            if (id2 != R.id.tv_select) {
                return;
            }
            this.f52016c.Od("CameraWifiListFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        jd();
        this.f52017d.Q0().observe(this, new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52059a.kd((p20.a) obj);
            }
        });
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f52017d;
        cameraOnBoardingViewModel.f58960e.set(cameraOnBoardingViewModel.P0() != null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        com.tplink.iot.Utils.extension.z.n(getActivity(), ((FragmentCameraV2InputPwdBinding) this.f52014a).f31998e);
        ((InputPwdViewModel) this.f52015b).p(this.f52017d);
        ((FragmentCameraV2InputPwdBinding) this.f52014a).f31999f.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52056a.pd(view2);
            }
        });
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            ((InputPwdViewModel) CameraInputPwdFragment.this.f52015b).f59038a.set(!r3.f52017d.B1(charSequence.toString(), CameraInputPwdFragment.this.f52017d.P0() == null ? 1 : CameraInputPwdFragment.this.f52017d.P0().getAuth()));
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
