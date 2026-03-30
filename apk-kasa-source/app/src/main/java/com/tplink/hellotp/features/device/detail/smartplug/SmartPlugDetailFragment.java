package com.tplink.hellotp.features.device.detail.smartplug;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment;
import com.tplink.hellotp.util.y;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugDetailFragment extends AbstractSmartPlugDetailFragment {
    public static SmartPlugDetailFragment ve(Bundle bundle) {
        SmartPlugDetailFragment smartPlugDetailFragment = new SmartPlugDetailFragment();
        smartPlugDetailFragment.setArguments(bundle);
        return smartPlugDetailFragment;
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.base.AbstractSmartPlugDetailFragment
    protected int de() {
        return j.fragment_smart_plug_detail;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        y.e(getActivity(), true);
        y.a(getActivity(), i.title_bar_view);
    }
}
