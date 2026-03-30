package com.tplink.hellotp.features.onboarding.chimepair;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.common.pager.AbstractPagerContainerFragment;
import qi.c;

/* JADX INFO: loaded from: classes3.dex */
public class ChimePairFragment extends AbstractPagerContainerFragment {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected static final String f18655v = ChimePairFragment.class.getSimpleName() + ".EXTRA_KEY_IS_FROM_ONBOARDING";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f18656r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f18657s;

    private void Wd() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("EXTRA_DEVICE_ID")) {
            this.f18656r = arguments.getString("EXTRA_DEVICE_ID");
        }
        if (arguments != null) {
            String str = f18655v;
            if (arguments.containsKey(str)) {
                this.f18657s = arguments.getBoolean(str, true);
            }
        }
    }

    public static Fragment ce(String str, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f18655v, z11);
        bundle.putString("EXTRA_DEVICE_ID", str);
        ChimePairFragment chimePairFragment = new ChimePairFragment();
        chimePairFragment.setArguments(bundle);
        return chimePairFragment;
    }

    @Override // qi.e
    public c ga(AddDeviceViewType addDeviceViewType) {
        Wd();
        return new oi.a(this.f21517a.c().z(this.f18656r), this.f18657s, this.f18656r);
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
