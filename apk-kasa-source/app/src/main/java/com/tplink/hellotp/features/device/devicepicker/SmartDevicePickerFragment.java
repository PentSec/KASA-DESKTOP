package com.tplink.hellotp.features.device.devicepicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.device.filter.AbstractDeviceListFilter;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.j;
import u7.p;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class SmartDevicePickerFragment extends AbstractDevicePickerFragment<DeviceContext> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SimpleSectionedRecyclerViewAdapter f15268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AbstractDeviceListFilter f15269x;

    public static SmartDevicePickerFragment Ed(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ITEM_ID", str);
        SmartDevicePickerFragment smartDevicePickerFragment = new SmartDevicePickerFragment();
        smartDevicePickerFragment.setArguments(bundle);
        return smartDevicePickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new SmartDevicePickerListAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    public void Dd() {
        super.Dd();
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setTitle(p.device_picker_title);
        }
    }

    public void Gd(AbstractDeviceListFilter abstractDeviceListFilter) {
        this.f15269x = abstractDeviceListFilter;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        DeviceSections deviceSections = new DeviceSections(getActivity().getResources());
        deviceSections.i(ud());
        List<SimpleSectionedRecyclerViewAdapter.c> listA = deviceSections.a();
        if (this.f15268w == null) {
            this.f15268w = new BaseDeviceSectionedAdapter(getActivity(), j.view_device_header_list_item, this.f15243k);
        }
        this.f15268w.r((SimpleSectionedRecyclerViewAdapter.c[]) listA.toArray(new SimpleSectionedRecyclerViewAdapter.c[listA.size()]));
        this.f15268w.notifyDataSetChanged();
        this.f15241g.setAdapter(this.f15268w);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<a> td(List<DeviceContext> list) {
        this.f15244o = new ArrayList();
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            this.f15244o.add(a.c(it.next(), this.f15247r));
        }
        return this.f15244o;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<DeviceContext> ud() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("IOT.SMARTPLUGSWITCH");
        arrayList.add("IOT.SMARTBULB");
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT);
        arrayList.add("IOT.RANGEEXTENDER.SMARTPLUG");
        List<DeviceContext> listA = this.f21517a.c().A(arrayList);
        AbstractDeviceListFilter abstractDeviceListFilter = this.f15269x;
        return abstractDeviceListFilter != null ? abstractDeviceListFilter.filter(listA) : listA;
    }
}
