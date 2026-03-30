package com.tplink.hellotp.features.device.devicepicker;

import aa.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.DeviceCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationDevicePickerFragment extends AbstractDevicePickerFragment<DeviceContext> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SimpleSectionedRecyclerViewAdapter f15264w;

    private List<DeviceContext> Ed(List<DeviceContext> list) {
        ArrayList arrayList = new ArrayList();
        if (Ld(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK, list)) {
            arrayList.add(a.a(DeviceCategory.DEVICE_LOCK, getActivity()));
        }
        if (Ld(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR, list)) {
            arrayList.add(a.a(DeviceCategory.DEVICE_CONTACT_SENSOR, getActivity()));
        }
        if (Ld(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR, list)) {
            arrayList.add(a.a(DeviceCategory.DEVICE_MOTION_SENSOR, getActivity()));
        }
        if (Ld(DeviceRegistry.IOT_CAMERA, list)) {
            arrayList.add(a.a(DeviceCategory.DEVICE_CAMERA, getActivity()));
        }
        return arrayList;
    }

    private List<DeviceContext> Gd() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        arrayList.add(DeviceRegistry.IOT_CAMERA);
        return this.f21517a.c().A(arrayList);
    }

    private boolean Ld(String str, List<DeviceContext> list) {
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getDeviceType().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static NotificationDevicePickerFragment Od(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ITEM_ID", str);
        NotificationDevicePickerFragment notificationDevicePickerFragment = new NotificationDevicePickerFragment();
        notificationDevicePickerFragment.setArguments(bundle);
        return notificationDevicePickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new NotificationDevicePickerAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    public void Dd() {
        super.Dd();
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setTitle(p.device_picker_title);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f21518b.findViewById(i.divider).setVisibility(8);
        ArrayList arrayList = new ArrayList();
        SimpleSectionedRecyclerViewAdapter.c cVar = new SimpleSectionedRecyclerViewAdapter.c(0, getResources().getString(p.notification_device_types_uppercase));
        SimpleSectionedRecyclerViewAdapter.c cVar2 = new SimpleSectionedRecyclerViewAdapter.c(Ed(Gd()).size(), getResources().getString(p.notification_individual_sensors_uppercase));
        arrayList.add(cVar);
        arrayList.add(cVar2);
        if (this.f15264w == null) {
            this.f15264w = new BaseDeviceSectionedAdapter(getActivity(), j.view_device_header_list_item, this.f15243k);
        }
        this.f15264w.r((SimpleSectionedRecyclerViewAdapter.c[]) arrayList.toArray(new SimpleSectionedRecyclerViewAdapter.c[arrayList.size()]));
        this.f15264w.notifyDataSetChanged();
        this.f15241g.setAdapter(this.f15264w);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<wd.a> td(List<DeviceContext> list) {
        this.f15244o = new ArrayList();
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            this.f15244o.add(wd.a.a(it.next(), this.f15247r));
        }
        return this.f15244o;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<DeviceContext> ud() {
        List<DeviceContext> listEd = Ed(Gd());
        listEd.addAll(Gd());
        return listEd;
    }
}
