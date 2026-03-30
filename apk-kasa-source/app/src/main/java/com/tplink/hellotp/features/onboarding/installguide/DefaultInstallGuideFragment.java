package com.tplink.hellotp.features.onboarding.installguide;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import jj.a;
import qi.c;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultInstallGuideFragment extends AbstractInstallGuideFragment {
    public static Fragment fe(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        DefaultInstallGuideFragment defaultInstallGuideFragment = new DefaultInstallGuideFragment();
        defaultInstallGuideFragment.setArguments(bundle);
        return defaultInstallGuideFragment;
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        return a.b(addDeviceViewType);
    }
}
