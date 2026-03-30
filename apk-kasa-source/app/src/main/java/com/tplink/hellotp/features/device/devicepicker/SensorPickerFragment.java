package com.tplink.hellotp.features.device.devicepicker;

import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;
import wd.a;

/* JADX INFO: loaded from: classes3.dex */
public class SensorPickerFragment extends AbstractDevicePickerFragment<DeviceContext> {
    public static SensorPickerFragment Ed(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_ITEM_ID", str);
        SensorPickerFragment sensorPickerFragment = new SensorPickerFragment();
        sensorPickerFragment.setArguments(bundle);
        return sensorPickerFragment;
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    AbstractDevicePickerAdapter Ad() {
        return new SensorPickerListAdapter(getActivity(), this.f15244o, yd("EXTRA_ITEM_ID"));
    }

    @Override // com.tplink.hellotp.features.device.devicepicker.AbstractDevicePickerFragment
    public void Dd() {
        super.Dd();
        Toolbar toolbar = this.f15240f;
        if (toolbar != null) {
            toolbar.setTitle(p.sensor_picker_title);
        }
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
    public List<DeviceContext> ud() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        return this.f21517a.c().A(arrayList);
    }
}
