package com.tplink.iot.view.quicksetup.sub;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentSubGHubFirmwareUpdateBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGHubFirmwareUpdateViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class SubGHubFirmwareUpdateFragment extends SubGBaseFragment<FragmentSubGHubFirmwareUpdateBinding, SubGHubFirmwareUpdateViewModel> {
    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    /* JADX INFO: renamed from: Cd, reason: merged with bridge method [inline-methods] */
    public SubGHubFirmwareUpdateViewModel cd() {
        return null;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_hub_firmware_update;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
