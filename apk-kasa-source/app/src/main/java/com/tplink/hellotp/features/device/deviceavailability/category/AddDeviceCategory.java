package com.tplink.hellotp.features.device.deviceavailability.category;

import kotlin.Metadata;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: AddDeviceCategory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "", "(Ljava/lang/String;I)V", "getPrimaryDisplayStringResId", "", "getPrimaryImageResId", "isSupportDividerSection", "", "WORKS_WITH_KASA", "WORKS_WITH_KASA_INTRODUCTION", "DOOR_BELL", "IP_CAMERA", "SMART_PLUG", "SMART_BULB", "SMART_SWITCH", "SMART_ROUTER", "RANGE_EXTENDER", "SENSOR", "SMART_HUB", "SMART_THERMOSTAT", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AddDeviceCategory {
    WORKS_WITH_KASA,
    WORKS_WITH_KASA_INTRODUCTION,
    DOOR_BELL,
    IP_CAMERA,
    SMART_PLUG,
    SMART_BULB,
    SMART_SWITCH,
    SMART_ROUTER,
    RANGE_EXTENDER,
    SENSOR,
    SMART_HUB,
    SMART_THERMOSTAT;

    /* JADX INFO: compiled from: AddDeviceCategory.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14748a;

        static {
            int[] iArr = new int[AddDeviceCategory.values().length];
            try {
                iArr[AddDeviceCategory.DOOR_BELL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddDeviceCategory.IP_CAMERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AddDeviceCategory.SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AddDeviceCategory.SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AddDeviceCategory.SMART_SWITCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AddDeviceCategory.SMART_ROUTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AddDeviceCategory.RANGE_EXTENDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AddDeviceCategory.SENSOR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AddDeviceCategory.SMART_HUB.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AddDeviceCategory.SMART_THERMOSTAT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f14748a = iArr;
        }
    }

    public final int getPrimaryDisplayStringResId() {
        switch (a.f14748a[ordinal()]) {
            case 1:
                return p.door_bell;
            case 2:
                return p.ip_cameras;
            case 3:
                return p.smart_plugs;
            case 4:
                return p.smart_lights;
            case 5:
                return p.smart_switches;
            case 6:
                return p.smart_router;
            case 7:
                return p.range_extenders;
            case 8:
                return p.smart_sensors;
            case 9:
                return p.iot_hubs;
            case 10:
                return p.smart_thermostats;
            default:
                return p.text_unknown_uppercase;
        }
    }

    public final int getPrimaryImageResId() {
        switch (a.f14748a[ordinal()]) {
            case 1:
                return h.ic_kasa_doorbell;
            case 2:
                return h.ic_kasa_camera;
            case 3:
                return h.ic_kasa_plug;
            case 4:
                return h.ic_kasa_bulb;
            case 5:
                return h.ic_kasa_switch;
            case 6:
                return h.ic_kasa_smart_router;
            case 7:
                return h.ic_kasa_range_extender;
            case 8:
                return h.ic_kasa_sensor;
            case 9:
                return h.ic_kasa_hub;
            case 10:
                return h.ic_kasa_thermostat;
            default:
                return p.text_unknown_uppercase;
        }
    }

    public final boolean isSupportDividerSection() {
        int i11 = a.f14748a[ordinal()];
        return i11 == 3 || i11 == 5;
    }
}
