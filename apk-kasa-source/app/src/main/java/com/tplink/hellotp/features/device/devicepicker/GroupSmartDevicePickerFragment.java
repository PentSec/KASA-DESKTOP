package com.tplink.hellotp.features.device.devicepicker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.hellotp.features.device.DeviceSections;
import com.tplink.hellotp.features.device.base.BaseDeviceSectionedAdapter;
import com.tplink.hellotp.features.device.filter.DeviceListFilter;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.hellotp.util.o;
import com.tplinkra.devicegroups.model.DeviceGroup;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lh.c;
import lh.d;
import u7.j;
import u7.p;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class GroupSmartDevicePickerFragment extends AbstractDevicePickerFragment<Object> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SimpleSectionedRecyclerViewAdapter f15262w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private DeviceListFilter f15263x;

    private void Ed() {
        this.f15263x = (DeviceListFilter) o.c(getArguments(), "EXTRA_DEVICE_LIST_FILTER", DeviceListFilter.class);
    }

    @Nullable
    private RuleBuildingType Gd() {
        if (getArguments() == null) {
            return null;
        }
        return RuleBuildingType.valueOf(getArguments().getString("EXTRA_RULE_BUILDING_TYPE"));
    }

    private List<DeviceContext> Ld() {
        List<DeviceContext> savedDevices = this.f21517a.c().getSavedDevices();
        DeviceListFilter deviceListFilter = this.f15263x;
        return deviceListFilter != null ? deviceListFilter.filter(savedDevices) : savedDevices;
    }

    private List<DeviceGroup> Od() {
        List<DeviceGroup> listF = ((d) this.f21517a.h().get(d.class)).f();
        Collections.sort(listF, new c());
        return listF;
    }

    private List<DeviceType> Sd() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : ud()) {
            if (obj instanceof DeviceGroup) {
                arrayList.add(DeviceType.GROUPS);
            } else if (obj instanceof DeviceContext) {
                arrayList.add(DeviceType.getDeviceTypeFrom((DeviceContext) obj));
            }
        }
        return arrayList;
    }

    public static GroupSmartDevicePickerFragment Wd(String str, @Nullable RuleBuildingType ruleBuildingType, DeviceListFilter deviceListFilter) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ITEM_ID", str);
        if (deviceListFilter != null) {
            o.g(bundle, "EXTRA_DEVICE_LIST_FILTER", deviceListFilter);
        }
        if (ruleBuildingType != null) {
            bundle.putString("EXTRA_RULE_BUILDING_TYPE", ruleBuildingType.getValue());
        }
        GroupSmartDevicePickerFragment groupSmartDevicePickerFragment = new GroupSmartDevicePickerFragment();
        groupSmartDevicePickerFragment.setArguments(bundle);
        return groupSmartDevicePickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new GroupSmartDevicePickerListAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    public void Dd() {
        super.Dd();
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setTitle(p.smart_action_select_device_or_group_title);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Ed();
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        DeviceSections deviceSections = new DeviceSections(getActivity().getResources());
        deviceSections.j(Sd());
        List<SimpleSectionedRecyclerViewAdapter.c> listA = deviceSections.a();
        if (this.f15262w == null) {
            this.f15262w = new BaseDeviceSectionedAdapter(getActivity(), j.view_device_header_list_item, this.f15243k);
        }
        this.f15262w.r((SimpleSectionedRecyclerViewAdapter.c[]) listA.toArray(new SimpleSectionedRecyclerViewAdapter.c[listA.size()]));
        this.f15262w.notifyDataSetChanged();
        this.f15241g.setAdapter(this.f15262w);
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<a> td(List<Object> list) {
        a aVarB;
        this.f15244o = new ArrayList();
        RuleBuildingType ruleBuildingTypeGd = Gd();
        for (Object obj : list) {
            if (obj instanceof DeviceGroup) {
                aVarB = a.b((DeviceGroup) obj, getContext());
            } else if (obj instanceof DeviceContext) {
                DeviceContext deviceContext = (DeviceContext) obj;
                a aVarC = a.c(deviceContext, this.f15247r);
                aVarC.w(a.m(deviceContext, ruleBuildingTypeGd));
                aVarB = aVarC;
            } else {
                aVarB = null;
            }
            if (aVarB != null) {
                this.f15244o.add(aVarB);
            }
        }
        return this.f15244o;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<Object> ud() {
        ArrayList arrayList = new ArrayList();
        List<DeviceGroup> listOd = Od();
        List<DeviceContext> listLd = Ld();
        arrayList.addAll(listOd);
        arrayList.addAll(listLd);
        return arrayList;
    }
}
