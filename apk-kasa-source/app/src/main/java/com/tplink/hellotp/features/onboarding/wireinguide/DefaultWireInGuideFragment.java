package com.tplink.hellotp.features.onboarding.wireinguide;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.wireinguide.camera.NoSdCardBottomSheet;
import qi.c;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultWireInGuideFragment extends AbstractWireinGuideFragment implements NoSdCardBottomSheet.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f19980s;

    public static Fragment Wd(AddDeviceViewType addDeviceViewType) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        DefaultWireInGuideFragment defaultWireInGuideFragment = new DefaultWireInGuideFragment();
        defaultWireInGuideFragment.setArguments(bundle);
        return defaultWireInGuideFragment;
    }

    public static Fragment ce(AddDeviceViewType addDeviceViewType, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ADD_DEVICE_TYPE", addDeviceViewType.getValue());
        bundle.putBoolean("AbstractWireinGuideFragmentEXTRA_IS_FROM_SETTING", z11);
        DefaultWireInGuideFragment defaultWireInGuideFragment = new DefaultWireInGuideFragment();
        defaultWireInGuideFragment.setArguments(bundle);
        return defaultWireInGuideFragment;
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        return fl.a.a(addDeviceViewType, this.f19980s);
    }

    @Override // com.tplink.hellotp.features.onboarding.wireinguide.camera.NoSdCardBottomSheet.c
    public void hc() {
        Y4(null);
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, pn.d
    public boolean onBackPressed() {
        if (this.f19980s) {
            if (!Gd()) {
                return super.onBackPressed();
            }
            getActivity().finish();
        }
        return super.onBackPressed();
    }

    @Override // com.tplink.hellotp.features.onboarding.wireinguide.AbstractWireinGuideFragment, com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment, qi.h
    public boolean xb(String str) {
        Fragment fragmentF = this.f18671g.f(getContext(), str);
        if (fragmentF == null || !"MODAL_SCREEN_WIRE_IN_GUIDE_SKID_SD_CARD".equalsIgnoreCase(str) || !(fragmentF instanceof NoSdCardBottomSheet)) {
            return super.xb(str);
        }
        NoSdCardBottomSheet noSdCardBottomSheet = (NoSdCardBottomSheet) fragmentF;
        noSdCardBottomSheet.Pc(this);
        noSdCardBottomSheet.show(getFragmentManager(), "BottomSheetDialogFragment");
        return true;
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment
    public void yd() {
        if (getArguments() == null || !getArguments().containsKey("AbstractWireinGuideFragmentEXTRA_IS_FROM_SETTING")) {
            return;
        }
        this.f19980s = getArguments().getBoolean("AbstractWireinGuideFragmentEXTRA_IS_FROM_SETTING");
    }
}
