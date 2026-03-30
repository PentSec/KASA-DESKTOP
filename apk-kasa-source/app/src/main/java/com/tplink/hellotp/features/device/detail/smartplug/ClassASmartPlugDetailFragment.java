package com.tplink.hellotp.features.device.detail.smartplug;

import android.os.Bundle;
import com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ClassASmartPlugDetailFragment extends AbstractSmartPlugDetailFragment {
    public static ClassASmartPlugDetailFragment ve(Bundle bundle) {
        ClassASmartPlugDetailFragment classASmartPlugDetailFragment = new ClassASmartPlugDetailFragment();
        classASmartPlugDetailFragment.setArguments(bundle);
        return classASmartPlugDetailFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment
    protected int de() {
        return j.fragment_classa_smart_plug_detail;
    }
}
