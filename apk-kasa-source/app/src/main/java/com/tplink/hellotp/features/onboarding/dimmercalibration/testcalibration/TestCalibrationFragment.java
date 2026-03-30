package com.tplink.hellotp.features.onboarding.dimmercalibration.testcalibration;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.dimmerslidingbar.DimmingAutoSlidingBar;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import td0.c;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class TestCalibrationFragment extends AbstractMvpFragment<Object, a> implements DimmingAutoSlidingBar.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f18781q = "TestCalibrationFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ui.a f18782i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private xk.a f18783k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f18784o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DimmingAutoSlidingBar f18785p;

    private void Dd() {
        if (getArguments() == null) {
            return;
        }
        this.f18784o = (DeviceContext) getArguments().getSerializable("ARGS_DEVICE_CONTEXT");
    }

    public static TestCalibrationFragment Ed(@NonNull DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("ARGS_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        TestCalibrationFragment testCalibrationFragment = new TestCalibrationFragment();
        testCalibrationFragment.setArguments(bundle);
        return testCalibrationFragment;
    }

    private String Gd() {
        return DeviceRegistry.SmartPlug.KP405.equals(this.f18784o.getModel()) ? getString(p.qig_dimming_test_message, getString(p.device_short_name_kp405)) : getString(p.hs220_qig_dimming_test_message);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new b(c.o(zd0.a.s(getActivity())));
    }

    @Override // com.tplink.hellotp.ui.dimmerslidingbar.DimmingAutoSlidingBar.c
    public void Gb() {
        this.f18782i.a8();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18782i = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dd();
        return layoutInflater.inflate(j.fragment_flickering_check, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f18783k = new xk.a(view);
        this.f18783k.d(new b.C0802b().f0(getString(p.hs220_qig_dimming_test_title)).c0(Gd()).F("lottie/dimmercalibration/dimming_test.json").E());
        getPresenter().n0(this.f18784o, 3000, 1000);
        DimmingAutoSlidingBar dimmingAutoSlidingBar = (DimmingAutoSlidingBar) view.findViewById(i.sliding_bar);
        this.f18785p = dimmingAutoSlidingBar;
        dimmingAutoSlidingBar.setDimmerAutoSlidingBarListener(this);
        this.f18785p.h();
    }
}
