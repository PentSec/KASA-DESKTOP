package com.tplink.hellotp.features.devicesettings.hub.deviceinfo;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Collections;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubDeviceInfoFragment extends DeviceInfoSettingFragment {
    private List<DeviceContext> Gd() {
        if (this.f16863f == null) {
            return Collections.emptyList();
        }
        List<DeviceContext> listX = this.f21517a.c().x(this.f16863f);
        return (listX == null || listX.isEmpty()) ? Collections.emptyList() : listX;
    }

    public static CameraHubDeviceInfoFragment Ld(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        CameraHubDeviceInfoFragment cameraHubDeviceInfoFragment = new CameraHubDeviceInfoFragment();
        cameraHubDeviceInfoFragment.setArguments(bundle);
        return cameraHubDeviceInfoFragment;
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        List<DeviceContext> listGd = Gd();
        if (listGd.isEmpty()) {
            ((LinearLayout) view.findViewById(i.connected_camera_section)).setVisibility(8);
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.camera_recycler_view);
        recyclerView.setAdapter(new CameraHubDeviceInfoAdapter(listGd));
        recyclerView.addItemDecoration(new DividerItemDecoration(getActivity(), 1, h.list_divider_with_margin_20));
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.deviceinfosetting.DeviceInfoSettingFragment
    public int ud() {
        return j.fragment_hub_device_info_setting;
    }
}
