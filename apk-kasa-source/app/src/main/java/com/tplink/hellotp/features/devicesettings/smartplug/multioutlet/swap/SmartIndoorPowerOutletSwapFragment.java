package com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.common.deviceiconview.DevicePortraitAliasView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Arrays;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class SmartIndoorPowerOutletSwapFragment extends BaseSwapSlotsFragment {
    public static SmartIndoorPowerOutletSwapFragment de(DeviceContext deviceContext) {
        SmartIndoorPowerOutletSwapFragment smartIndoorPowerOutletSwapFragment = new SmartIndoorPowerOutletSwapFragment();
        Bundle bundle = new Bundle();
        bundle.putString(AbstractSwapSlotsFragment.f17569p, deviceContext.getDeviceId());
        smartIndoorPowerOutletSwapFragment.setArguments(bundle);
        return smartIndoorPowerOutletSwapFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.BaseSwapSlotsFragment, com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment
    public int Ed() {
        return j.fragment_common_page_with_svg_full_bleed_button_template;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.AbstractSwapSlotsFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        b.C0802b c0802bW = new b.C0802b().W("svg/swapslot/background_smart_indoor_power_outlet.svg");
        int i11 = p.device_settings_swap;
        this.f17572k.d(c0802bW.f0(getString(i11)).c0(getString(p.device_settings_swap_message)).I(j.view_swapping_slots_smart_indoor_power_outlet).V(getString(i11)).T(this.f17576w).S(h.ic_arrow_back).R(this.f17575v).E());
        this.f17574s = Arrays.asList((DevicePortraitAliasView) view.findViewById(i.view_plug_1_img_icon), (DevicePortraitAliasView) view.findViewById(i.view_plug_2_img_icon));
    }
}
