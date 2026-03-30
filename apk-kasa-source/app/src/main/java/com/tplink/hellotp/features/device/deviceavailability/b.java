package com.tplink.hellotp.features.device.deviceavailability;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import od.AddDeviceViewModel;
import u7.p;

/* JADX INFO: compiled from: AddDeviceSections.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f14725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, AtomicInteger> f14726b = new LinkedHashMap();

    public b(Resources resources) {
        this.f14725a = resources;
    }

    private void a(String str) {
        if (this.f14726b.containsKey(str)) {
            this.f14726b.get(str).incrementAndGet();
        } else {
            this.f14726b.put(str, new AtomicInteger(1));
        }
    }

    private void c(AddDeviceViewModel addDeviceViewModel) {
        String strD = d(addDeviceViewModel.getData());
        if (TextUtils.isEmpty(strD)) {
            return;
        }
        a(strD);
    }

    private String d(AddDeviceViewType addDeviceViewType) {
        return (AddDeviceViewType.DEVICE_SMART_PLUG == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_PLUG_MINI == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_PLUG_MINI_KP125 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_PLUG_EP25 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_POWER_STRIP == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_PLUG_KP125M == addDeviceViewType) ? this.f14725a.getString(p.indoor_plug) : (AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG == addDeviceViewType || AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET == addDeviceViewType || AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A == addDeviceViewType || AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M == addDeviceViewType) ? this.f14725a.getString(p.outdoor_plug) : (AddDeviceViewType.DEVICE_SMART_SWITCH == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_HS200 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES == addDeviceViewType || AddDeviceViewType.DEViCE_SMART_SWITCH_KS200 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_KS205 == addDeviceViewType) ? this.f14725a.getString(p.smart_switch) : (AddDeviceViewType.DEVICE_SMART_DIMMER_HS220 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_HS220 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_DIMMER_KS230 == addDeviceViewType || AddDeviceViewType.DEViCE_SMART_DIMMER_KS220 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_KS225 == addDeviceViewType || AddDeviceViewType.DEVICE_SMART_SWITCH_KS240 == addDeviceViewType) ? this.f14725a.getString(p.kasa_smart_switch_dimmer) : "";
    }

    public List<SimpleSectionedRecyclerViewAdapter.c> b() {
        ArrayList arrayList = new ArrayList(this.f14726b.keySet());
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            arrayList2.add(new SimpleSectionedRecyclerViewAdapter.c(i11, (CharSequence) arrayList.get(i12)));
            i11 += this.f14726b.get(arrayList.get(i12)).get();
        }
        return arrayList2;
    }

    public void e(List<AddDeviceViewModel> list) {
        this.f14726b.clear();
        Iterator<AddDeviceViewModel> it = list.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }
}
