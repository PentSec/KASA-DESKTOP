package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.fragment.TPFragment;
import u7.h;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class AdditionalHubNeededFragment extends TPFragment implements gj.c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f18879o = "AdditionalHubNeededFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gj.b f18880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    View.OnClickListener f18881g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    View.OnClickListener f18882i = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    View.OnClickListener f18883k = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdditionalHubNeededFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AdditionalHubNeededFragment.this.f18880f != null) {
                AdditionalHubNeededFragment.this.f18880f.p();
            }
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AdditionalHubNeededFragment.this.getActivity().finish();
            mj.c.k(Boolean.TRUE);
            OnboardingDeviceActivity.zh(AdditionalHubNeededFragment.this.getActivity(), new OnboardingCriteria(AddDeviceViewType.DEVICE_CAMERA_HUB.getValue(), false, false, null, null));
        }
    }

    public static AdditionalHubNeededFragment ud() {
        Bundle bundle = new Bundle();
        AdditionalHubNeededFragment additionalHubNeededFragment = new AdditionalHubNeededFragment();
        additionalHubNeededFragment.setArguments(bundle);
        return additionalHubNeededFragment;
    }

    @Override // gj.c
    public void P6(gj.b bVar) {
        this.f18880f = bVar;
    }

    @Override // gj.c
    public String f() {
        return f18879o;
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        new xk.a(view).d(new b.C0802b().f0(getString(p.kc300_additional_hub_needed_title)).c0(getResources().getString(p.kc300_additional_hub_needed_msg, String.valueOf(16))).G(h.ic_arrow_back).W("svg/onboarding/kc300_additional_hub_needed.svg").R(this.f18881g).V(getString(p.kc300_additional_hub_needed_add_a_hub_button)).T(this.f18883k).L(getString(p.button_exit_setup)).J(this.f18882i).E());
    }
}
