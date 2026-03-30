package com.tplink.hellotp.features.onboarding.physicalinstallation.light.lightstrip;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.physicalinstallation.AbstractPhysicalInstallationFragment;
import com.tplinkra.iot.devices.DeviceContext;
import fk.a;
import qi.c;

/* JADX INFO: loaded from: classes3.dex */
public class LightStripPhysicalInstallationFragment extends AbstractPhysicalInstallationFragment {
    public static Fragment fe(String str, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_DEVICE_ID", str);
        bundle.putBoolean(AbstractPhysicalInstallationFragment.f19159w, z11);
        LightStripPhysicalInstallationFragment lightStripPhysicalInstallationFragment = new LightStripPhysicalInstallationFragment();
        lightStripPhysicalInstallationFragment.setArguments(bundle);
        return lightStripPhysicalInstallationFragment;
    }

    public static Fragment je(boolean z11, AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        bundle.putBoolean(AbstractPhysicalInstallationFragment.f19159w, z11);
        LightStripPhysicalInstallationFragment lightStripPhysicalInstallationFragment = new LightStripPhysicalInstallationFragment();
        lightStripPhysicalInstallationFragment.setArguments(bundle);
        return lightStripPhysicalInstallationFragment;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public void a3() {
        if (!AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION.equals(this.f18670f)) {
            super.a3();
            return;
        }
        Intent intent = OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT);
        if (getActivity() != null) {
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        Wd();
        DeviceContext deviceContextZ = this.f21517a.c().z(this.f19160r);
        return new a(deviceContextZ != null ? deviceContextZ.getModel() : null, this.f19161s, addDeviceViewType);
    }
}
