package com.tplink.hellotp.features.onboarding.dimmercalibration;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class CalibrationCompleteFragment extends TPFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f18709o = "CalibrationCompleteFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ui.a f18710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private xk.a f18711g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18712i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f18713k = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CalibrationCompleteFragment.this.f18710f.V9();
        }
    }

    private String Ad() {
        DeviceContextImpl deviceContextImpl = (getArguments() == null || !getArguments().containsKey("EXTRA_DEVICE_CONTEXT")) ? null : (DeviceContextImpl) getArguments().getSerializable("EXTRA_DEVICE_CONTEXT");
        return deviceContextImpl == null ? "svg/dimmercalibration/calibration_complete.svg" : DeviceRegistry.SmartPlug.KP405.equals(deviceContextImpl.getModel()) ? "svg/dimmercalibration/plug_dimmer_calibration_complete.svg" : (DeviceRegistry.SmartPlug.KS220M.equals(deviceContextImpl.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(deviceContextImpl.getModel())) ? "svg/dimmercalibration/calibration_complete_ks220m.svg" : DeviceRegistry.SmartPlug.KS200M.equals(deviceContextImpl.getModel()) ? "svg/dimmercalibration/calibration_complete_ks200.svg" : DeviceRegistry.SmartPlug.KS220.equals(deviceContextImpl.getModel()) ? "svg/dimmercalibration/calibration_complete_ks220.svg" : "svg/dimmercalibration/calibration_complete.svg";
    }

    private void ud() {
        if (getArguments() == null) {
            return;
        }
        this.f18712i = getArguments().getBoolean("EXTRA_IS_ONBOARDING_FLOW", false);
    }

    public static CalibrationCompleteFragment yd(boolean z11, DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("EXTRA_IS_ONBOARDING_FLOW", z11);
        bundle.putSerializable("EXTRA_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        CalibrationCompleteFragment calibrationCompleteFragment = new CalibrationCompleteFragment();
        calibrationCompleteFragment.setArguments(bundle);
        return calibrationCompleteFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18710f = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ud();
        return layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f18711g = new xk.a(view);
        this.f18711g.d(new b.C0802b().f0(getString(p.hs220_qig_complibration_complete_title)).c0(this.f18712i ? getString(p.hs220_qig_complibration_complete_message) : getString(p.hs220_qig_complibration_complete_message2)).V(getString(p.button_continue)).T(this.f18713k).W(Ad()).E());
    }
}
