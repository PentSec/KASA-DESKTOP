package com.tplink.hellotp.features.device.devicepicker;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.filter.DeviceListFilter;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;
import com.tplink.hellotp.util.o;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class ConditionDevicePickerFragment extends AbstractDevicePickerFragment<DeviceContext> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private DeviceListFilter f15253w;

    private void Ed() {
        this.f15253w = (DeviceListFilter) o.c(getArguments(), "EXTRA_DEVICE_LIST_FILTER", DeviceListFilter.class);
    }

    @Nullable
    private RuleBuildingType Gd() {
        if (getArguments() == null) {
            return null;
        }
        return RuleBuildingType.valueOf(getArguments().getString("EXTRA_RULE_BUILDING_TYPE"));
    }

    private String Ld() {
        return getArguments() == null ? "" : getArguments().getString("EXTRAS_TITLE_TEXT", "");
    }

    public static ConditionDevicePickerFragment Od(String str, String str2, RuleBuildingType ruleBuildingType, DeviceListFilter deviceListFilter) {
        Bundle bundle = new Bundle();
        if (deviceListFilter != null) {
            o.g(bundle, "EXTRA_DEVICE_LIST_FILTER", deviceListFilter);
        }
        if (ruleBuildingType != null) {
            bundle.putString("EXTRA_RULE_BUILDING_TYPE", ruleBuildingType.getValue());
        }
        bundle.putString("EXTRAS_TITLE_TEXT", str2);
        bundle.putString("EXTRA_ITEM_ID", str);
        ConditionDevicePickerFragment conditionDevicePickerFragment = new ConditionDevicePickerFragment();
        conditionDevicePickerFragment.setArguments(bundle);
        return conditionDevicePickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new SensorPickerListAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    protected void Dd() {
        super.Dd();
        if (this.f15240f != null) {
            this.f15240f.setTitle(Ld());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Ed();
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<a> td(List<DeviceContext> list) {
        RuleBuildingType ruleBuildingTypeGd = Gd();
        this.f15244o = new ArrayList();
        for (DeviceContext deviceContext : list) {
            a aVarC = a.c(deviceContext, this.f15247r);
            aVarC.w(a.m(deviceContext, ruleBuildingTypeGd));
            this.f15244o.add(aVarC);
        }
        return this.f15244o;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    List<DeviceContext> ud() {
        List<DeviceContext> savedDevices = this.f21517a.c().getSavedDevices();
        DeviceListFilter deviceListFilter = this.f15253w;
        return deviceListFilter != null ? deviceListFilter.filter(savedDevices) : savedDevices;
    }
}
