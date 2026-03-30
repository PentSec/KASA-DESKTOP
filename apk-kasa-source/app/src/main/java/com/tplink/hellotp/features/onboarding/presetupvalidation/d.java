package com.tplink.hellotp.features.onboarding.presetupvalidation;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.presetupvalidation.NoInternetFragment;
import com.tplink.hellotp.features.onboarding.presetupvalidation.SwitchToWifiFragment;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import x7.l;

/* JADX INFO: compiled from: PresetupValidationUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static boolean a(Context context) {
        return context != null && l.x().I(context, "WIFI");
    }

    public static boolean b(Context context) {
        return context != null && l.x().K(context) && l.x().H(context, "WIFI");
    }

    public static void c(FragmentManager fragmentManager, AddDeviceViewType addDeviceViewType, @Nullable NoInternetFragment.d dVar) {
        String str = NoInternetFragment.f19306g;
        NoInternetFragment noInternetFragmentWc = (NoInternetFragment) fragmentManager.findFragmentByTag(str);
        if (noInternetFragmentWc == null) {
            Bundle bundle = new Bundle();
            bundle.putString(NoInternetFragment.f19307i, addDeviceViewType.getValue());
            noInternetFragmentWc = NoInternetFragment.Wc(bundle);
            if (dVar != null) {
                noInternetFragmentWc.Zc(dVar);
            }
        }
        if (noInternetFragmentWc.isAdded()) {
            return;
        }
        e(addDeviceViewType, "not_connected_to_internet");
        noInternetFragmentWc.show(fragmentManager, str);
    }

    public static void d(FragmentManager fragmentManager, AddDeviceViewType addDeviceViewType, SwitchToWifiFragment.c cVar) {
        String str = SwitchToWifiFragment.f19315d;
        SwitchToWifiFragment switchToWifiFragmentJc = (SwitchToWifiFragment) fragmentManager.findFragmentByTag(str);
        if (switchToWifiFragmentJc == null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(SwitchToWifiFragment.f19316e, addDeviceViewType);
            switchToWifiFragmentJc = SwitchToWifiFragment.Jc(bundle);
            switchToWifiFragmentJc.Lc(cVar);
        }
        if (switchToWifiFragmentJc.isAdded()) {
            return;
        }
        e(addDeviceViewType, "not_connected_to_wifi");
        switchToWifiFragmentJc.show(fragmentManager, str);
    }

    private static void e(AddDeviceViewType addDeviceViewType, String str) {
        AnalyticsUtil.k(null, addDeviceViewType, str);
    }

    public static boolean f(Context context) {
        return a(context);
    }

    public static boolean g(Context context, FragmentManager fragmentManager, String str) {
        return true;
    }

    public static boolean h(Context context, FragmentManager fragmentManager, AddDeviceViewType addDeviceViewType, SwitchToWifiFragment.c cVar) {
        if (b(context)) {
            return true;
        }
        d(fragmentManager, addDeviceViewType, cVar);
        return false;
    }
}
