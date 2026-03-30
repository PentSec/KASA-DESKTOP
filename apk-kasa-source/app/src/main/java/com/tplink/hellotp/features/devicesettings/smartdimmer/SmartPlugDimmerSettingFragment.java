package com.tplink.hellotp.features.devicesettings.smartdimmer;

import android.os.Bundle;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugDimmerSettingFragment extends AbstractSmartDimmerSettingFragment {
    public static SmartPlugDimmerSettingFragment nf(Bundle bundle) {
        SmartPlugDimmerSettingFragment smartPlugDimmerSettingFragment = new SmartPlugDimmerSettingFragment();
        smartPlugDimmerSettingFragment.setArguments(bundle);
        return smartPlugDimmerSettingFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment
    protected int Ed() {
        return j.fragment_layout_smart_plug_dimmer_setting;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartdimmer.AbstractSmartDimmerSettingFragment, com.tplink.hellotp.features.devicesettings.base.AbstractDeviceSettingFragment, on.b
    public void X() {
        super.X();
        if (getPresenter() != 0) {
            ((c) getPresenter()).F(this.f15814i);
        }
    }
}
