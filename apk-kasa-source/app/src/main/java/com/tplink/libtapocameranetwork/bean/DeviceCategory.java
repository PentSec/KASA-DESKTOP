package com.tplink.libtapocameranetwork.bean;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.tplink.libtapocameranetwork.util.JsonUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum DeviceCategory {
    DEVICE_DEFAULT(0, "default"),
    DEVICE_CAMERA(1401, "camera");

    private static Map<Integer, DeviceCategory> idToCategoryMap;
    private static Map<String, DeviceCategory> valueToCategoryMap;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Integer f66761id;
    private String value;

    public static class Deserializer implements g<DeviceCategory> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public DeviceCategory deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            return DeviceCategory.fromValue(hVar.j());
        }
    }

    public static class Serializer implements n<DeviceCategory> {
        @Override // com.google.gson.n
        public h serialize(DeviceCategory deviceCategory, Type type, m mVar) {
            return new l(deviceCategory.value());
        }
    }

    static {
        HashMap map = new HashMap();
        for (DeviceCategory deviceCategory : values()) {
            if (map.containsKey(deviceCategory.value())) {
                throw new ExceptionInInitializerError(String.format("Device category value %s not unique", deviceCategory.value));
            }
            map.put(deviceCategory.value(), deviceCategory);
        }
        valueToCategoryMap = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        for (DeviceCategory deviceCategory2 : values()) {
            if (map2.containsKey(deviceCategory2.getId())) {
                throw new ExceptionInInitializerError(String.format("Device category value %d not unique", deviceCategory2.f66761id));
            }
            map2.put(deviceCategory2.getId(), deviceCategory2);
        }
        idToCategoryMap = Collections.unmodifiableMap(map2);
        JsonUtils.g(DeviceCategory.class, Serializer.class);
    }

    DeviceCategory(Integer num, String str) {
        this.f66761id = num;
        this.value = str;
    }

    public static DeviceCategory fromId(Integer num) {
        DeviceCategory deviceCategory = idToCategoryMap.get(num);
        if (deviceCategory != null) {
            return deviceCategory;
        }
        throw new RuntimeException(String.format("device category %d not defined", num));
    }

    public static DeviceCategory fromValue(String str) throws RuntimeException {
        DeviceCategory deviceCategory = valueToCategoryMap.get(str);
        if (deviceCategory != null) {
            return deviceCategory;
        }
        throw new RuntimeException(String.format("device category %s not defined", str));
    }

    public static List<Long> getDeviceCategoryIds(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(fromValue(it.next()).getId().intValue()));
        }
        return arrayList;
    }

    public static List<String> getDeviceCategoryValues(List<Long> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(fromId(Integer.valueOf(it.next().intValue())).value());
        }
        return arrayList;
    }

    public Integer getId() {
        return this.f66761id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
