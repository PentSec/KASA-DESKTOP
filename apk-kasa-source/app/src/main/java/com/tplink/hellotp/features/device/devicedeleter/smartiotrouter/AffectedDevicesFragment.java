package com.tplink.hellotp.features.device.devicedeleter.smartiotrouter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.ui.adapter.decoration.DividerItemDecoration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class AffectedDevicesFragment extends TPFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f14930k = "AffectedDevicesFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView f14931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AffectedDevicesAdapter f14932g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BaseDeviceSectionedAdapter f14933i;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AffectedDevicesFragment.this.getActivity().onBackPressed();
        }
    }

    public static AffectedDevicesFragment Ad() {
        AffectedDevicesFragment affectedDevicesFragment = new AffectedDevicesFragment();
        affectedDevicesFragment.setArguments(new Bundle());
        return affectedDevicesFragment;
    }

    @NonNull
    private List<DeviceContext> td() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT);
        List<DeviceContext> listA = this.f21517a.c().A(arrayList);
        return listA == null ? Collections.emptyList() : listA;
    }

    @NonNull
    private List<SimpleSectionedRecyclerViewAdapter.c> ud() {
        DeviceSections deviceSections = new DeviceSections(getResources());
        List<DeviceContext> listM = this.f14932g.m();
        if (listM == null) {
            listM = Collections.emptyList();
        }
        deviceSections.i(listM);
        return deviceSections.a();
    }

    private void yd() {
        if (this.f14932g == null) {
            this.f14932g = new AffectedDevicesAdapter(getContext(), td());
        }
        if (this.f14933i == null) {
            this.f14933i = new BaseDeviceSectionedAdapter(getContext(), j.view_device_header_list_item, this.f14932g);
        }
        List<SimpleSectionedRecyclerViewAdapter.c> listUd = ud();
        this.f14933i.r((SimpleSectionedRecyclerViewAdapter.c[]) listUd.toArray(new SimpleSectionedRecyclerViewAdapter.c[listUd.size()]));
        this.f14931f.setAdapter(this.f14933i);
        this.f14931f.setLayoutManager(new LinearLayoutManager(getContext()));
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), 1);
        dividerItemDecoration.a(true);
        this.f14931f.addItemDecoration(dividerItemDecoration);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_sr_remove_prompt_affected_devices, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((Toolbar) view.findViewById(i.toolbar)).setNavigationOnClickListener(new a());
        this.f14931f = (RecyclerView) view.findViewById(i.recycler_view);
        yd();
    }
}
