package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraV2ConfiguredBeforeBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraCannotWifiViewModel;
import com.tplink.iot.widget.autofixtextview.AutofitTextView;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;

/* JADX INFO: loaded from: classes5.dex */
public class CameraConfiguredBeforeFragment extends OnBoardingFragment<FragmentCameraV2ConfiguredBeforeBinding, CameraCannotWifiViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f51889e = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(View view) {
        this.f52017d.m3(TDPDefine.TDP_SERVER_PORT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(p20.a aVar) {
        if (((Boolean) aVar.a()) == null) {
            return;
        }
        com.tplink.libbaseui.base.utils.f0.j();
        this.f52016c.Od("CameraConnectTypeFragment.TAG", null);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Zc, reason: merged with bridge method [inline-methods] */
    public CameraCannotWifiViewModel Tc() {
        return (CameraCannotWifiViewModel) ViewModelProviders.of(this).get(CameraCannotWifiViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_v2_configured_before;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.tv_bottom_tip) {
            if (!this.f51889e) {
                this.f52017d.m3(20001);
                return;
            } else {
                com.tplink.libbaseui.base.utils.f0.w(getActivity());
                this.f52017d.O2(true);
                return;
            }
        }
        if (id2 != R.id.tv_confirm) {
            return;
        }
        if (!this.f51889e) {
            com.tplink.libbaseui.base.utils.f0.w(getActivity());
            this.f52017d.O2(false);
        } else {
            this.f52017d.g3(true);
            this.f52017d.s1();
            this.f52016c.Od(this.f52017d.f58971p.get() ? "CameraWiredCompleteFragment.TAG" : "CameraRescanWifiFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31931b.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f52058a.cd(view2);
            }
        });
        if (getArguments() != null) {
            this.f51889e = getArguments().getBoolean("is_same_account", false);
        }
        ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31934e.setText(getString(this.f51889e ? R.string.camera_onboarding_preconfigured_keep_settings_tip : R.string.camera_onboarding_preconfigured_reset_tip1));
        if (!this.f51889e) {
            ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31935f.setText(getString(R.string.camera_onboarding_preconfigured_reset_tip2));
            ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31936g.setText(getString(R.string.camera_onboarding_preconfigured_reset_tip3));
        }
        AutofitTextView autofitTextView = ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31933d;
        boolean z11 = this.f51889e;
        int i11 = R.string.camera_onboarding_preconfigured_reset;
        autofitTextView.setText(getString(z11 ? R.string.camera_onboarding_preconfigured_keep_settings : R.string.camera_onboarding_preconfigured_reset));
        TextView textView = ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31932c;
        if (!this.f51889e) {
            i11 = R.string.camera_onboarding_preconfigured_exit;
        }
        textView.setText(getString(i11));
        ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31933d.setOnClickListener(this);
        ((FragmentCameraV2ConfiguredBeforeBinding) this.f52014a).f31932c.setOnClickListener(this);
        this.f52017d.c1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52061a.gd((p20.a) obj);
            }
        });
    }
}
