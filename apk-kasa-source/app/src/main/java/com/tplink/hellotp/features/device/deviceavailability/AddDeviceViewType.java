package com.tplink.hellotp.features.device.deviceavailability;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import u7.h;
import u7.p;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEVICE_SMART_PLUG' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class AddDeviceViewType {
    private static final /* synthetic */ AddDeviceViewType[] $VALUES;
    public static final AddDeviceViewType AMAZON_ALEXA;
    private static final List<String> AU_LIST;
    public static final AddDeviceViewType DEVICE_CAMERA_DOORBELL;
    public static final AddDeviceViewType DEVICE_CAMERA_HUB;
    public static final AddDeviceViewType DEVICE_CAMERA_HUB_CHILD;
    public static final AddDeviceViewType DEVICE_CAMERA_HUB_CHILD_LITE;
    public static final AddDeviceViewType DEVICE_CAMERA_HUB_LITE;
    public static final AddDeviceViewType DEVICE_CONTACT_SENSOR_100_DISABLED;
    public static final AddDeviceViewType DEVICE_CONTACT_SENSOR_100_ENABLED;
    public static final AddDeviceViewType DEVICE_EXTENDER_SMART_PLUG;
    public static final AddDeviceViewType DEVICE_IFTTT;
    public static final AddDeviceViewType DEVICE_IP_CAMERA;
    public static final AddDeviceViewType DEVICE_LIGHT_STRIP;
    public static final AddDeviceViewType DEVICE_LIGHT_STRIP_400_SERIES;
    public static final AddDeviceViewType DEVICE_LIGHT_STRIP_420_SERIES;
    public static final AddDeviceViewType DEVICE_LIGHT_STRIP_EXTENSION;
    public static final AddDeviceViewType DEVICE_MOTION_SENSOR_100_DISABLED;
    public static final AddDeviceViewType DEVICE_MOTION_SENSOR_100_ENABLED;
    public static final AddDeviceViewType DEVICE_OUTDOOR_CAMERA;
    public static final AddDeviceViewType DEVICE_OUTDOOR_CAMERA_KC420WS;
    public static final AddDeviceViewType DEVICE_OUTDOOR_SMART_PLUG;
    public static final AddDeviceViewType DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET;
    public static final AddDeviceViewType DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A;
    public static final AddDeviceViewType DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M;
    public static final AddDeviceViewType DEVICE_RANGE_EXTENDER;
    public static final AddDeviceViewType DEVICE_SMART_BULB;
    public static final AddDeviceViewType DEVICE_SMART_BULB_200_SERIES;
    public static final AddDeviceViewType DEVICE_SMART_BULB_FILAMENT_SERIES;
    public static final AddDeviceViewType DEVICE_SMART_BULB_LB100_SERIES;
    public static final AddDeviceViewType DEVICE_SMART_DIMMER_HS220;
    public static final AddDeviceViewType DEVICE_SMART_DIMMER_KS220M;
    public static final AddDeviceViewType DEVICE_SMART_DIMMER_KS230;
    public static final AddDeviceViewType DEVICE_SMART_HUB_KH100;
    public static final AddDeviceViewType DEVICE_SMART_INDOOR_POWER_OUTLET;
    public static final AddDeviceViewType DEVICE_SMART_PLUG;
    public static final AddDeviceViewType DEVICE_SMART_PLUG_EP25;
    public static final AddDeviceViewType DEVICE_SMART_PLUG_KP125M;
    public static final AddDeviceViewType DEVICE_SMART_PLUG_MINI;
    public static final AddDeviceViewType DEVICE_SMART_PLUG_MINI_KP125;
    public static final AddDeviceViewType DEVICE_SMART_PLUG_TWO_OUTLET;
    public static final AddDeviceViewType DEVICE_SMART_POWER_STRIP;
    public static final AddDeviceViewType DEVICE_SMART_ROUTER;
    public static final AddDeviceViewType DEVICE_SMART_ROUTER_CONFIGURED;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_S200B;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_S200D;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_T100;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_T110;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_T300;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_T310;
    public static final AddDeviceViewType DEVICE_SMART_SENSOR_T315;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_210_SERIES;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_HS200;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_HS220;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_KS205;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_KS225;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_KS240;
    public static final AddDeviceViewType DEVICE_SMART_SWITCH_WITH_SENSOR;
    public static final AddDeviceViewType DEVICE_SMART_THERMOSTAT_KE100;
    public static final AddDeviceViewType DEVICE_SMART_THERMOSTAT_KE110;
    public static final AddDeviceViewType DEVICE_SPOT_CAMERA;
    public static final AddDeviceViewType DEVICE_SPOT_PAN_TILT_CAMERA;
    public static final AddDeviceViewType DEViCE_SMART_DIMMER_KS220;
    public static final AddDeviceViewType DEViCE_SMART_SWITCH_KS200;
    private static final List<String> FR_LIST;
    public static final AddDeviceViewType GOOGLE_ASSISTANT;
    private static final List<String> IT_LIST;
    private static final List<String> JP_LIST;
    public static final AddDeviceViewType SAMSUNG_SMARTTHINGS;
    public static final AddDeviceViewType THIRD_PARTY_CONTACT_SENSOR;
    public static final AddDeviceViewType THIRD_PARTY_DOOR_LOCK;
    public static final AddDeviceViewType THIRD_PARTY_MOTION_SENSOR;
    public static final AddDeviceViewType THIRD_PARTY_SMART_BULB;
    private static final List<String> UK_LIST;
    private static final List<String> US_LIST;
    private DeviceType deviceType;
    private String model;
    private String value;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f14676b;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f14676b = iArr;
            try {
                iArr[DeviceType.SMART_PLUG_MINI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14676b[DeviceType.SMART_DIMMER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14676b[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14676b[DeviceType.SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14676b[DeviceType.SMART_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14676b[DeviceType.SMART_SWITCH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14676b[DeviceType.IP_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[AddDeviceViewType.values().length];
            f14675a = iArr2;
            try {
                iArr2[AddDeviceViewType.DEVICE_SMART_POWER_STRIP.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CAMERA_HUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CAMERA_HUB_LITE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SPOT_CAMERA.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_LIGHT_STRIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f14675a[AddDeviceViewType.AMAZON_ALEXA.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f14675a[AddDeviceViewType.GOOGLE_ASSISTANT.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f14675a[AddDeviceViewType.SAMSUNG_SMARTTHINGS.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_IFTTT.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f14675a[AddDeviceViewType.THIRD_PARTY_CONTACT_SENSOR.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f14675a[AddDeviceViewType.THIRD_PARTY_DOOR_LOCK.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f14675a[AddDeviceViewType.THIRD_PARTY_MOTION_SENSOR.ordinal()] = 16;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f14675a[AddDeviceViewType.THIRD_PARTY_SMART_BULB.ordinal()] = 17;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_IP_CAMERA.ordinal()] = 18;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA.ordinal()] = 19;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS.ordinal()] = 20;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CAMERA_DOORBELL.ordinal()] = 21;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_PLUG.ordinal()] = 22;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_PLUG_MINI.ordinal()] = 23;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET.ordinal()] = 24;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET.ordinal()] = 25;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A.ordinal()] = 26;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M.ordinal()] = 27;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG.ordinal()] = 28;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_PLUG_KP125M.ordinal()] = 29;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_PLUG_EP25.ordinal()] = 30;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_BULB.ordinal()] = 31;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES.ordinal()] = 32;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES.ordinal()] = 33;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES.ordinal()] = 34;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_LIGHT_STRIP_EXTENSION.ordinal()] = 35;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH.ordinal()] = 36;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES.ordinal()] = 37;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_DIMMER_HS220.ordinal()] = 38;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M.ordinal()] = 39;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR.ordinal()] = 40;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_DIMMER_KS230.ordinal()] = 41;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f14675a[AddDeviceViewType.DEViCE_SMART_SWITCH_KS200.ordinal()] = 42;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f14675a[AddDeviceViewType.DEViCE_SMART_DIMMER_KS220.ordinal()] = 43;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_KS205.ordinal()] = 44;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_KS225.ordinal()] = 45;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_KS240.ordinal()] = 46;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_HS200.ordinal()] = 47;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SWITCH_HS220.ordinal()] = 48;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_EXTENDER_SMART_PLUG.ordinal()] = 49;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_RANGE_EXTENDER.ordinal()] = 50;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_MOTION_SENSOR_100_ENABLED.ordinal()] = 51;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_ENABLED.ordinal()] = 52;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_HUB_KH100.ordinal()] = 53;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100.ordinal()] = 54;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110.ordinal()] = 55;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_T100.ordinal()] = 56;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_T110.ordinal()] = 57;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_T300.ordinal()] = 58;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_T310.ordinal()] = 59;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_T315.ordinal()] = 60;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_S200B.ordinal()] = 61;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_SMART_SENSOR_S200D.ordinal()] = 62;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD.ordinal()] = 63;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f14675a[AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD_LITE.ordinal()] = 64;
            } catch (NoSuchFieldError unused71) {
            }
        }
    }

    static {
        DeviceType deviceType = DeviceType.SMART_PLUG;
        AddDeviceViewType addDeviceViewType = new AddDeviceViewType("DEVICE_SMART_PLUG", 0, "DEVICE_SMART_PLUG", deviceType, null);
        DEVICE_SMART_PLUG = addDeviceViewType;
        DeviceType deviceType2 = DeviceType.SMART_PLUG_MINI;
        AddDeviceViewType addDeviceViewType2 = new AddDeviceViewType("DEVICE_SMART_PLUG_MINI", 1, "DEVICE_SMART_PLUG_MINI", deviceType2, null);
        DEVICE_SMART_PLUG_MINI = addDeviceViewType2;
        AddDeviceViewType addDeviceViewType3 = new AddDeviceViewType("DEVICE_SMART_PLUG_MINI_KP125", 2, "DEVICE_SMART_PLUG_MINI_KP125", deviceType2, DeviceRegistry.SmartPlug.KP125);
        DEVICE_SMART_PLUG_MINI_KP125 = addDeviceViewType3;
        AddDeviceViewType addDeviceViewType4 = new AddDeviceViewType("DEVICE_RANGE_EXTENDER", 3, "DEVICE_RANGE_EXTENDER", DeviceType.RANGE_EXTENDER, null);
        DEVICE_RANGE_EXTENDER = addDeviceViewType4;
        DeviceType deviceType3 = DeviceType.SMART_SWITCH;
        AddDeviceViewType addDeviceViewType5 = new AddDeviceViewType("DEVICE_SMART_SWITCH", 4, "DEVICE_SMART_SWITCH", deviceType3, null);
        DEVICE_SMART_SWITCH = addDeviceViewType5;
        AddDeviceViewType addDeviceViewType6 = new AddDeviceViewType("DEVICE_SMART_SWITCH_WITH_SENSOR", 5, "DEVICE_SMART_SWITCH_WITH_SENSOR", deviceType3, DeviceRegistry.SmartPlug.KS200M);
        DEVICE_SMART_SWITCH_WITH_SENSOR = addDeviceViewType6;
        AddDeviceViewType addDeviceViewType7 = new AddDeviceViewType("DEVICE_SMART_SWITCH_210_SERIES", 6, "DEVICE_SMART_SWITCH_210_SERIES", deviceType3, DeviceRegistry.SmartPlug.HS210);
        DEVICE_SMART_SWITCH_210_SERIES = addDeviceViewType7;
        DeviceType deviceType4 = DeviceType.SMART_BULB;
        AddDeviceViewType addDeviceViewType8 = new AddDeviceViewType("DEVICE_SMART_BULB", 7, "DEVICE_SMART_BULB", deviceType4, null);
        DEVICE_SMART_BULB = addDeviceViewType8;
        AddDeviceViewType addDeviceViewType9 = new AddDeviceViewType("DEVICE_SMART_BULB_LB100_SERIES", 8, "DEVICE_SMART_BULB_LB100_SERIES", deviceType4, null);
        DEVICE_SMART_BULB_LB100_SERIES = addDeviceViewType9;
        AddDeviceViewType addDeviceViewType10 = new AddDeviceViewType("DEVICE_SMART_BULB_200_SERIES", 9, "DEVICE_SMART_BULB_200_SERIES", deviceType4, DeviceRegistry.Light.LB200);
        DEVICE_SMART_BULB_200_SERIES = addDeviceViewType10;
        AddDeviceViewType addDeviceViewType11 = new AddDeviceViewType("DEVICE_SMART_BULB_FILAMENT_SERIES", 10, "DEVICE_SMART_BULB_FILAMENT_SERIES", deviceType4, null);
        DEVICE_SMART_BULB_FILAMENT_SERIES = addDeviceViewType11;
        DeviceType deviceType5 = DeviceType.SMART_ROUTER;
        AddDeviceViewType addDeviceViewType12 = new AddDeviceViewType("DEVICE_SMART_ROUTER", 11, "DEVICE_SMART_ROUTER", deviceType5, null);
        DEVICE_SMART_ROUTER = addDeviceViewType12;
        AddDeviceViewType addDeviceViewType13 = new AddDeviceViewType("DEVICE_SMART_ROUTER_CONFIGURED", 12, "DEVICE_SMART_ROUTER_CONFIGURED", deviceType5, null);
        DEVICE_SMART_ROUTER_CONFIGURED = addDeviceViewType13;
        DeviceType deviceType6 = DeviceType.IP_CAMERA;
        AddDeviceViewType addDeviceViewType14 = new AddDeviceViewType("DEVICE_SPOT_CAMERA", 13, "DEVICE_SPOT_CAMERA", deviceType6, DeviceRegistry.IPCamera.KC100);
        DEVICE_SPOT_CAMERA = addDeviceViewType14;
        AddDeviceViewType addDeviceViewType15 = new AddDeviceViewType("DEVICE_SPOT_PAN_TILT_CAMERA", 14, "DEVICE_SPOT_PAN_TILT_CAMERA", deviceType6, DeviceRegistry.IPCamera.KC110);
        DEVICE_SPOT_PAN_TILT_CAMERA = addDeviceViewType15;
        AddDeviceViewType addDeviceViewType16 = new AddDeviceViewType("DEVICE_IP_CAMERA", 15, "DEVICE_IP_CAMERA", deviceType6, null);
        DEVICE_IP_CAMERA = addDeviceViewType16;
        AddDeviceViewType addDeviceViewType17 = new AddDeviceViewType("DEVICE_OUTDOOR_CAMERA", 16, "DEVICE_OUTDOOR_CAMERA", deviceType6, DeviceRegistry.IPCamera.KC200);
        DEVICE_OUTDOOR_CAMERA = addDeviceViewType17;
        AddDeviceViewType addDeviceViewType18 = new AddDeviceViewType("DEVICE_OUTDOOR_CAMERA_KC420WS", 17, "DEVICE_OUTDOOR_CAMERA_KC420WS", deviceType6, DeviceRegistry.IPCamera.KC420WS);
        DEVICE_OUTDOOR_CAMERA_KC420WS = addDeviceViewType18;
        AddDeviceViewType addDeviceViewType19 = new AddDeviceViewType("DEVICE_CAMERA_DOORBELL", 18, "DEVICE_CAMERA_DOORBELL", deviceType6, DeviceRegistry.IPCamera.KD110);
        DEVICE_CAMERA_DOORBELL = addDeviceViewType19;
        AddDeviceViewType addDeviceViewType20 = new AddDeviceViewType("DEVICE_CAMERA_HUB_CHILD", 19, "DEVICE_CAMERA_HUB_CHILD", deviceType6, null);
        DEVICE_CAMERA_HUB_CHILD = addDeviceViewType20;
        AddDeviceViewType addDeviceViewType21 = new AddDeviceViewType("DEVICE_CAMERA_HUB_CHILD_LITE", 20, "DEVICE_CAMERA_HUB_CHILD_LITE", deviceType6, DeviceRegistry.IPCamera.KC310);
        DEVICE_CAMERA_HUB_CHILD_LITE = addDeviceViewType21;
        DeviceType deviceType7 = DeviceType.HUB;
        AddDeviceViewType addDeviceViewType22 = new AddDeviceViewType("DEVICE_CAMERA_HUB", 21, "DEVICE_CAMERA_HUB", deviceType7, null);
        DEVICE_CAMERA_HUB = addDeviceViewType22;
        AddDeviceViewType addDeviceViewType23 = new AddDeviceViewType("DEVICE_CAMERA_HUB_LITE", 22, "DEVICE_CAMERA_HUB_LITE", deviceType7, DeviceRegistry.Hub.KH310);
        DEVICE_CAMERA_HUB_LITE = addDeviceViewType23;
        AddDeviceViewType addDeviceViewType24 = new AddDeviceViewType("DEVICE_EXTENDER_SMART_PLUG", 23, "DEVICE_EXTENDER_SMART_PLUG", DeviceType.EXTENDER_SMART_PLUG, null);
        DEVICE_EXTENDER_SMART_PLUG = addDeviceViewType24;
        DeviceType deviceType8 = DeviceType.MOTION_SENSOR;
        AddDeviceViewType addDeviceViewType25 = new AddDeviceViewType("DEVICE_MOTION_SENSOR_100_ENABLED", 24, "DEVICE_MOTION_SENSOR_100_ENABLED", deviceType8, null);
        DEVICE_MOTION_SENSOR_100_ENABLED = addDeviceViewType25;
        AddDeviceViewType addDeviceViewType26 = new AddDeviceViewType("DEVICE_MOTION_SENSOR_100_DISABLED", 25, "DEVICE_MOTION_SENSOR_100_DISABLED", deviceType8, null);
        DEVICE_MOTION_SENSOR_100_DISABLED = addDeviceViewType26;
        DeviceType deviceType9 = DeviceType.CONTACT_SENSOR;
        AddDeviceViewType addDeviceViewType27 = new AddDeviceViewType("DEVICE_CONTACT_SENSOR_100_ENABLED", 26, "DEVICE_CONTACT_SENSOR_100_ENABLED", deviceType9, null);
        DEVICE_CONTACT_SENSOR_100_ENABLED = addDeviceViewType27;
        AddDeviceViewType addDeviceViewType28 = new AddDeviceViewType("DEVICE_CONTACT_SENSOR_100_DISABLED", 27, "DEVICE_CONTACT_SENSOR_100_DISABLED", deviceType9, null);
        DEVICE_CONTACT_SENSOR_100_DISABLED = addDeviceViewType28;
        DeviceType deviceType10 = DeviceType.SMART_DIMMER;
        AddDeviceViewType addDeviceViewType29 = new AddDeviceViewType("DEVICE_SMART_DIMMER_HS220", 28, "DEVICE_SMART_DIMMER_HS220", deviceType10, null);
        DEVICE_SMART_DIMMER_HS220 = addDeviceViewType29;
        AddDeviceViewType addDeviceViewType30 = new AddDeviceViewType("DEVICE_SMART_DIMMER_KS220M", 29, "DEVICE_SMART_DIMMER_KS220M", deviceType10, DeviceRegistry.SmartPlug.KS220M);
        DEVICE_SMART_DIMMER_KS220M = addDeviceViewType30;
        AddDeviceViewType addDeviceViewType31 = new AddDeviceViewType("DEVICE_SMART_DIMMER_KS230", 30, "DEVICE_SMART_DIMMER_230", deviceType10, DeviceRegistry.SmartPlug.KS230);
        DEVICE_SMART_DIMMER_KS230 = addDeviceViewType31;
        AddDeviceViewType addDeviceViewType32 = new AddDeviceViewType("DEVICE_SMART_PLUG_TWO_OUTLET", 31, "DEVICE_SMART_PLUG_TWO_OUTLET", deviceType, DeviceRegistry.SmartPlug.HS107);
        DEVICE_SMART_PLUG_TWO_OUTLET = addDeviceViewType32;
        AddDeviceViewType addDeviceViewType33 = new AddDeviceViewType("DEVICE_SMART_POWER_STRIP", 32, "DEVICE_SMART_POWER_STRIP", deviceType, DeviceRegistry.SmartPlug.HS300);
        DEVICE_SMART_POWER_STRIP = addDeviceViewType33;
        AddDeviceViewType addDeviceViewType34 = new AddDeviceViewType("DEVICE_SMART_INDOOR_POWER_OUTLET", 33, "DEVICE_SMART_INDOOR_POWER_OUTLET", deviceType, DeviceRegistry.SmartPlug.KP200);
        DEVICE_SMART_INDOOR_POWER_OUTLET = addDeviceViewType34;
        AddDeviceViewType addDeviceViewType35 = new AddDeviceViewType("DEVICE_OUTDOOR_SMART_PLUG", 34, "DEVICE_OUTDOOR_SMART_PLUG", deviceType, DeviceRegistry.SmartPlug.KP405);
        DEVICE_OUTDOOR_SMART_PLUG = addDeviceViewType35;
        AddDeviceViewType addDeviceViewType36 = new AddDeviceViewType("DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET", 35, "DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET", deviceType, DeviceRegistry.SmartPlug.KP400);
        DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET = addDeviceViewType36;
        AddDeviceViewType addDeviceViewType37 = new AddDeviceViewType("DEVICE_LIGHT_STRIP", 36, "DEVICE_LIGHT_STRIP", deviceType4, DeviceRegistry.Light.KL430);
        DEVICE_LIGHT_STRIP = addDeviceViewType37;
        AddDeviceViewType addDeviceViewType38 = new AddDeviceViewType("DEVICE_LIGHT_STRIP_400_SERIES", 37, "DEVICE_LIGHT_STRIP_400_SERIES", deviceType4, DeviceRegistry.Light.KL400L5);
        DEVICE_LIGHT_STRIP_400_SERIES = addDeviceViewType38;
        AddDeviceViewType addDeviceViewType39 = new AddDeviceViewType("DEVICE_LIGHT_STRIP_420_SERIES", 38, "DEVICE_LIGHT_STRIP_420_SERIES", deviceType4, DeviceRegistry.Light.KL420L5);
        DEVICE_LIGHT_STRIP_420_SERIES = addDeviceViewType39;
        AddDeviceViewType addDeviceViewType40 = new AddDeviceViewType("DEVICE_LIGHT_STRIP_EXTENSION", 39, "DEVICE_LIGHT_STRIP_EXTENSION", deviceType4, DeviceRegistry.Light.KL430);
        DEVICE_LIGHT_STRIP_EXTENSION = addDeviceViewType40;
        AddDeviceViewType addDeviceViewType41 = new AddDeviceViewType("DEViCE_SMART_SWITCH_KS200", 40, "DEViCE_SMART_SWITCH_KS200", deviceType3, DeviceRegistry.SmartPlug.KS200);
        DEViCE_SMART_SWITCH_KS200 = addDeviceViewType41;
        AddDeviceViewType addDeviceViewType42 = new AddDeviceViewType("DEViCE_SMART_DIMMER_KS220", 41, "DEViCE_SMART_DIMMER_KS220", deviceType10, DeviceRegistry.SmartPlug.KS220);
        DEViCE_SMART_DIMMER_KS220 = addDeviceViewType42;
        AddDeviceViewType addDeviceViewType43 = new AddDeviceViewType("DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A", 42, "DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A", deviceType, DeviceRegistry.SmartPlug.EP40A);
        DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A = addDeviceViewType43;
        AddDeviceViewType addDeviceViewType44 = new AddDeviceViewType("DEVICE_SMART_PLUG_KP125M", 43, "DEVICE_SMART_PLUG_KP125M", deviceType, DeviceRegistry.SmartPlug.KP125M);
        DEVICE_SMART_PLUG_KP125M = addDeviceViewType44;
        AddDeviceViewType addDeviceViewType45 = new AddDeviceViewType("DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M", 44, "DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M", deviceType, DeviceRegistry.SmartPlug.EP40M);
        DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M = addDeviceViewType45;
        AddDeviceViewType addDeviceViewType46 = new AddDeviceViewType("DEVICE_SMART_PLUG_EP25", 45, "DEVICE_SMART_PLUG_EP25", deviceType, DeviceRegistry.SmartPlug.EP25);
        DEVICE_SMART_PLUG_EP25 = addDeviceViewType46;
        AddDeviceViewType addDeviceViewType47 = new AddDeviceViewType("DEVICE_SMART_SWITCH_KS205", 46, "DEVICE_SMART_SWITCH_KS205", deviceType3, DeviceRegistry.SmartPlug.KS205);
        DEVICE_SMART_SWITCH_KS205 = addDeviceViewType47;
        AddDeviceViewType addDeviceViewType48 = new AddDeviceViewType("DEVICE_SMART_SWITCH_KS225", 47, "DEVICE_SMART_SWITCH_KS225", deviceType3, DeviceRegistry.SmartPlug.KS225);
        DEVICE_SMART_SWITCH_KS225 = addDeviceViewType48;
        AddDeviceViewType addDeviceViewType49 = new AddDeviceViewType("DEVICE_SMART_SWITCH_KS240", 48, "DEVICE_SMART_SWITCH_KS240", deviceType3, DeviceRegistry.SmartPlug.KS240);
        DEVICE_SMART_SWITCH_KS240 = addDeviceViewType49;
        AddDeviceViewType addDeviceViewType50 = new AddDeviceViewType("DEVICE_SMART_SWITCH_HS200", 49, "DEVICE_SMART_SWITCH_HS200", deviceType3, DeviceRegistry.SmartPlug.HS200);
        DEVICE_SMART_SWITCH_HS200 = addDeviceViewType50;
        AddDeviceViewType addDeviceViewType51 = new AddDeviceViewType("DEVICE_SMART_SWITCH_HS220", 50, "DEVICE_SMART_SWITCH_HS220", deviceType3, DeviceRegistry.SmartPlug.HS220);
        DEVICE_SMART_SWITCH_HS220 = addDeviceViewType51;
        AddDeviceViewType addDeviceViewType52 = new AddDeviceViewType("DEVICE_SMART_HUB_KH100", 51, "DEVICE_SMART_HUB_KH100", deviceType7, DeviceRegistry.Hub.KH100);
        DEVICE_SMART_HUB_KH100 = addDeviceViewType52;
        DeviceType deviceType11 = DeviceType.THERMOSTAT;
        AddDeviceViewType addDeviceViewType53 = new AddDeviceViewType("DEVICE_SMART_THERMOSTAT_KE100", 52, "DEVICE_SMART_THERMOSTAT_KE100", deviceType11, DeviceRegistry.Energy.KE100);
        DEVICE_SMART_THERMOSTAT_KE100 = addDeviceViewType53;
        AddDeviceViewType addDeviceViewType54 = new AddDeviceViewType("DEVICE_SMART_THERMOSTAT_KE110", 53, "DEVICE_SMART_THERMOSTAT_KE110", deviceType11, DeviceRegistry.Energy.KE110);
        DEVICE_SMART_THERMOSTAT_KE110 = addDeviceViewType54;
        AddDeviceViewType addDeviceViewType55 = new AddDeviceViewType("DEVICE_SMART_SENSOR_T110", 54, "DEVICE_SMART_SENSOR_T110", deviceType11, "T110");
        DEVICE_SMART_SENSOR_T110 = addDeviceViewType55;
        AddDeviceViewType addDeviceViewType56 = new AddDeviceViewType("DEVICE_SMART_SENSOR_T310", 55, "DEVICE_SMART_SENSOR_T310", deviceType11, "T310");
        DEVICE_SMART_SENSOR_T310 = addDeviceViewType56;
        AddDeviceViewType addDeviceViewType57 = new AddDeviceViewType("DEVICE_SMART_SENSOR_T315", 56, "DEVICE_SMART_SENSOR_T315", deviceType11, "T315");
        DEVICE_SMART_SENSOR_T315 = addDeviceViewType57;
        AddDeviceViewType addDeviceViewType58 = new AddDeviceViewType("DEVICE_SMART_SENSOR_T100", 57, "DEVICE_SMART_SENSOR_T100", deviceType11, "T100");
        DEVICE_SMART_SENSOR_T100 = addDeviceViewType58;
        AddDeviceViewType addDeviceViewType59 = new AddDeviceViewType("DEVICE_SMART_SENSOR_T300", 58, "DEVICE_SMART_SENSOR_T300", deviceType11, "T300");
        DEVICE_SMART_SENSOR_T300 = addDeviceViewType59;
        AddDeviceViewType addDeviceViewType60 = new AddDeviceViewType("DEVICE_SMART_SENSOR_S200B", 59, "DEVICE_SMART_SENSOR_S200B", deviceType11, "S200B");
        DEVICE_SMART_SENSOR_S200B = addDeviceViewType60;
        AddDeviceViewType addDeviceViewType61 = new AddDeviceViewType("DEVICE_SMART_SENSOR_S200D", 60, "DEVICE_SMART_SENSOR_S200D", deviceType11, "S200D");
        DEVICE_SMART_SENSOR_S200D = addDeviceViewType61;
        AddDeviceViewType addDeviceViewType62 = new AddDeviceViewType("AMAZON_ALEXA", 61, "AMAZON_ALEXA", DeviceType.AMAZON_ALEXA, null);
        AMAZON_ALEXA = addDeviceViewType62;
        AddDeviceViewType addDeviceViewType63 = new AddDeviceViewType("GOOGLE_ASSISTANT", 62, "GOOGLE_ASSISTANT", DeviceType.GOOGLE_ASSISTANT, null);
        GOOGLE_ASSISTANT = addDeviceViewType63;
        AddDeviceViewType addDeviceViewType64 = new AddDeviceViewType("SAMSUNG_SMARTTHINGS", 63, "SAMSUNG_SMARTTHINGS", DeviceType.SAMSUNG_SMARTTHINGS, null);
        SAMSUNG_SMARTTHINGS = addDeviceViewType64;
        AddDeviceViewType addDeviceViewType65 = new AddDeviceViewType("DEVICE_IFTTT", 64, "DEVICE_IFTTT", DeviceType.IFTTT, null);
        DEVICE_IFTTT = addDeviceViewType65;
        AddDeviceViewType addDeviceViewType66 = new AddDeviceViewType("THIRD_PARTY_SMART_BULB", 65, "THIRDPARTY_SMART_BULB", DeviceType.IOT_ROUTER_SMART_BULB, null);
        THIRD_PARTY_SMART_BULB = addDeviceViewType66;
        AddDeviceViewType addDeviceViewType67 = new AddDeviceViewType("THIRD_PARTY_MOTION_SENSOR", 66, "THIRD_PARTY_MOTION_SENSOR", deviceType8, null);
        THIRD_PARTY_MOTION_SENSOR = addDeviceViewType67;
        AddDeviceViewType addDeviceViewType68 = new AddDeviceViewType("THIRD_PARTY_CONTACT_SENSOR", 67, "THIRD_PARTY_CONTACT_SENSOR", deviceType9, null);
        THIRD_PARTY_CONTACT_SENSOR = addDeviceViewType68;
        AddDeviceViewType addDeviceViewType69 = new AddDeviceViewType("THIRD_PARTY_DOOR_LOCK", 68, "THIRD_PARTY_DOOR_LOCK", DeviceType.DOOR_LOCK, null);
        THIRD_PARTY_DOOR_LOCK = addDeviceViewType69;
        $VALUES = new AddDeviceViewType[]{addDeviceViewType, addDeviceViewType2, addDeviceViewType3, addDeviceViewType4, addDeviceViewType5, addDeviceViewType6, addDeviceViewType7, addDeviceViewType8, addDeviceViewType9, addDeviceViewType10, addDeviceViewType11, addDeviceViewType12, addDeviceViewType13, addDeviceViewType14, addDeviceViewType15, addDeviceViewType16, addDeviceViewType17, addDeviceViewType18, addDeviceViewType19, addDeviceViewType20, addDeviceViewType21, addDeviceViewType22, addDeviceViewType23, addDeviceViewType24, addDeviceViewType25, addDeviceViewType26, addDeviceViewType27, addDeviceViewType28, addDeviceViewType29, addDeviceViewType30, addDeviceViewType31, addDeviceViewType32, addDeviceViewType33, addDeviceViewType34, addDeviceViewType35, addDeviceViewType36, addDeviceViewType37, addDeviceViewType38, addDeviceViewType39, addDeviceViewType40, addDeviceViewType41, addDeviceViewType42, addDeviceViewType43, addDeviceViewType44, addDeviceViewType45, addDeviceViewType46, addDeviceViewType47, addDeviceViewType48, addDeviceViewType49, addDeviceViewType50, addDeviceViewType51, addDeviceViewType52, addDeviceViewType53, addDeviceViewType54, addDeviceViewType55, addDeviceViewType56, addDeviceViewType57, addDeviceViewType58, addDeviceViewType59, addDeviceViewType60, addDeviceViewType61, addDeviceViewType62, addDeviceViewType63, addDeviceViewType64, addDeviceViewType65, addDeviceViewType66, addDeviceViewType67, addDeviceViewType68, addDeviceViewType69};
        ArrayList arrayList = new ArrayList();
        US_LIST = arrayList;
        ArrayList arrayList2 = new ArrayList();
        UK_LIST = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        FR_LIST = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        JP_LIST = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        AU_LIST = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        IT_LIST = arrayList6;
        arrayList.add("US");
        arrayList.add("CA");
        arrayList.add("MX");
        arrayList.add("TW");
        arrayList.add("TH");
        arrayList.add("PH");
        arrayList2.add("GB");
        arrayList2.add("HK");
        arrayList2.add("SG");
        arrayList2.add("MY");
        arrayList3.add("FR");
        arrayList3.add("PL");
        arrayList3.add("CZ");
        arrayList3.add("SK");
        arrayList4.add("JP");
        arrayList5.add("AU");
        arrayList5.add("NZ");
        arrayList6.add("IT");
    }

    private AddDeviceViewType(String str, int i11, @Nullable String str2, DeviceType deviceType, String str3) {
        this.value = str2;
        this.deviceType = deviceType;
        this.model = str3;
    }

    @Nullable
    public static AddDeviceViewType fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (AddDeviceViewType addDeviceViewType : values()) {
            if (addDeviceViewType.getValue().equalsIgnoreCase(str)) {
                return addDeviceViewType;
            }
        }
        return null;
    }

    @Nullable
    public static AddDeviceViewType getChildAddDeviceTypeFrom(AddDeviceViewType addDeviceViewType) {
        int i11 = a.f14675a[addDeviceViewType.ordinal()];
        if (i11 == 3) {
            return DEVICE_CAMERA_HUB_CHILD;
        }
        if (i11 != 4) {
            return null;
        }
        return DEVICE_CAMERA_HUB_CHILD_LITE;
    }

    @NonNull
    public static EnumCountry getLocalCountry() {
        Locale locale = Locale.getDefault();
        return locale == null ? EnumCountry.EU : US_LIST.contains(locale.getCountry()) ? EnumCountry.US : UK_LIST.contains(locale.getCountry()) ? EnumCountry.UK : FR_LIST.contains(locale.getCountry()) ? EnumCountry.FR : JP_LIST.contains(locale.getCountry()) ? EnumCountry.JP : AU_LIST.contains(locale.getCountry()) ? EnumCountry.AU : IT_LIST.contains(locale.getCountry()) ? EnumCountry.IT : EnumCountry.EU;
    }

    @Nullable
    public static AddDeviceViewType getParentAddDevceTypeFrom(AddDeviceViewType addDeviceViewType) {
        int i11 = a.f14675a[addDeviceViewType.ordinal()];
        if (i11 == 63) {
            return DEVICE_CAMERA_HUB;
        }
        if (i11 != 64) {
            return null;
        }
        return DEVICE_CAMERA_HUB_LITE;
    }

    public static AddDeviceViewType valueOf(String str) {
        return (AddDeviceViewType) Enum.valueOf(AddDeviceViewType.class, str);
    }

    public static AddDeviceViewType[] values() {
        return (AddDeviceViewType[]) $VALUES.clone();
    }

    public String getDeviceDefaultSSIDPrefix() {
        switch (a.f14676b[this.deviceType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return Utils.M(AppManager.f21560q.get(this.deviceType.getValue()), "");
            case 4:
                return (DeviceRegistry.Light.KL430.equals(this.model) || DeviceRegistry.Light.KL400L5.equals(this.model) || DeviceRegistry.Light.KL400L10.equals(this.model) || DeviceRegistry.Light.KL420L5.equals(this.model)) ? "TP-LINK_Light Strip_" : "TP-LINK_Smart Bulb_";
            case 5:
                return (DeviceRegistry.SmartPlug.HS300.equals(this.model) || DeviceRegistry.SmartPlug.KP303.equals(this.model)) ? "TP-LINK_Power Strip_" : DeviceRegistry.SmartPlug.KP405.equals(this.model) ? "TP-LINK_Smart Dimmer_/TP-LINK_Smart Plug_" : "TP-LINK_Smart Plug_";
            case 6:
                return (DeviceRegistry.SmartPlug.HS200.equals(this.model) || DeviceRegistry.SmartPlug.KS200M.equals(this.model) || !DeviceRegistry.SmartPlug.HS210.equals(this.model)) ? "TP-LINK_Smart Switch_" : "TP-LINK_HS210_";
            case 7:
                return "Kasa_Camera_/Kasa_Cam_";
            default:
                return "";
        }
    }

    public DeviceType getDeviceType() {
        return this.deviceType;
    }

    @NonNull
    public String getDisplayString(Context context) {
        switch (a.f14675a[ordinal()]) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
            case 8:
            case 9:
                break;
            default:
                DeviceType deviceType = getDeviceType();
                if (deviceType != DeviceType.UNKNOWN) {
                    String displayString = deviceType.getDisplayString(context);
                    if (TextUtils.isEmpty(displayString)) {
                    }
                }
                break;
        }
        return context.getString(p.text_kasa_device);
    }

    @Nullable
    public String getModel() {
        return this.model;
    }

    @NonNull
    public String getPossessiveDisplayString(Context context) {
        int i11 = a.f14675a[ordinal()];
        if (i11 == 1) {
            return context.getString(p.smart_power_strip);
        }
        if (i11 == 2) {
            return context.getString(p.smart_outlet);
        }
        if (i11 == 7 || i11 == 8 || i11 == 9) {
            return context.getString(p.smart_light_strip_possessive);
        }
        DeviceType deviceType = getDeviceType();
        if (deviceType == DeviceType.UNKNOWN) {
            return context.getString(p.text_kasa_device_possessive);
        }
        String possessiveDisplayString = deviceType.getPossessiveDisplayString(context);
        return TextUtils.isEmpty(possessiveDisplayString) ? context.getString(p.text_kasa_device_possessive) : possessiveDisplayString;
    }

    public int getPrimaryDisplayStringResId() {
        switch (a.f14675a[ordinal()]) {
            case 1:
                return p.smart_power_strip;
            case 2:
                return p.smart_outlet;
            case 3:
                return p.kc300_camera_battery;
            case 4:
                return p.kc310_camera_battery;
            case 5:
                return p.kasa_camera_smart_spot;
            case 6:
                return p.kasa_spot_pan_tilt_camera;
            case 7:
            case 8:
            case 9:
                return p.smart_light_strip;
            case 10:
                return p.amazon_alexa;
            case 11:
                return p.google_assistant;
            case 12:
                return p.samsung_smartthings_title;
            case 13:
                return p.ifttt;
            case 14:
                return p.door_window_sensors_type;
            case 15:
                return p.door_locks_type;
            case 16:
                return p.motion_sensors_type;
            case 17:
                return p.smart_bulbs;
            case 18:
                return p.kasa_camera;
            case 19:
            case 20:
                return p.kasa_camera_outdoor;
            case 21:
                return p.kasa_smart_doorbell;
            case 22:
                return p.smart_plug;
            case 23:
                return p.smart_plug_mini_lite_wifi;
            case 24:
                return p.smart_plug_mini_two_outlet;
            case 25:
                return p.smart_plug_mini_two_outlet;
            case 26:
                return p.homekit_smart_plug;
            case 27:
                return p.smart_plug_matter_2_outlet;
            case 28:
                return p.smart_plug;
            case 29:
                return p.smart_plug_matter;
            case 30:
                return p.smart_plug_mini_lite;
            case 31:
            case 32:
            case 33:
                return p.smart_bulb;
            case 34:
                return p.filament_bulb;
            case 35:
                return p.smart_light_strip_extension;
            case 36:
                return p.smart_switch_wifi;
            case 37:
                return p.three_way_switch;
            case 38:
                return p.smart_dimmer_wifi;
            case 39:
                return p.motion_actived_dimmer;
            case 40:
                return p.motion_actived_switch;
            case 41:
                return p.three_way_dimmer;
            case 42:
                return p.smart_switch_ks200;
            case 43:
                return p.smart_dimmer_ks220;
            case 44:
                return p.matter_smart_switch;
            case 45:
                return p.matter_smart_dimmer;
            case 46:
                return p.fan_control_and_dimmer_switch;
            case 47:
                return p.smart_switch;
            case 48:
                return p.smart_dimmer;
            case 49:
                return p.wifi_extender;
            case 50:
                return p.range_extender;
            case 51:
                return p.motion_sensor;
            case 52:
                return p.open_close_sensor;
            case 53:
                return p.iot_hub;
            case 54:
                return p.smart_thermostat;
            case 55:
                return p.smart_room_thermostat;
            default:
                return 0;
        }
    }

    public int getPrimaryImageResId() {
        switch (a.f14675a[ordinal()]) {
            case 1:
                return h.ic_kasa_hs_300;
            case 2:
                return h.ic_kasa_kp_200;
            case 3:
                return h.ic_kasa_kc_300;
            case 4:
                return h.ic_kasa_kc_310;
            case 5:
                return h.ic_kasa_kc_100;
            case 6:
                return h.ic_kasa_kc_110;
            case 7:
            case 8:
            case 9:
                return h.ic_kasa_light_strips;
            case 10:
                return h.ic_work_with_kasa_alexa;
            case 11:
                return h.ic_work_with_kasa_google_assistant;
            case 12:
                return h.ic_samsung_smartthings;
            case 13:
                return h.ic_work_with_kasa_ifttt;
            case 14:
                return h.ic_work_with_kasa_contact_sensor;
            case 15:
                return h.ic_work_with_kasa_door_lock;
            case 16:
                return h.ic_work_with_kasa_motion_sensor;
            case 17:
                return h.ic_work_with_kasa_bulb;
            case 18:
                return h.ic_kasa_kc_120;
            case 19:
                return h.ic_kasa_kc_200;
            case 20:
                return h.ic_kasa_kc_420ws;
            case 21:
                return h.ic_kasa_kd_110;
            case 22:
                return h.ic_kasa_hs_100;
            case 23:
            case 29:
            case 30:
                return h.ic_kasa_hs_105;
            case 24:
                return h.ic_kasa_hs_107;
            case 25:
            case 26:
                return h.ic_kasa_ep40a;
            case 27:
                return h.ic_kasa_ep40m;
            case 28:
                return h.ic_kasa_kp_405;
            case 31:
            case 32:
                return h.ic_kasa_kl_100;
            case 33:
                return h.ic_kasa_kl_200;
            case 34:
                return h.ic_kasa_kl_50;
            case 35:
                return h.light_strip_extension;
            case 36:
            case 42:
            case 47:
                return h.ic_ks200;
            case 37:
                return h.ic_kasa_hs_210;
            case 38:
            case 43:
            case 48:
                return h.ic_kasa_ks220;
            case 39:
                return h.graphic_select_sd_ks220;
            case 40:
                return h.ic_kasa_ks200;
            case 41:
                return h.ic_kasa_ks230;
            case 44:
                return h.ic_ks205;
            case 45:
                return h.ic_ks225;
            case 46:
                return h.ic_ks240;
            case 49:
                return h.ic_kasa_re_270_k;
            case 50:
                return h.ic_kasa_re_350_k;
            case 51:
                return h.ic_kasa_ms_100;
            case 52:
                return h.ic_kasa_cs_100;
            case 53:
                return h.ic_kasa_kh100;
            case 54:
                return h.ic_kasa_ke100;
            case 55:
                return h.ic_kasa_ke110;
            case 56:
                return h.ic_t100;
            case 57:
                return h.ic_t110;
            case 58:
                return h.ic_t300;
            case 59:
                return h.ic_t310;
            case 60:
                return h.ic_t315;
            case 61:
                return h.ic_s200b;
            case 62:
                return getLocalCountry() == EnumCountry.US ? h.ic_s200d_us : h.ic_s200d_eu;
            default:
                return 0;
        }
    }

    public int getSecondaryDisplayStringResId() {
        switch (a.f14675a[ordinal()]) {
            case 1:
                return p.device_power_strip;
            case 2:
                return p.device_kp200;
            case 3:
                return p.device_KC300;
            case 4:
                return p.device_KC310;
            case 5:
                return p.device_kasa_spot_models;
            case 6:
                return p.device_kasa_spot_pan_tilt_models;
            case 7:
                return p.device_kl430;
            case 8:
                return p.device_kl400;
            case 9:
                return p.device_kl420;
            case 10:
                return p.amazon_alexa_detail;
            case 11:
                return p.google_assistant_detail;
            case 12:
                return p.samsung_smartthings_detail;
            case 13:
                return p.ifttt_detail;
            case 14:
                return p.door_window_sensors_detail;
            case 15:
                return p.door_locks_detail;
            case 16:
                return p.motion_sensors_detail;
            case 17:
                return p.smart_bulbs_detail;
            case 18:
                return p.device_kc120;
            case 19:
                return p.device_KC200;
            case 20:
                return p.device_KC420WS;
            case 21:
                return p.device_kd110;
            case 22:
                return p.device_smart_plug_models;
            case 23:
                return p.device_smart_plug_lite_models_all;
            case 24:
                return p.device_hs107;
            case 25:
                return p.device_kp400;
            case 26:
                return p.text_ep40a;
            case 27:
                return p.device_ep40m;
            case 28:
                return p.device_KP405;
            case 29:
                return p.device_kp125m;
            case 30:
                return p.device_ep25;
            case 31:
                return p.device_KL100;
            case 32:
                return p.device_LB100;
            case 33:
                return p.device_LB_KL_200;
            case 34:
                return p.device_KL_filament_series;
            case 35:
                return p.device_kl430e;
            case 36:
                return p.text_hs200;
            case 37:
                return p.text_hs210;
            case 38:
                return p.text_hs220;
            case 39:
                return p.text_ks220m;
            case 40:
                return p.text_ks200m;
            case 41:
                return p.text_ks230;
            case 42:
                return p.text_ks200;
            case 43:
                return p.text_ks220;
            case 44:
                return p.device_ks205;
            case 45:
                return p.device_ks225;
            case 46:
                return p.device_ks240;
            case 47:
                return p.text_hs200;
            case 48:
                return p.text_hs220;
            case 49:
                return p.device_extender_list;
            case 50:
                return p.device_re350k;
            case 51:
                return p.device_ms100;
            case 52:
                return p.device_cs100;
            case 53:
                return p.device_smart_hubs;
            case 54:
                return p.device_smart_thermostats;
            case 55:
                return p.device_KE110;
            default:
                return 0;
        }
    }

    public String getValue() {
        return this.value;
    }
}
