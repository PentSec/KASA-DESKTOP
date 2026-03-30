package com.tplink.hellotp.features.devicesettings.camera.extensioncord;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment;
import com.tplinkra.iot.devices.DeviceRegistry;
import lf.a;
import qi.c;

/* JADX INFO: loaded from: classes3.dex */
public class ExtensionCordInstallGuideFragment extends AbstractPagerContainerFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16359r;

    private void Wd() {
        getArguments();
        if (getArguments() == null || !getArguments().containsKey("EXTRA_DEVICE_ID")) {
            return;
        }
        this.f16359r = getArguments().getString("EXTRA_DEVICE_ID");
    }

    public static Fragment ce(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_DEVICE_ID", str);
        ExtensionCordInstallGuideFragment extensionCordInstallGuideFragment = new ExtensionCordInstallGuideFragment();
        extensionCordInstallGuideFragment.setArguments(bundle);
        return extensionCordInstallGuideFragment;
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        Wd();
        String model = this.f21517a.c().z(this.f16359r).getModel();
        model.hashCode();
        return (model.equals(DeviceRegistry.IPCamera.KC420WS) || model.equals(DeviceRegistry.IPCamera.KC200)) ? new a(getActivity()) : new a(getActivity());
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public boolean xb(String str) {
        Fragment fragmentF = this.f18671g.f(getContext(), str);
        if (fragmentF == null) {
            return super.xb(str);
        }
        Sd(fragmentF, str);
        return true;
    }
}
