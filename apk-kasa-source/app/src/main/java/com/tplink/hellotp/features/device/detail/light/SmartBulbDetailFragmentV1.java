package com.tplink.hellotp.features.device.detail.light;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy;
import com.tplink.hellotp.features.device.detail.light.picker.compositepicker.brightness.BrightnessView;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.LightState;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulbDetailFragmentV1 extends AbstractLightCommonDetailFragmentLegacy {
    private BrightnessView Q;

    private void ve(LightState lightState, boolean z11) {
        if (lightState != null) {
            int iJ = Utils.J(lightState.getBrightness(), 1);
            this.Q.setEnabled((Utils.J(lightState.getRelayState(), 0) > 0) && z11);
            this.Q.setBrightness(iJ);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.common.f
    public void I(LightState lightState, boolean z11) {
        super.I(lightState, z11);
        ve(lightState, z11);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy
    protected int Od() {
        return j.fragment_lb_basic_detail;
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, on.b
    public void X() {
        super.X();
        ve(de(this.f13909y), new d(this.f13909y).a());
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ne(h.preset_dimming);
        this.Q = (BrightnessView) view.findViewById(i.brightness_view);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.common.AbstractLightCommonDetailFragmentLegacy, com.tplink.hellotp.features.device.detail.light.picker.components.brightness.BrightnessBarComponentView.b
    public void p(int i11, boolean z11) {
        if (this.f13907w.a()) {
            fe(i11);
            this.Q.setBrightness(i11);
        }
    }
}
