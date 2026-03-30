package com.tplink.hellotp.model;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.events.EventConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public enum DeviceType {
    RANGE_EXTENDER("RANGE_EXTENDER"),
    SMART_PLUG("SMART_PLUG"),
    SMART_SWITCH("SMART_SWITCH"),
    SMART_BULB("SMART_BULB"),
    SMART_PLUG_MINI("SMART_PLUG_MINI"),
    SMART_ROUTER("SMART_ROUTER"),
    SMART_DIMMER("SMART_DIMMER"),
    CONTACT_SENSOR("CONTACT_SENSOR"),
    MOTION_SENSOR("MOTION_SENSOR"),
    DOOR_LOCK("DOOR_LOCK"),
    IOT_ROUTER_SMART_BULB("IOT_ROUTER_SMART_BULB"),
    AMAZON_ALEXA("AMAZON_ALEXA"),
    GOOGLE_ASSISTANT("GOOGLE_ASSISTANT"),
    SAMSUNG_SMARTTHINGS("SAMSUNG_SMARTTHINGS"),
    EXTENDER_SMART_PLUG("EXTENDER_SMART_PLUG"),
    IP_CAMERA("IP_CAMERA"),
    GROUPS("GROUPS"),
    HUB("HUB"),
    IFTTT("IFTTT"),
    THERMOSTAT("THERMOSTAT"),
    UNKNOWN(EventConstants.Device.NAME_UNKNOWN);

    private String value;
    private static final Map<b, DeviceType> DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = new HashMap<b, DeviceType>() { // from class: com.tplink.hellotp.model.DeviceType.1
        {
            b bVar = new b("IOT.SMARTPLUGSWITCH", null);
            DeviceType deviceType = DeviceType.SMART_PLUG;
            put(bVar, deviceType);
            b bVar2 = new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP105);
            DeviceType deviceType2 = DeviceType.SMART_PLUG_MINI;
            put(bVar2, deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP115), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP10), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP125), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.EP25), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS103), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS105), deviceType2);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP100), deviceType2);
            b bVar3 = new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200);
            DeviceType deviceType3 = DeviceType.SMART_SWITCH;
            put(bVar3, deviceType3);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS200_V2), deviceType3);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200M), deviceType3);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS210), deviceType3);
            b bVar4 = new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220);
            DeviceType deviceType4 = DeviceType.SMART_DIMMER;
            put(bVar4, deviceType4);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), deviceType4);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), deviceType4);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), deviceType4);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), deviceType4);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES10), deviceType3);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS200), deviceType3);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405), deviceType);
            put(new b("IOT.SMARTBULB", null), DeviceType.SMART_BULB);
            put(new b("IOT.RANGEEXTENDER", null), DeviceType.RANGE_EXTENDER);
            put(new b("IOT.RANGEEXTENDER.SMARTPLUG", null), DeviceType.EXTENDER_SMART_PLUG);
            put(new b("IOT.ROUTER", null), DeviceType.SMART_ROUTER);
            put(new b(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR, null), DeviceType.MOTION_SENSOR);
            put(new b(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR, null), DeviceType.CONTACT_SENSOR);
            put(new b(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK, null), DeviceType.DOOR_LOCK);
            b bVar5 = new b(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT, null);
            DeviceType deviceType5 = DeviceType.IOT_ROUTER_SMART_BULB;
            put(bVar5, deviceType5);
            put(new b(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT, null), deviceType5);
            put(new b(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT, null), deviceType5);
            put(new b(DeviceRegistry.IOT_CAMERA, null), DeviceType.IP_CAMERA);
            put(new b(DeviceRegistry.IOT_HUB, null), DeviceType.HUB);
            put(new b(null, null), DeviceType.UNKNOWN);
        }
    };
    private static final Map<b, DeviceType> VIRTUAL_TO_REAL_DEVICE_DISPLAY_TYPE_LOOKUP_TABLE = new HashMap<b, DeviceType>() { // from class: com.tplink.hellotp.model.DeviceType.2
        {
            b bVar = new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.RangeExtender.RE270K);
            DeviceType deviceType = DeviceType.EXTENDER_SMART_PLUG;
            put(bVar, deviceType);
            put(new b("IOT.SMARTPLUGSWITCH", DeviceRegistry.RangeExtender.RE370K), deviceType);
            put(new b(null, null), DeviceType.UNKNOWN);
        }
    };
    private static final Set<String> MODEL_FILTER_LIST = new HashSet<String>() { // from class: com.tplink.hellotp.model.DeviceType.3
        {
            add(DeviceRegistry.SmartPlug.KP105);
            add(DeviceRegistry.SmartPlug.KP115);
            add(DeviceRegistry.SmartPlug.EP10);
            add(DeviceRegistry.SmartPlug.KP125);
            add(DeviceRegistry.SmartPlug.EP25);
            add(DeviceRegistry.SmartPlug.HS103);
            add(DeviceRegistry.SmartPlug.HS105);
            add(DeviceRegistry.SmartPlug.KP100);
            add(DeviceRegistry.SmartPlug.HS200);
            add(DeviceRegistry.SmartPlug.HS200_V2);
            add(DeviceRegistry.SmartPlug.KS200M);
            add(DeviceRegistry.SmartPlug.HS210);
            add(DeviceRegistry.SmartPlug.HS220);
            add(DeviceRegistry.SmartPlug.KS220);
            add(DeviceRegistry.SmartPlug.KS230);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.ES10);
            add(DeviceRegistry.SmartPlug.KS200);
            add(DeviceRegistry.SmartPlug.KP405);
        }
    };
    private static final Set<String> VIRTUAL_MODEL_FILTER_LIST = new HashSet<String>() { // from class: com.tplink.hellotp.model.DeviceType.4
        {
            add(DeviceRegistry.RangeExtender.RE270K);
            add(DeviceRegistry.RangeExtender.RE370K);
        }
    };

    public static class Query {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f21631a;

        private Query(boolean z11) {
            this.f21631a = z11;
        }

        public static Query getDefault() {
            return new Query(true);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21632a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f21632a = iArr;
            try {
                iArr[DeviceType.CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21632a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21632a[DeviceType.DOOR_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21632a[DeviceType.RANGE_EXTENDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f21632a[DeviceType.SMART_BULB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f21632a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f21632a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f21632a[DeviceType.SMART_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f21632a[DeviceType.SMART_PLUG_MINI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f21632a[DeviceType.SMART_PLUG.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f21632a[DeviceType.SMART_ROUTER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f21632a[DeviceType.IP_CAMERA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f21632a[DeviceType.SMART_DIMMER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f21632a[DeviceType.GROUPS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f21632a[DeviceType.HUB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f21632a[DeviceType.THERMOSTAT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f21634b;

        b(String str, String str2) {
            this.f21633a = str;
            this.f21634b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            String str = this.f21633a;
            if (str == null ? bVar.f21633a != null : !str.equals(bVar.f21633a)) {
                return false;
            }
            String str2 = this.f21634b;
            String str3 = bVar.f21634b;
            return str2 != null ? str2.equals(str3) : str3 == null;
        }

        public int hashCode() {
            String str = this.f21633a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f21634b;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
    }

    DeviceType(String str) {
        this.value = str;
    }

    private static String filterModels(String str) {
        if (MODEL_FILTER_LIST.contains(str)) {
            return str;
        }
        return null;
    }

    private static String filterVirtualModels(String str) {
        if (VIRTUAL_MODEL_FILTER_LIST.contains(str)) {
            return str;
        }
        return null;
    }

    @NonNull
    public static DeviceType fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        for (DeviceType deviceType : values()) {
            if (deviceType.getValue().equalsIgnoreCase(str)) {
                return deviceType;
            }
        }
        return UNKNOWN;
    }

    @NonNull
    public static DeviceType getDeviceTypeFrom(DeviceContext deviceContext) {
        return deviceContext == null ? UNKNOWN : getDeviceTypeFrom(deviceContext.getDeviceType(), sanitizeForCoreModelString(deviceContext.getModel()));
    }

    @NonNull
    private static DeviceType getRealDeviceTypeFromVirtual(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return UNKNOWN;
        }
        DeviceType deviceType = VIRTUAL_TO_REAL_DEVICE_DISPLAY_TYPE_LOOKUP_TABLE.get(new b(deviceContext.getDeviceType(), filterVirtualModels(deviceContext.getModel())));
        return deviceType != null ? deviceType : UNKNOWN;
    }

    private static String sanitizeForCoreModelString(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.matches(".*\\(.*\\)$")) {
            try {
                return str.substring(0, str.indexOf("("));
            } catch (IndexOutOfBoundsException e11) {
                r.b(DeviceType.class.getSimpleName(), r.d(e11));
            }
        } else if (str.matches(".*\\.V.*$")) {
            try {
                return str.substring(0, str.indexOf("."));
            } catch (IndexOutOfBoundsException e12) {
                r.b(DeviceType.class.getSimpleName(), r.d(e12));
            }
        }
        return str;
    }

    public String getDisplayString(Context context) {
        switch (a.f21632a[ordinal()]) {
            case 1:
                return context.getString(p.contact_sensor);
            case 2:
                return context.getString(p.motion_sensor);
            case 3:
                return context.getString(p.door_lock);
            case 4:
                return context.getString(p.range_extender);
            case 5:
            case 6:
                return context.getString(p.smart_bulb);
            case 7:
                return context.getString(p.wifi_extender);
            case 8:
                return context.getString(p.smart_switch);
            case 9:
                return context.getString(p.smart_plug_mini);
            case 10:
                return context.getString(p.smart_plug);
            case 11:
                return context.getString(p.smart_router);
            case 12:
                return context.getString(p.ip_camera);
            case 13:
                return context.getString(p.smart_dimmer);
            case 14:
                return context.getString(p.groups_type);
            case 15:
                return context.getString(p.smart_hub);
            case 16:
                return context.getString(p.smart_thermostat);
            default:
                return null;
        }
    }

    @Nullable
    public String getPossessiveDisplayString(Context context) {
        switch (a.f21632a[ordinal()]) {
            case 5:
            case 6:
                return context.getString(p.smart_bulb_possessive);
            case 7:
                return context.getString(p.wifi_extender_possessive);
            case 8:
                return context.getString(p.smart_switch_possessive);
            case 9:
                return context.getString(p.smart_plug_mini_possessive);
            case 10:
                return context.getString(p.smart_plug_possessive);
            case 11:
            case 14:
            default:
                return null;
            case 12:
                return context.getString(p.ip_camera_possessive);
            case 13:
                return context.getString(p.smart_dimmer_possessive);
            case 15:
                return "Smart Hub's";
            case 16:
                return "Smart Thermostat's";
        }
    }

    public String getValue() {
        return this.value;
    }

    public static DeviceType getDeviceTypeFrom(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return UNKNOWN;
        }
        if (!baseALIoTDevice.isTapoHub() && !baseALIoTDevice.isTapoRemodelKasaHub()) {
            if (!baseALIoTDevice.isTapoEnergy() && !baseALIoTDevice.isTapoRemodelKasaEnergy()) {
                if (!baseALIoTDevice.isTapoPlug() && !baseALIoTDevice.isTapoProtocolPlug()) {
                    if (baseALIoTDevice.isTapoProtocolSwitch()) {
                        return SMART_SWITCH;
                    }
                    if (baseALIoTDevice.isTapoSensor()) {
                        if (!"S200B".equals(baseALIoTDevice.getDeviceModel()) && !"S200D".equals(baseALIoTDevice.getDeviceModel())) {
                            return CONTACT_SENSOR;
                        }
                        return SMART_SWITCH;
                    }
                    return UNKNOWN;
                }
                return SMART_PLUG;
            }
            return THERMOSTAT;
        }
        return HUB;
    }

    public String getDisplayString(Context context, DeviceContext deviceContext) {
        int i11 = a.f21632a[ordinal()];
        if (i11 == 5) {
            String model = deviceContext.getModel();
            model.hashCode();
            switch (model) {
                case "KL400L5":
                case "KL420L5":
                case "KL430":
                case "KL400L10":
                    return context.getString(p.light_strip);
            }
        }
        if (i11 == 10) {
            String model2 = deviceContext.getModel();
            model2.hashCode();
            if (model2.equals(DeviceRegistry.SmartPlug.HS300)) {
                return context.getString(p.smart_power_strip);
            }
            if (model2.equals(DeviceRegistry.SmartPlug.KP200)) {
                return context.getString(p.smart_outlet);
            }
        }
        return getDisplayString(context);
    }

    @NonNull
    public static DeviceType getDeviceTypeFrom(DeviceContext deviceContext, Query query) {
        if (deviceContext == null) {
            return UNKNOWN;
        }
        String deviceType = deviceContext.getDeviceType();
        String strSanitizeForCoreModelString = sanitizeForCoreModelString(deviceContext.getModel());
        if (query.f21631a) {
            DeviceType realDeviceTypeFromVirtual = getRealDeviceTypeFromVirtual(deviceContext);
            return realDeviceTypeFromVirtual != UNKNOWN ? realDeviceTypeFromVirtual : getDeviceTypeFrom(deviceType, strSanitizeForCoreModelString);
        }
        return getDeviceTypeFrom(deviceType, strSanitizeForCoreModelString);
    }

    @NonNull
    public static DeviceType getDeviceTypeFrom(String str, String str2) {
        DeviceType deviceType = DEVICE_DISPLAY_TYPE_LOOKUP_TABLE.get(new b(str, filterModels(str2)));
        return deviceType != null ? deviceType : UNKNOWN;
    }
}
