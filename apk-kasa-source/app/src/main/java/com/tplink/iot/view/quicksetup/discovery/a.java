package com.tplink.iot.view.quicksetup.discovery;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.iot.view.quicksetup.discovery.DiscoveryDeviceListActivity;
import com.tplink.iot.viewmodel.quicksetup.QuickDiscoveryViewModel;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libtpnetwork.IoTNetwork.util.d;
import com.tplinkra.iot.context.DeviceContextImpl;
import td0.b;

/* JADX INFO: compiled from: DiscoveryDeviceUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static void a(@Nullable FragmentActivity fragmentActivity, @NonNull TPDiscoverDevice tPDiscoverDevice, @NonNull QuickDiscoveryViewModel quickDiscoveryViewModel) {
        if (fragmentActivity == null) {
            return;
        }
        if (d.b(tPDiscoverDevice)) {
            qb0.a.d("DiscoveryDeviceUtils", "onAddClick GSSPreconfiguredDevice true");
            if (tPDiscoverDevice.getKasaUdpDevice() != null) {
                quickDiscoveryViewModel.v(tPDiscoverDevice);
                DeviceContextImpl kasaUdpDevice = tPDiscoverDevice.getKasaUdpDevice();
                if (kasaUdpDevice != null) {
                    OnboardingDeviceActivity.zh(fragmentActivity, new OnboardingCriteria(AddDeviceViewType.DEVICE_SMART_PLUG_MINI.getValue(), false, true, kasaUdpDevice.getDeviceId(), null));
                    return;
                }
                return;
            }
            return;
        }
        if (d.e(tPDiscoverDevice)) {
            qb0.a.d("DiscoveryDeviceUtils", "onAddClick isThirdPartyPreconfiguredDevice true");
            DiscoveryDeviceListActivity.gh(fragmentActivity, tPDiscoverDevice, null, null);
        } else if (tPDiscoverDevice.getKasaUdpDevice() != null) {
            qb0.a.d("DiscoveryDeviceUtils", "onAddClick Kasa local only device");
            if (!b.c(tPDiscoverDevice.getKasaUdpDevice())) {
                quickDiscoveryViewModel.v(tPDiscoverDevice);
                return;
            }
            SmartREAuthenticationDialogFragment smartREAuthenticationDialogFragmentKd = SmartREAuthenticationDialogFragment.kd(tPDiscoverDevice.getKasaUdpDevice());
            smartREAuthenticationDialogFragmentKd.pd(new DiscoveryDeviceListActivity.a(tPDiscoverDevice, quickDiscoveryViewModel));
            smartREAuthenticationDialogFragmentKd.qd(tPDiscoverDevice.getKasaUdpDevice());
            smartREAuthenticationDialogFragmentKd.sd((AppCompatActivity) fragmentActivity);
        }
    }
}
