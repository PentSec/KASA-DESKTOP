package com.tplink.hellotp.features.device.devicedeleter.hub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.devicedeleter.AbstractRemoveDevicePromptFragment;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import rd.a;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubRemovePromptFragment extends AbstractRemoveDevicePromptFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f14924r = "CameraHubRemovePromptFragment";

    public static CameraHubRemovePromptFragment Ad(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        CameraHubRemovePromptFragment cameraHubRemovePromptFragment = new CameraHubRemovePromptFragment();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        cameraHubRemovePromptFragment.setArguments(bundle);
        return cameraHubRemovePromptFragment;
    }

    private List<a> w0() {
        if (this.f14842f == null) {
            return Collections.emptyList();
        }
        List<DeviceContext> listX = this.f21517a.c().x(this.f14842f);
        if (listX == null || listX.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < listX.size()) {
            String deviceAlias = listX.get(i11).getDeviceAlias();
            i11++;
            arrayList.add(new a(deviceAlias, i11));
        }
        return arrayList;
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.AbstractRemoveDevicePromptFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(i.camera_recycler_view);
        recyclerView.setAdapter(new CameraHubDeleteListAdapter(w0()));
        recyclerView.addItemDecoration(new DividerItemDecoration(getContext(), 1));
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.AbstractRemoveDevicePromptFragment
    protected int ud() {
        return j.fragment_hub_remove_prompt;
    }
}
