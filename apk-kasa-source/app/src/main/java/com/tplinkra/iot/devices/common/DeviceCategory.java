package com.tplinkra.iot.devices.common;

import androidx.databinding.library.baseAdapters.BR;
import com.google.android.gms.common.ConnectionResult;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.devices.hub.AbstractHub;
import com.tplinkra.iot.devices.lock.AbstractLock;
import com.tplinkra.iot.devices.meter.AbstractMeter;
import com.tplinkra.iot.devices.monitor.AbstractMonitor;
import com.tplinkra.iot.devices.pump.AbstractPump;
import com.tplinkra.iot.devices.router.AbstractRouter;
import com.tplinkra.iot.devices.sensor.AbstractSensor;
import com.tplinkra.iot.devices.shade.AbstractShade;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.thermostat.AbstractThermostat;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum DeviceCategory {
    DEVICE_DEFAULT(0, "default"),
    DEVICE_ROUTER(1, AbstractRouter.MODULE),
    DEVICE_SMART_ROUTER(2, "smartRouter"),
    DEVICE_HUB(3, AbstractHub.MODULE),
    DEVICE_RANGE_EXTENDER(Integer.valueOf(BR.supportLanguage), "rangeExtender"),
    DEVICE_ON_OFF_LIGHT(301, "onOffLight"),
    DEVICE_DIMMABLE_LIGHT(302, "dimmableLight"),
    DEVICE_COLORED_DIMMABLE_LIGHT(303, "coloredDimmableLight"),
    DEVICE_TUNABLE_WHITE_LIGHT(304, "tunableWhiteLight"),
    DEVICE_LIGHT_BULB(305, "lightBulb"),
    DEVICE_SWITCH(401, "switch"),
    DEVICE_ON_OFF_SWITCH(402, "onOffSwitch"),
    DEVICE_DIMMER_SWITCH(403, "dimmerSwitch"),
    DEVICE_COLOR_DIMMER_SWITCH(404, "colorDimmerSwitch"),
    DEVICE_SMART_PLUG(405, AbstractSmartPlug.MODULE),
    DEVICE_THERMOSTAT(501, AbstractThermostat.MODULE),
    DEVICE_HEATING_COOLING_UNIT(502, "heatingCoolingUnit"),
    DEVICE_ZONE_CONTROLLER(601, "zoneController"),
    DEVICE_SHADE(701, AbstractShade.MODULE),
    DEVICE_WINDOW_COVERING(702, "windowCovering"),
    DEVICE_PUMP(801, AbstractPump.MODULE),
    DEVICE_METER(901, AbstractMeter.MODULE),
    DEVICE_MONITOR(1001, AbstractMonitor.MODULE),
    DEVICE_REMOTE_CONTROL(1101, "remoteControl"),
    DEVICE_ALARM(1201, "alarm"),
    DEVICE_SENSOR(1202, AbstractSensor.MODULE),
    DEVICE_LIGHT_SENSOR(1203, "lightSensor"),
    DEVICE_OCCUPANCY_SENSOR(1204, "occupancySensor"),
    DEVICE_TEMPERATURE_SENSOR(1205, "temperatureSensor"),
    DEVICE_PRESSURE_SENSOR(1206, "pressureSensor"),
    DEVICE_FLOW_SENSOR(1207, "flowSensor"),
    DEVICE_HUMIDITY_SENSOR(1208, "humiditySensor"),
    DEVICE_MOTION_SENSOR(1209, "motionSensor"),
    DEVICE_CONTACT_SENSOR(1210, "contactSensor"),
    DEVICE_DOOR_LOCK(1301, "doorLock"),
    DEVICE_LOCK(1302, AbstractLock.MODULE),
    DEVICE_CAMERA(1401, "camera"),
    DEVICE_OUTDOOR_CAMERA(1402, "outdoorCamera");

    private static Map<Integer, DeviceCategory> idToCategoryMap;
    private static Map<String, DeviceCategory> valueToCategoryMap;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Integer f72849id;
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
                throw new ExceptionInInitializerError(String.format("Device category value %d not unique", deviceCategory2.f72849id));
            }
            map2.put(deviceCategory2.getId(), deviceCategory2);
        }
        idToCategoryMap = Collections.unmodifiableMap(map2);
        JsonUtils.m(DeviceCategory.class, Serializer.class);
    }

    DeviceCategory(Integer num, String str) {
        this.f72849id = num;
        this.value = str;
    }

    public static DeviceCategory[] allSensors() {
        return new DeviceCategory[]{DEVICE_ALARM, DEVICE_SENSOR, DEVICE_LIGHT_SENSOR, DEVICE_OCCUPANCY_SENSOR, DEVICE_TEMPERATURE_SENSOR, DEVICE_PRESSURE_SENSOR, DEVICE_FLOW_SENSOR, DEVICE_HUMIDITY_SENSOR, DEVICE_MOTION_SENSOR, DEVICE_CONTACT_SENSOR};
    }

    public static DeviceCategory fromId(Integer num) {
        DeviceCategory deviceCategory = idToCategoryMap.get(num);
        if (deviceCategory != null) {
            return deviceCategory;
        }
        throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), String.format("device category %d not defined", num));
    }

    public static DeviceCategory fromValue(String str) throws IOTRuntimeException {
        DeviceCategory deviceCategoryValueOf = valueToCategoryMap.get(str);
        if (deviceCategoryValueOf == null) {
            try {
                deviceCategoryValueOf = valueOf(str);
            } catch (Exception unused) {
            }
        }
        if (deviceCategoryValueOf != null) {
            return deviceCategoryValueOf;
        }
        throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), String.format("device category %s not defined", str));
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
        return this.f72849id;
    }

    public DeviceCategory getNormalizedCategory() {
        if (Utils.n(this.f72849id, 1, 100)) {
            return DEVICE_SMART_ROUTER;
        }
        if (Utils.n(this.f72849id, 101, 200)) {
            return DEVICE_RANGE_EXTENDER;
        }
        if (Utils.n(this.f72849id, 301, 400)) {
            return DEVICE_LIGHT_BULB;
        }
        if (Utils.n(this.f72849id, 401, 500)) {
            return DEVICE_SWITCH;
        }
        if (Utils.n(this.f72849id, 501, 600)) {
            return this;
        }
        if (Utils.n(this.f72849id, 601, 700)) {
            return DEVICE_ZONE_CONTROLLER;
        }
        if (Utils.n(this.f72849id, 701, 800)) {
            return DEVICE_SHADE;
        }
        if (Utils.n(this.f72849id, 801, Integer.valueOf(TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS))) {
            return DEVICE_PUMP;
        }
        if (Utils.n(this.f72849id, 901, 1000)) {
            return DEVICE_METER;
        }
        if (Utils.n(this.f72849id, 1001, 1100)) {
            return DEVICE_PUMP;
        }
        if (Utils.n(this.f72849id, 1201, 1300) || Utils.n(this.f72849id, 1301, 1400)) {
            return this;
        }
        Utils.n(this.f72849id, 1401, Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED));
        return this;
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
