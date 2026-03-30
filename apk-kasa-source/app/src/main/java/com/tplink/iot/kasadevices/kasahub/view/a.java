package com.tplink.iot.kasadevices.kasahub.view;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DeviceSections.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f42548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, AtomicInteger> f42549b = new LinkedHashMap();

    public a(Resources resources) {
        this.f42548a = resources;
    }

    private void a(String str) {
        if (this.f42549b.containsKey(str)) {
            this.f42549b.get(str).incrementAndGet();
        } else {
            this.f42549b.put(str, new AtomicInteger(1));
        }
    }

    private void c(od.k kVar) {
        String strD = d(kVar.getData());
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        a(strD);
    }

    private String d(AddDeviceViewType addDeviceViewType) {
        return (AddDeviceViewType.DEVICE_SMART_SENSOR_T100 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SENSOR_T110 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SENSOR_T300 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SENSOR_T310 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SENSOR_T315 == addDeviceViewType) ? this.f42548a.getString(R.string.smart_sensor_tapo) : (AddDeviceViewType.DEVICE_SMART_SENSOR_S200B == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SENSOR_S200D == addDeviceViewType) ? this.f42548a.getString(R.string.smart_switch) : (AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110 == addDeviceViewType) ? this.f42548a.getString(R.string.smart_thermostat) : "";
    }

    public List<SimpleSectionedRecyclerViewAdapter.c> b() {
        ArrayList arrayList = new ArrayList(this.f42549b.keySet());
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList2.add(new SimpleSectionedRecyclerViewAdapter.c(i11, (CharSequence) arrayList.get(i12)));
            i11 += this.f42549b.get(arrayList.get(i12)).get();
        }
        return arrayList2;
    }

    public void e(List<od.k> list) {
        this.f42549b.clear();
        Iterator<od.k> it = list.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }
}
