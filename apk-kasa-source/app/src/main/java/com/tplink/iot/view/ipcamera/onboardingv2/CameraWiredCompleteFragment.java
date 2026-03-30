package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraWiredCompleteBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredCompleteViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraWiredCompleteFragment extends OnBoardingFragment<FragmentCameraWiredCompleteBinding, CameraWiredCompleteViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f51979e;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(p20.a aVar) {
        Boolean bool = (Boolean) aVar.a();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            uo.g.T(this.f52017d.R0(), true);
            this.f52016c.Od("CameraWifiListFragment.TAG", null);
            this.f52016c.Od("CameraInputPwdFragment.TAG", null);
        } else {
            uo.g.Q(this.f52017d.R0());
            this.f52016c.Od("CameraWifiListFragment.TAG", null);
        }
        ((FragmentCameraWiredCompleteBinding) this.f52014a).f32349b.g();
    }

    private void cd() {
        ((FragmentCameraWiredCompleteBinding) this.f52014a).f32351d.setImageResource(vv.c.C(this.f52017d.T0()));
    }

    private void gd() {
        this.f52017d.e1().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.o1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f52081a.Zc((p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraWiredCompleteViewModel Tc() {
        return (CameraWiredCompleteViewModel) ViewModelProviders.of(this).get(CameraWiredCompleteViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_wired_complete;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.btn_add_device) {
            this.f52017d.G0();
            Lc();
        } else if (id2 == R.id.btn_go_set_wireless) {
            this.f52017d.S2();
        } else {
            if (id2 != R.id.btn_skip_and_complete) {
                return;
            }
            this.f52016c.Od("CameraCompleteFragment.TAG", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if ("rescan".equals(this.f51979e)) {
            this.f52017d.S2();
            ((FragmentCameraWiredCompleteBinding) this.f52014a).f32349b.f();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        cd();
        if (getArguments() != null) {
            this.f51979e = getArguments().getString("rescan_op");
        } else {
            this.f51979e = null;
        }
        this.f52016c.Le();
        ((FragmentCameraWiredCompleteBinding) this.f52014a).f32352e.setText(this.f52017d.w1() ? R.string.camera_onboarding_complete_hint : R.string.camera_onboarding_wired_complete_tip);
        ((FragmentCameraWiredCompleteBinding) this.f52014a).f32349b.setVisibility(this.f52017d.w1() ? 8 : 0);
        ((FragmentCameraWiredCompleteBinding) this.f52014a).f32348a.setVisibility(this.f52017d.w1() ? 0 : 8);
        gd();
    }
}
