package com.tplink.hellotp.features.onboarding.physicalinstallation.camera;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.physicalinstallation.AbstractPhysicalInstallationFragment;
import com.tplinkra.iot.devices.DeviceContext;
import ek.a;
import qi.c;
import xj.b;

/* JADX INFO: loaded from: classes3.dex */
public class CameraPhysicalInstallationFragment extends AbstractPhysicalInstallationFragment {
    public static Fragment fe(String str, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(AbstractPhysicalInstallationFragment.f19159w, z11);
        bundle.putString("EXTRA_DEVICE_ID", str);
        CameraPhysicalInstallationFragment cameraPhysicalInstallationFragment = new CameraPhysicalInstallationFragment();
        cameraPhysicalInstallationFragment.setArguments(bundle);
        return cameraPhysicalInstallationFragment;
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        DeviceContext deviceContextZ;
        Wd();
        deviceContextZ = this.f21517a.c().z(this.f19160r);
        String model = deviceContextZ.getModel();
        model.hashCode();
        switch (model) {
            case "KC410S":
            case "KC411S":
            case "EC70":
            case "EC71":
            case "KC110":
            case "KC115":
                return new a(deviceContextZ, this.f19161s);
            case "EC60":
            case "KC100":
            case "KC105":
            case "KC400":
            case "KC401":
                return new dk.a(deviceContextZ, this.f19161s);
            case "KC300":
                return new b(deviceContextZ, this.f19161s);
            case "KC310":
                return new xj.a(deviceContextZ, this.f19161s);
            default:
                return new b(deviceContextZ, this.f19161s);
        }
    }
}
