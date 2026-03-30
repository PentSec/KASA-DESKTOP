package com.tplink.hellotp.features.onboarding.dimmercalibration;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.devices.DeviceContext;
import pn.d;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class FlickeringCheckFragment extends TPFragment implements d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f18730q = "FlickeringCheckFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ui.a f18731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f18732g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f18733i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f18734k = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f18735o = new b();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f18736p = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FlickeringCheckFragment.this.f18731f.g2();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FlickeringCheckFragment.this.f18731f.H3();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FlickeringCheckFragment.this.Cd();
        }
    }

    public static FlickeringCheckFragment Ad() {
        return new FlickeringCheckFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        this.f18731f.Eb();
    }

    private void yd() {
        if (getArguments() == null) {
            return;
        }
        this.f18733i = (DeviceContext) getArguments().getSerializable("ARGS_DEVICE_CONTEXT");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18731f = (ui.a) activity;
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        Cd();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        yd();
        return layoutInflater.inflate(j.fragment_common_page_with_animation_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f18732g = new xk.a(view);
        this.f18732g.d(new b.C0802b().f0(getString(p.hs220_qig_did_you_see_flickering_title)).c0(getString(p.hs220_qig_did_you_see_flickering_message)).V(getString(p.hs220_qig_its_all_good)).T(this.f18734k).J(this.f18735o).L(getString(p.tws_i_need_help)).R(this.f18736p).F("lottie/dimmercalibration/no_flickering_conf.json").E());
    }
}
