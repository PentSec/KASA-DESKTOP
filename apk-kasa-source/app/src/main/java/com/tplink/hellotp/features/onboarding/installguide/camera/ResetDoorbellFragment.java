package com.tplink.hellotp.features.onboarding.installguide.camera;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import pn.d;
import u7.h;
import u7.j;
import u7.p;
import xk.a;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class ResetDoorbellFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f19001o = "ResetDoorbellFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f19002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f19003g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f19004i = new View.OnClickListener() { // from class: kj.g
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f80858a.yd(view);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f19005k = new View.OnClickListener() { // from class: kj.h
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f80859a.Ad(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(View view) {
        if (getActivity() == null) {
            return;
        }
        getActivity().onBackPressed();
    }

    public static ResetDoorbellFragment Cd() {
        Bundle bundle = new Bundle();
        ResetDoorbellFragment resetDoorbellFragment = new ResetDoorbellFragment();
        resetDoorbellFragment.setArguments(bundle);
        return resetDoorbellFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(View view) {
        if (getActivity() != null && (getActivity() instanceof qi.d)) {
            ((qi.d) getActivity()).A6();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f19003g = new b.C0802b().f0(getString(p.kd_install_guide_reset_doorbell_title, getString(p.smart_doorbell))).c0(getString(p.kd_install_guide_reset_doorbell_message)).V(getString(p.button_next)).S(h.ic_arrow_back).F("lottie/installguide/camera/doorbell/reset_doorbell.json").T(this.f19004i).R(this.f19005k).E();
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        a aVar = new a(view);
        this.f19002f = aVar;
        aVar.d(this.f19003g);
    }
}
