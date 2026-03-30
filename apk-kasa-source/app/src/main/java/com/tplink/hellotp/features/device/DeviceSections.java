package com.tplink.hellotp.features.device;

import android.content.res.Resources;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSections {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map<String, Integer> f12559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static SparseArray<String> f12560e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f12562b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Map<String, Integer> f12561a = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.DeviceSections.2
        {
            String value = DeviceType.SMART_PLUG.getValue();
            int i11 = p.smart_plugs_uppercase;
            put(value, Integer.valueOf(i11));
            put(DeviceType.SMART_PLUG_MINI.getValue(), Integer.valueOf(i11));
            String value2 = DeviceType.SMART_SWITCH.getValue();
            int i12 = p.smart_switches_uppercase;
            put(value2, Integer.valueOf(i12));
            put(DeviceType.SMART_DIMMER.getValue(), Integer.valueOf(i12));
            String value3 = DeviceType.SMART_BULB.getValue();
            int i13 = p.smart_lighting_uppercase;
            put(value3, Integer.valueOf(i13));
            put(DeviceType.IOT_ROUTER_SMART_BULB.getValue(), Integer.valueOf(i13));
            put(DeviceType.RANGE_EXTENDER.getValue(), Integer.valueOf(p.range_extenders_uppercase));
            String value4 = DeviceType.SMART_ROUTER.getValue();
            int i14 = p.hubs_and_routers_uppercase;
            put(value4, Integer.valueOf(i14));
            String value5 = DeviceType.CONTACT_SENSOR.getValue();
            int i15 = p.smart_sensors_uppercase;
            put(value5, Integer.valueOf(i15));
            put(DeviceType.MOTION_SENSOR.getValue(), Integer.valueOf(i15));
            put(DeviceType.DOOR_LOCK.getValue(), Integer.valueOf(i15));
            put(DeviceType.EXTENDER_SMART_PLUG.getValue(), Integer.valueOf(p.wifi_extender_uppercase));
            put(DeviceType.IP_CAMERA.getValue(), Integer.valueOf(p.ip_cameras_uppercase));
            put(DeviceType.HUB.getValue(), Integer.valueOf(i14));
            put(DeviceType.GROUPS.getValue(), Integer.valueOf(p.groups_type));
            put(DeviceType.UNKNOWN.getValue(), 0);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ConcurrentMap<Integer, AtomicInteger> f12563c = new ConcurrentHashMap();

    static {
        HashMap<String, Integer> map = new HashMap<String, Integer>() { // from class: com.tplink.hellotp.features.device.DeviceSections.1
            {
                put(DeviceType.GROUPS.getValue(), 0);
                put(DeviceType.SMART_BULB.getValue(), 1);
                put(DeviceType.IOT_ROUTER_SMART_BULB.getValue(), 1);
                put(DeviceType.SMART_PLUG_MINI.getValue(), 2);
                put(DeviceType.SMART_PLUG.getValue(), 2);
                put(DeviceType.SMART_SWITCH.getValue(), 3);
                put(DeviceType.SMART_DIMMER.getValue(), 3);
                put(DeviceType.EXTENDER_SMART_PLUG.getValue(), 4);
                put(DeviceType.CONTACT_SENSOR.getValue(), 5);
                put(DeviceType.MOTION_SENSOR.getValue(), 5);
                put(DeviceType.DOOR_LOCK.getValue(), 5);
                put(DeviceType.IP_CAMERA.getValue(), 6);
                put(DeviceType.SMART_ROUTER.getValue(), 7);
                put(DeviceType.HUB.getValue(), 7);
                put(DeviceType.RANGE_EXTENDER.getValue(), 8);
                put(DeviceType.GOOGLE_ASSISTANT.getValue(), 9);
                put(DeviceType.UNKNOWN.getValue(), Integer.MAX_VALUE);
            }
        };
        f12559d = map;
        f12560e = new SparseArray<>();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            f12560e.put(entry.getValue().intValue(), entry.getKey());
        }
    }

    public DeviceSections(Resources resources) {
        this.f12562b = resources;
    }

    private void b(DeviceType deviceType) {
        int iF = f(deviceType);
        if (iF >= 0) {
            this.f12563c.putIfAbsent(Integer.valueOf(iF), new AtomicInteger(0));
            this.f12563c.get(Integer.valueOf(iF)).incrementAndGet();
        }
    }

    @Nullable
    public static Integer c(DeviceType deviceType) {
        return f12559d.get(deviceType.getValue());
    }

    private int e(String str) {
        Map<String, Integer> map = f12559d;
        Integer num = map.get(str);
        if (num == null) {
            num = map.get(DeviceType.UNKNOWN.getValue());
        }
        return num.intValue();
    }

    private int f(DeviceType deviceType) {
        return e(deviceType.getValue());
    }

    private String h(int i11) {
        return f12560e.get(i11);
    }

    public List<SimpleSectionedRecyclerViewAdapter.c> a() {
        ArrayList arrayList = new ArrayList(this.f12563c.keySet());
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            Integer num = g().get(h(iIntValue));
            arrayList2.add(new SimpleSectionedRecyclerViewAdapter.c(i11, (num.intValue() > 0 ? this.f12562b.getString(num.intValue()) : "UNKNOWN DEVICES").toUpperCase()));
            i11 += this.f12563c.get(Integer.valueOf(iIntValue)).get();
        }
        return arrayList2;
    }

    public int d(DeviceContext deviceContext) {
        Integer num = g().get(DeviceType.getDeviceTypeFrom(deviceContext).getValue());
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    protected Map<String, Integer> g() {
        return this.f12561a;
    }

    public void i(List<DeviceContext> list) {
        this.f12563c.clear();
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            b(DeviceType.getDeviceTypeFrom(it.next()));
        }
    }

    public void j(List<DeviceType> list) {
        this.f12563c.clear();
        Iterator<DeviceType> it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }
}
