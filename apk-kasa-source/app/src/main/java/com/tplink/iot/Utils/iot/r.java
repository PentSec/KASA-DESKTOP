package com.tplink.iot.Utils.iot;

import androidx.annotation.DrawableRes;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.robot.common.RobotDeviceModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplinkra.db.android.model.Device;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DeviceCommonUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002\u001a+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\b\u0010\t\u001a\u00020\u0002H\u0002\u001a\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u001a\u0010\u0010\r\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\f\u001a\u0012\u0010\u000e\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007\u001a\u0012\u0010\u000f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\fH\u0007\u001a\u0010\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u001a\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0002\u001a\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u001a\u0018\u0010\u0018\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0002\u001a\u0016\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002\u001a\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u001a\u0018\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u001a\u000e\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 ¨\u0006$"}, d2 = {"", "resId", "", "k", "", "", "formatArgs", "l", "(I[Ljava/lang/Object;)Ljava/lang/String;", "b", "category", "f", "Lcom/tplink/libtpnetwork/enumerate/EnumIoTCategory;", "e", "d", "c", Device.DEVICE_MODEL, "h", "model", "", "o", "g", "deviceFwVer", "targetFwVer", "n", "currentVer", "targetVer", "m", "deviceType", "j", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "i", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "thingInfo", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class r {

    /* JADX INFO: compiled from: DeviceCommonUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23517b;

        static {
            int[] iArr = new int[EnumIoTCategory.values().length];
            try {
                iArr[EnumIoTCategory.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_BULB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumIoTCategory.LIGHT_STRIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumIoTCategory.PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_PLUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumIoTCategory.PLUG_POWER_STRIP_SUB_PLUG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumIoTCategory.CAMERA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumIoTCategory.TAPODOORBELL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumIoTCategory.HUB.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumIoTCategory.HUB_PLUG.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumIoTCategory.SWITCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_DIMMER.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumIoTCategory.KASA_SWITCH_STRIP_SUB_FAN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_PLUGSWITCH_SWITCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_BUTTON.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_MOTION_SENSOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_CONTACT_SENSOR.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_WATER_LEAK_SENSOR.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRIGGER_TEMP_HMDT_SENSOR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumIoTCategory.SUBG_TRV.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[EnumIoTCategory.ROBOT_VAC.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            f23516a = iArr;
            int[] iArr2 = new int[EnumDeviceType.values().length];
            try {
                iArr2[EnumDeviceType.TAPO_PLUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[EnumDeviceType.KASA_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[EnumDeviceType.KASA_BULB.ordinal()] = 5;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[EnumDeviceType.KASA_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 8;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_HUB.ordinal()] = 9;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 10;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[EnumDeviceType.KASA_HUB.ordinal()] = 11;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_SWITCH.ordinal()] = 12;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 13;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_SENSOR.ordinal()] = 14;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_ENERGY.ordinal()] = 15;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr2[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 16;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[EnumDeviceType.ROBOVAC.ordinal()] = 17;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[EnumDeviceType.UNKNOWN.ordinal()] = 18;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr2[EnumDeviceType.KASA_SMART_ROUTER.ordinal()] = 19;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr2[EnumDeviceType.KASA_RANGE_EXTENDER.ordinal()] = 20;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr2[EnumDeviceType.KASA_RE_PLUG.ordinal()] = 21;
            } catch (NoSuchFieldError unused43) {
            }
            f23517b = iArr2;
        }
    }

    public static final BaseALIoTDevice a(ThingInfo thingInfo) {
        kotlin.jvm.internal.j.h(thingInfo, "thingInfo");
        ThingDevice thingDevice = new ThingDevice(thingInfo);
        return thingDevice.isKasa() ? new ALKasaDevice(thingDevice) : (thingDevice.isTapoCamera() || thingDevice.isCameraHub()) ? new ALCameraDevice(thingDevice) : thingDevice.isRobot() ? new ALRobotDevice(thingDevice) : new ALIoTDevice(thingDevice);
    }

    private static final String b() {
        return "Tapo " + k(R.string.device);
    }

    @DrawableRes
    public static final int c(EnumIoTCategory enumIoTCategory) {
        if (enumIoTCategory == null) {
            return R.mipmap.feedback_others;
        }
        switch (a.f23516a[enumIoTCategory.ordinal()]) {
            case 1:
            case 2:
                return R.mipmap.iot_bulb_48;
            case 3:
                return R.mipmap.iot_light_strip_48;
            case 4:
            case 5:
            case 6:
            case 7:
                return R.mipmap.feedback_plug;
            case 8:
                return R.mipmap.camera_c200_48;
            case 9:
                return R.drawable.camera_cute_d230_48;
            case 10:
            case 11:
                return R.mipmap.iot_hub_48;
            case 12:
            case 13:
            case 14:
                return 2131234816;
            case 15:
                return R.mipmap.iot_switch_48;
            case 16:
                return R.mipmap.iot_button_s200b_48;
            case 17:
            case 19:
            case 20:
                return R.mipmap.iot_sensor_48;
            case 18:
                return R.mipmap.iot_sensor_t110_48;
            case 21:
                return R.mipmap.iot_trv_48;
            case 22:
                return R.mipmap.iot_plug_48;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @DrawableRes
    public static final int d(String str) {
        return c(EnumIoTCategory.fromString(str));
    }

    public static final String e(EnumIoTCategory enumIoTCategory) {
        if (enumIoTCategory == null) {
            return b();
        }
        switch (a.f23516a[enumIoTCategory.ordinal()]) {
            case 1:
            case 2:
                return k(R.string.iot_bulbs);
            case 3:
                return k(R.string.iot_light_strips);
            case 4:
            case 5:
            case 6:
            case 7:
                return k(R.string.iot_plugs);
            case 8:
                return k(R.string.iot_cameras);
            case 9:
                return k(R.string.iot_doorbells);
            case 10:
            case 11:
                return k(R.string.iot_hubs);
            case 12:
            case 13:
            case 14:
            case 15:
                return k(R.string.iot_switches);
            case 16:
                return k(R.string.iot_buttons);
            case 17:
                return k(R.string.iot_motion_sensors);
            case 18:
                return k(R.string.iot_contact_sensors);
            case 19:
                return k(R.string.iot_water_leak_sensors);
            case 20:
                return k(R.string.iot_temperature_humidity_sensors);
            case 21:
                return k(R.string.iot_thermostats);
            case 22:
                return k(R.string.iot_robot_vacuums);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String f(String str) {
        return e(EnumIoTCategory.fromString(str));
    }

    public static final String g(String str) {
        if ((str == null || str.length() == 0) || com.tplink.libbaseui.base.core.m.i()) {
            return str;
        }
        String strH = h(str);
        return com.tplink.iot.view.quicksetup.base.d.f().contains(strH) ? l(R.string.tapo_smart_light_strip_prefix, str) : (com.tplink.iot.view.quicksetup.base.d.g().contains(strH) || com.tplink.iot.view.quicksetup.base.d.l().contains(strH)) ? z.n(strH) ? l(R.string.tapo_smart_power_strip_prefix, str) : l(R.string.tapo_smart_plug_prefix, str) : str;
    }

    public static final String h(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        if (StringsKt__StringsKt.F(str, "-", false, 2, null)) {
            str = str.substring(0, StringsKt__StringsKt.Q(str, "-", 0, false, 6, null));
            kotlin.jvm.internal.j.g(str, "this as java.lang.String…ing(startIndex, endIndex)");
        } else if (new Regex(".*\\(.*\\)$").matches(str)) {
            str = str.substring(0, StringsKt__StringsKt.Q(str, "(", 0, false, 6, null));
            kotlin.jvm.internal.j.g(str, "this as java.lang.String…ing(startIndex, endIndex)");
        } else if (StringsKt__StringsKt.F(str, SSLClient.WHITE_SPACE, false, 2, null) && !o(str)) {
            str = str.substring(0, StringsKt__StringsKt.Q(str, SSLClient.WHITE_SPACE, 0, false, 6, null));
            kotlin.jvm.internal.j.g(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return StringsKt__StringsKt.F0(str).toString();
    }

    public static final String i(EnumDeviceType deviceType, String str) {
        kotlin.jvm.internal.j.h(deviceType, "deviceType");
        switch (a.f23517b[deviceType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return k(R.string.plug);
            case 4:
            case 5:
                return yc0.c.t(str) ? k(R.string.smart_light_strip) : k(R.string.smart_bulb);
            case 6:
                return yc0.c.k(deviceType, str) ? k(R.string.smart_doorbell) : k(R.string.smart_camera);
            case 7:
                return k(R.string.smart_camera);
            case 8:
                return k(R.string.smart_doorbell);
            case 9:
            case 10:
            case 11:
                return k(R.string.smart_hub);
            case 12:
            case 13:
                return k(R.string.smart_switch);
            case 14:
                return k(R.string.smart_sensor);
            case 15:
            case 16:
                return k(R.string.smart_thermostat);
            case 17:
                return k(R.string.robot_vacuum);
            case 18:
            case 19:
            case 20:
            case 21:
                return k(R.string.device);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String j(String str, String str2) {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(str);
        kotlin.jvm.internal.j.g(enumDeviceTypeFromType, "fromType(deviceType)");
        return i(enumDeviceTypeFromType, str2);
    }

    private static final String k(int i11) {
        String string = AppContext.f64084c.getString(i11);
        kotlin.jvm.internal.j.g(string, "instance.getString(resId)");
        return string;
    }

    private static final String l(int i11, Object... objArr) {
        String string = AppContext.f64084c.getString(i11, Arrays.copyOf(objArr, objArr.length));
        kotlin.jvm.internal.j.g(string, "instance.getString(resId, *formatArgs)");
        return string;
    }

    public static final boolean m(String currentVer, String targetVer) {
        kotlin.jvm.internal.j.h(currentVer, "currentVer");
        kotlin.jvm.internal.j.h(targetVer, "targetVer");
        try {
            List listM0 = StringsKt__StringsKt.m0(currentVer, new String[]{"."}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(listM0, 10));
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                Integer numK = kotlin.text.s.k((String) it.next());
                arrayList.add(Integer.valueOf(numK != null ? numK.intValue() : 0));
            }
            List listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
            List listM02 = StringsKt__StringsKt.m0(targetVer, new String[]{"."}, false, 0, 6, null);
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(listM02, 10));
            Iterator it2 = listM02.iterator();
            while (it2.hasNext()) {
                Integer numK2 = kotlin.text.s.k((String) it2.next());
                arrayList2.add(Integer.valueOf(numK2 != null ? numK2.intValue() : 0));
            }
            List listQ02 = CollectionsKt___CollectionsKt.q0(arrayList2);
            int iMax = Math.max(listQ0.size(), listQ02.size());
            for (int i11 = 0; i11 < iMax; i11++) {
                Integer num = (Integer) CollectionsKt___CollectionsKt.O(listQ0, i11);
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.O(listQ02, i11);
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                if (iIntValue != iIntValue2) {
                    if (iIntValue < iIntValue2) {
                        return true;
                    }
                    if (iIntValue > iIntValue2) {
                        return false;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final boolean n(String str, String targetFwVer) {
        kotlin.jvm.internal.j.h(targetFwVer, "targetFwVer");
        if (str == null || str.length() == 0) {
            return false;
        }
        String string = StringsKt__StringsKt.F0(str).toString();
        if (StringsKt__StringsKt.F(string, SSLClient.WHITE_SPACE, false, 2, null)) {
            string = string.substring(0, StringsKt__StringsKt.Q(string, SSLClient.WHITE_SPACE, 0, false, 6, null));
            kotlin.jvm.internal.j.g(string, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return m(StringsKt__StringsKt.F0(string).toString(), StringsKt__StringsKt.F0(targetFwVer).toString());
    }

    private static final boolean o(String str) {
        return RobotDeviceModel.INSTANCE.a(str) != RobotDeviceModel.ROBOT_OTHER;
    }
}
