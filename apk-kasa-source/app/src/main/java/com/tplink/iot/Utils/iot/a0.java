package com.tplink.iot.Utils.iot;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.devicecommon.view.subg.BaseRestartGuideFragment;
import com.tplink.iot.devicecommon.view.subg.EmptyRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.ButtonInstallSelectWayChildFragment;
import com.tplink.iot.devices.sensor.view.ButtonReplaceBatteryFragment;
import com.tplink.iot.devices.sensor.view.ButtonResetDeviceGuideFragment;
import com.tplink.iot.devices.sensor.view.ButtonRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.ContactSensorInstallGuideFragment;
import com.tplink.iot.devices.sensor.view.ContactSensorReplaceBatteryFragment;
import com.tplink.iot.devices.sensor.view.ContactSensorResetDeviceGuideFragment;
import com.tplink.iot.devices.sensor.view.ContactSensorRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.MotionSensorInstallGuideFragment;
import com.tplink.iot.devices.sensor.view.MotionSensorReplaceBatteryFragment;
import com.tplink.iot.devices.sensor.view.MotionSensorResetDeviceGuideFragment;
import com.tplink.iot.devices.sensor.view.MotionSensorRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.TempHmdtReplaceBatteryFragment;
import com.tplink.iot.devices.sensor.view.TempHmdtSensorResetDeviceGuideFragment;
import com.tplink.iot.devices.sensor.view.TempHmdtSensorRestartGuideFragment;
import com.tplink.iot.devices.sensor.view.WaterLeakSensorReplaceBatteryFragment;
import com.tplink.iot.devices.sensor.view.WaterLeakSensorResetDeviceGuideFragment;
import com.tplink.iot.devices.sensor.view.WaterLeakSensorRestartGuideFragment;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import com.tplink.libtpnetwork.enumerate.EnumSubGCommonAvatarType;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: compiled from: SensorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, int[]> f23458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<Integer, int[]> f23459b;

    /* JADX INFO: compiled from: SensorUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23461b;

        static {
            int[] iArr = new int[EnumSubGCommonAvatarType.values().length];
            f23461b = iArr;
            try {
                iArr[EnumSubGCommonAvatarType.BABY_ROOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.BALCONY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.BATHROOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.BEDROOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.CAT_TREE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.COAT_ROOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.DINING_ROOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.DOG_HOUSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.ENTRANCE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.FIREPLACE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.GARAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.GYM.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.HOME.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.KITCHEN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.LIVING_ROOM.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.OFFICE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.OUTDOOR.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.SAFE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.SHOP.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.STUDY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.SWIMMING_POOL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.WAREHOUSE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.WINDOW.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f23461b[EnumSubGCommonAvatarType.HALLWAY.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            int[] iArr2 = new int[EnumCountry.values().length];
            f23460a = iArr2;
            try {
                iArr2[EnumCountry.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    static {
        HashMap<String, int[]> map = new HashMap<>();
        f23458a = map;
        HashMap<Integer, int[]> map2 = new HashMap<>();
        f23459b = map2;
        map.put(DeviceRegistry.Energy.KE100, new int[]{5, 20, 50, 75, 100});
        map.put(DeviceRegistry.Energy.KE110, new int[]{5, 20, 50, 75, 100});
        map2.put(5, new int[]{R.drawable.ic_low_battery_4_0, R.drawable.ic_low_battery_4_1, R.drawable.ic_low_battery_4_2, R.drawable.ic_low_battery_4_3, R.drawable.ic_low_battery_4_4});
    }

    public static boolean A(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return C(baseALIoTDevice.getDeviceModel());
    }

    public static boolean B(@Nullable BaseALIoTDevice baseALIoTDevice, EnumWaterLeakStatus enumWaterLeakStatus) {
        if (A(baseALIoTDevice)) {
            return TextUtils.equals(enumWaterLeakStatus.getValue(), ((IoTSubDevice) baseALIoTDevice.getLocalIoTDevice()).getWaterLeakStatus());
        }
        return false;
    }

    public static boolean C(@Nullable String str) {
        return yc0.c.B(str);
    }

    private static double D(@NonNull TriggerLog triggerLog) {
        try {
            return Double.parseDouble(String.valueOf(triggerLog.getParams() != null ? triggerLog.getParams().get("rotate_deg") : null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0.0d;
        }
    }

    public static int E(String str, Integer num) {
        int[] iArr;
        int[] iArr2;
        if (TextUtils.isEmpty(str) || num == null || num.intValue() < 0 || num.intValue() > 100 || (iArr = f23458a.get(r.h(str))) == null || (iArr2 = f23459b.get(Integer.valueOf(iArr.length))) == null) {
            return 0;
        }
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (num.intValue() <= iArr[i11]) {
                return iArr2[i11];
            }
        }
        return 0;
    }

    public static void F(@Nullable FragmentManager fragmentManager, @Nullable BaseALIoTDevice baseALIoTDevice) {
        if (fragmentManager == null || baseALIoTDevice == null || !baseALIoTDevice.isTapoSensor()) {
            return;
        }
        G(fragmentManager, baseALIoTDevice.getDeviceModel());
    }

    public static void G(@Nullable FragmentManager fragmentManager, @Nullable String str) {
        if (fragmentManager == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (x(str)) {
            new MotionSensorReplaceBatteryFragment().showSingle(fragmentManager);
            return;
        }
        if (v(str)) {
            new ContactSensorReplaceBatteryFragment().showSingle(fragmentManager);
            return;
        }
        if (t(str)) {
            ButtonReplaceBatteryFragment.qd(str).showSingle(fragmentManager);
        } else if (z(str)) {
            TempHmdtReplaceBatteryFragment.gd(str).showSingle(fragmentManager);
        } else if (C(str)) {
            new WaterLeakSensorReplaceBatteryFragment().showSingle(fragmentManager);
        }
    }

    public static void H(@Nullable FragmentManager fragmentManager, @Nullable BaseALIoTDevice baseALIoTDevice) {
        if (fragmentManager == null || baseALIoTDevice == null || !baseALIoTDevice.isTapoSensor()) {
            return;
        }
        if (w(baseALIoTDevice)) {
            new MotionSensorResetDeviceGuideFragment().showSingle(fragmentManager);
            return;
        }
        if (u(baseALIoTDevice)) {
            new ContactSensorResetDeviceGuideFragment().showSingle(fragmentManager);
            return;
        }
        if (s(baseALIoTDevice)) {
            ButtonResetDeviceGuideFragment.kd(baseALIoTDevice.getDeviceModel()).showSingle(fragmentManager);
        } else if (y(baseALIoTDevice)) {
            TempHmdtSensorResetDeviceGuideFragment.gd(baseALIoTDevice.getDeviceModel()).showSingle(fragmentManager);
        } else if (A(baseALIoTDevice)) {
            new WaterLeakSensorResetDeviceGuideFragment().showSingle(fragmentManager);
        }
    }

    public static void I(@Nullable FragmentManager fragmentManager, @Nullable BaseALIoTDevice baseALIoTDevice) {
        if (fragmentManager == null || baseALIoTDevice == null || !baseALIoTDevice.isTapoSensor()) {
            return;
        }
        g(baseALIoTDevice.getDeviceModel()).showSingle(fragmentManager);
    }

    public static List<SensorTriggerLogItem> a(List<SensorTriggerLogItem> list) {
        int i11;
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<SensorTriggerLogItem> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SensorTriggerLogItem next = it.next();
            if (next.getIsDate()) {
                arrayList.add(next);
            } else {
                ThingEventLog thingEventLogI = next.getTriggerLog() != null ? mq.b.i(next.getTriggerLog()) : null;
                if (mq.b.h(thingEventLogI)) {
                    arrayList.add(next);
                } else if (ThingEventLogRepositoryImpl.A(thingEventLogI)) {
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            SensorTriggerLogItem sensorTriggerLogItem = (SensorTriggerLogItem) arrayList.get(i12);
            arrayList2.add(sensorTriggerLogItem);
            if (sensorTriggerLogItem.getIsDate() && ((SensorTriggerLogItem) arrayList.get(i12 + 1)).getIsDate()) {
                arrayList2.add(new SensorTriggerLogItem(2, null, new TriggerLog(ThingEventLogRepositoryImpl.j(sensorTriggerLogItem.getTimestamp().longValue() / 1000))));
            }
            i12++;
        }
        SensorTriggerLogItem sensorTriggerLogItem2 = (SensorTriggerLogItem) arrayList.get(i11);
        arrayList2.add(sensorTriggerLogItem2);
        if (sensorTriggerLogItem2.getIsDate()) {
            arrayList2.add(new SensorTriggerLogItem(2, null, new TriggerLog(ThingEventLogRepositoryImpl.j(sensorTriggerLogItem2.getTimestamp().longValue() / 1000))));
        }
        return arrayList2;
    }

    public static int b(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11, int i12) {
        if (com.tplink.libbaseui.base.core.m.i()) {
            switch (a.f23461b[enumSubGCommonAvatarType.ordinal()]) {
                case 1:
                    return R.drawable.kasa_iot_icon_baby_room;
                case 2:
                    return R.drawable.kasa_iot_icon_balcony;
                case 3:
                    return R.drawable.kasa_iot_icon_bathroom;
                case 4:
                    return R.drawable.kasa_iot_icon_bedroom;
                case 5:
                    return R.drawable.kasa_iot_icon_cat_tree;
                case 6:
                    return R.drawable.kasa_iot_icon_coat_room;
                case 7:
                    return R.drawable.kasa_iot_icon_dining_room;
                case 8:
                    return R.drawable.kasa_iot_icon_dog_house;
                case 9:
                    return R.drawable.kasa_iot_icon_entrance;
                case 10:
                    return R.drawable.kasa_iot_icon_fireplace;
                case 11:
                    return R.drawable.kasa_iot_icon_garage;
                case 12:
                    return R.drawable.kasa_iot_icon_gym;
                case 13:
                    return R.drawable.kasa_iot_icon_home;
                case 14:
                    return R.drawable.kasa_iot_icon_kitchen;
                case 15:
                    return R.drawable.kasa_iot_icon_living_room;
                case 16:
                    return R.drawable.kasa_iot_icon_office;
                case 17:
                    return R.drawable.kasa_iot_icon_outdoor;
                case 18:
                    return R.drawable.kasa_iot_icon_safe;
                case 19:
                    return R.drawable.kasa_iot_icon_shop;
                case 20:
                    return R.drawable.kasa_iot_icon_study;
                case 21:
                    return R.drawable.kasa_iot_icon_swimming_pool;
                case 22:
                    return R.drawable.kasa_iot_icon_warehouse;
                case 23:
                    return R.drawable.kasa_iot_icon_window;
                case 24:
                    return R.drawable.kasa_iot_icon_hallway;
                default:
                    return i12;
            }
        }
        switch (a.f23461b[enumSubGCommonAvatarType.ordinal()]) {
            case 1:
                return i11 == 1 ? R.mipmap.baby : i11 == 2 ? R.mipmap.baby_48 : R.mipmap.baby_70;
            case 2:
                return i11 == 1 ? R.mipmap.tree : i11 == 2 ? R.mipmap.tree_48 : R.mipmap.tree_70;
            case 3:
                return i11 == 1 ? R.mipmap.bathroom : i11 == 2 ? R.mipmap.bathroom_48 : R.mipmap.bathroom_70;
            case 4:
                return i11 == 1 ? R.mipmap.bed : i11 == 2 ? R.mipmap.bed_48 : R.mipmap.bed_70;
            case 5:
                return i11 == 1 ? R.mipmap.cat_tree : i11 == 2 ? R.mipmap.cat_tree_48 : R.mipmap.cat_tree_70;
            case 6:
                return i11 == 1 ? R.mipmap.coat_room : i11 == 2 ? R.mipmap.coat_room_48 : R.mipmap.coat_room_70;
            case 7:
                return i11 == 1 ? R.mipmap.dining_room : i11 == 2 ? R.mipmap.dining_room_48 : R.mipmap.dining_room_70;
            case 8:
                return i11 == 1 ? R.mipmap.dog_house : i11 == 2 ? R.mipmap.dog_house_48 : R.mipmap.dog_house_70;
            case 9:
                return i11 == 1 ? R.mipmap.entrance : i11 == 2 ? R.mipmap.entrance_48 : R.mipmap.entrance_70;
            case 10:
                return i11 == 1 ? R.mipmap.fireplace : i11 == 2 ? R.mipmap.fireplace_48 : R.mipmap.fireplace_70;
            case 11:
                return i11 == 1 ? R.mipmap.garage : i11 == 2 ? R.mipmap.garage_48 : R.mipmap.garage_70;
            case 12:
                return i11 == 1 ? R.mipmap.gym : i11 == 2 ? R.mipmap.gym_48 : R.mipmap.gym_70;
            case 13:
                return i11 == 1 ? R.mipmap.iot_house_36 : i11 == 2 ? R.mipmap.iot_house_48 : R.mipmap.iot_house_70;
            case 14:
                return i11 == 1 ? R.mipmap.kitchen : i11 == 2 ? R.mipmap.kitchen_48 : R.mipmap.kitchen_70;
            case 15:
                return i11 == 1 ? R.mipmap.living_room : i11 == 2 ? R.mipmap.living_room_48 : R.mipmap.living_room_70;
            case 16:
                return i11 == 1 ? R.mipmap.office : i11 == 2 ? R.mipmap.office_48 : R.mipmap.office_70;
            case 17:
                return i11 == 1 ? R.mipmap.outdoor : i11 == 2 ? R.mipmap.outdoor_48 : R.mipmap.outdoor_70;
            case 18:
                return i11 == 1 ? R.mipmap.safe : i11 == 2 ? R.mipmap.safe_48 : R.mipmap.safe_70;
            case 19:
                return i11 == 1 ? R.mipmap.shop : i11 == 2 ? R.mipmap.shop_48 : R.mipmap.shop_70;
            case 20:
                return i11 == 1 ? R.mipmap.study : i11 == 2 ? R.mipmap.study_48 : R.mipmap.study_70;
            case 21:
                return i11 == 1 ? R.mipmap.swimming_pool : i11 == 2 ? R.mipmap.swimming_pool_48 : R.mipmap.swimming_pool_70;
            case 22:
                return i11 == 1 ? R.mipmap.warehouse : i11 == 2 ? R.mipmap.warehouse_48 : R.mipmap.warehouse_70;
            case 23:
                return i11 == 1 ? R.mipmap.window : i11 == 2 ? R.mipmap.window_48 : R.mipmap.window_70;
            case 24:
                return i11 == 1 ? R.mipmap.hallway : i11 == 2 ? R.mipmap.hallway_48 : R.mipmap.hallway_70;
            default:
                return i12;
        }
    }

    @NonNull
    public static String c(String str) {
        String string = AppContext.f64084c.getString(R.string.smart_sensor);
        return TextUtils.isEmpty(str) ? string : x(str) ? AppContext.f64084c.getString(R.string.iot_motion_sensor) : v(str) ? AppContext.f64084c.getString(R.string.iot_contact_sensor) : t(str) ? AppContext.f64084c.getString(R.string.smart_button) : string;
    }

    public static Fragment d(@Nullable String str, @Nullable String str2) {
        return x(str) ? new MotionSensorInstallGuideFragment() : v(str) ? new ContactSensorInstallGuideFragment() : t(str) ? new ButtonInstallSelectWayChildFragment() : new MotionSensorInstallGuideFragment();
    }

    public static String e(@Nullable Context context, @Nullable TriggerLog triggerLog) {
        return (context == null || triggerLog == null) ? "" : "motion".equals(triggerLog.getEvent()) ? context.getString(R.string.home_log_triggered_title) : "open".equals(triggerLog.getEvent()) ? context.getString(R.string.smart_trigger_open) : "close".equals(triggerLog.getEvent()) ? context.getString(R.string.closed) : "singleClick".equals(triggerLog.getEvent()) ? context.getString(R.string.smart_trigger_single_tap) : "doubleClick".equals(triggerLog.getEvent()) ? context.getString(R.string.smart_trigger_double_tap) : "rotation".equals(triggerLog.getEvent()) ? D(triggerLog) < 0.0d ? context.getString(R.string.smart_trigger_rotate_anticlockwise) : context.getString(R.string.smart_trigger_rotate_clockwise) : "keepOpen".equals(triggerLog.getEvent()) ? context.getString(R.string.home_trigger_log_keep_open_title, 1) : "waterLeak".equals(triggerLog.getEvent()) ? context.getString(R.string.water_leak) : "waterDry".equals(triggerLog.getEvent()) ? context.getString(R.string.water_leak_solved) : "lowBattery".equals(triggerLog.getEvent()) ? context.getString(R.string.switch_low_battery) : context.getString(R.string.home_log_triggered_title);
    }

    public static String f(@Nullable Context context, @Nullable BaseALIoTDevice baseALIoTDevice, @Nullable TriggerLog triggerLog) {
        if (baseALIoTDevice == null || triggerLog == null || context == null) {
            return "";
        }
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(baseALIoTDevice.getDeviceRegion());
        Date date = new Date(triggerLog.getTimestamp() * 1000);
        return e00.a.q(date, com.tplink.libbaseui.base.utils.a0.l(date, new Date(), timeZoneD) ? com.tplink.libbaseui.base.utils.y.u(context) ? "H:mm" : "h:mm a" : com.tplink.libbaseui.base.utils.y.u(context) ? "MM/dd H:mm" : "MM/dd h:mm a", timeZoneD);
    }

    public static BaseRestartGuideFragment<?> g(@Nullable String str) {
        return x(str) ? new MotionSensorRestartGuideFragment() : v(str) ? new ContactSensorRestartGuideFragment() : t(str) ? ButtonRestartGuideFragment.rd(str) : C(str) ? new WaterLeakSensorRestartGuideFragment() : z(str) ? TempHmdtSensorRestartGuideFragment.jd(str) : new EmptyRestartGuideFragment();
    }

    private static int h(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11, @Nullable String str, @Nullable String str2) {
        int i12;
        int i13 = i11 == 1 ? R.mipmap.iot_button_s200b_36 : i11 == 2 ? R.mipmap.iot_button_s200b_48 : R.mipmap.iot_button_s200b_70;
        if (com.tplink.libbaseui.base.core.m.i()) {
            i13 = R.drawable.kasa_iot_s200b;
        }
        if (!TextUtils.isEmpty(str)) {
            EnumCountry enumCountryFromString = EnumCountry.fromString(str2);
            if (enumCountryFromString == null) {
                enumCountryFromString = com.tplink.iot.view.quicksetup.base.f.a();
            }
            if (str.startsWith("S200D")) {
                if (a.f23460a[enumCountryFromString.ordinal()] != 1) {
                    if (com.tplink.libbaseui.base.core.m.i()) {
                        i13 = R.drawable.kasa_iot_s200d_eu;
                    } else {
                        i12 = i11 == 1 ? 2131234763 : i11 == 2 ? 2131234764 : 2131234765;
                        i13 = i12;
                    }
                } else if (com.tplink.libbaseui.base.core.m.i()) {
                    i13 = R.drawable.kasa_iot_s200d_us;
                } else {
                    i12 = i11 == 1 ? 2131234766 : i11 == 2 ? 2131234767 : 2131234768;
                    i13 = i12;
                }
            }
        }
        return enumSubGCommonAvatarType != null ? b(enumSubGCommonAvatarType, i11, i13) : i13;
    }

    private static int i(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11) {
        int i12 = i11 == 1 ? R.mipmap.iot_sensor_t110_36 : i11 == 2 ? R.mipmap.iot_sensor_t110_48 : R.mipmap.iot_sensor_t110_70;
        if (com.tplink.libbaseui.base.core.m.i()) {
            i12 = R.drawable.kasa_iot_t110;
        }
        return enumSubGCommonAvatarType != null ? b(enumSubGCommonAvatarType, i11, i12) : i12;
    }

    public static int j(String str, String str2, @Nullable String str3) {
        return n(str, 1, str2, str3);
    }

    public static int k(String str, String str2, @Nullable String str3) {
        return n(str, 2, str2, str3);
    }

    public static int l(String str, String str2, @Nullable String str3) {
        return n(str, 3, str2, str3);
    }

    private static int m(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11) {
        int i12 = i11 == 1 ? R.mipmap.iot_sensor_36 : i11 == 2 ? R.mipmap.iot_sensor_48 : R.mipmap.iot_sensor_70;
        if (com.tplink.libbaseui.base.core.m.i()) {
            i12 = R.drawable.kasa_iot_t100;
        }
        return enumSubGCommonAvatarType != null ? b(enumSubGCommonAvatarType, i11, i12) : i12;
    }

    private static int n(String str, int i11, @Nullable String str2, @Nullable String str3) {
        return v(str2) ? i(EnumSubGCommonAvatarType.fromString(str), i11) : t(str2) ? h(EnumSubGCommonAvatarType.fromString(str), i11, str2, str3) : z(str2) ? o(EnumSubGCommonAvatarType.fromString(str), i11, str2, str3) : C(str2) ? p(EnumSubGCommonAvatarType.fromString(str), i11, str2, str3) : m(EnumSubGCommonAvatarType.fromString(str), i11);
    }

    private static int o(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11, @Nullable String str, @Nullable String str2) {
        int i12 = i11 == 1 ? R.mipmap.iot_sensor_t310_36 : i11 == 2 ? R.mipmap.iot_sensor_t310_48 : R.mipmap.iot_sensor_t310_70;
        if (str != null && str.startsWith("T315")) {
            i12 = i11 == 1 ? R.mipmap.iot_sensor_t315_36 : i11 == 2 ? R.mipmap.iot_sensor_t315_48 : R.mipmap.iot_sensor_t315_70;
        }
        if (com.tplink.libbaseui.base.core.m.i()) {
            i12 = (str == null || !str.startsWith("T315")) ? R.drawable.kasa_iot_t310 : R.drawable.kasa_iot_t315;
        }
        return enumSubGCommonAvatarType != null ? b(enumSubGCommonAvatarType, i11, i12) : i12;
    }

    private static int p(EnumSubGCommonAvatarType enumSubGCommonAvatarType, int i11, @Nullable String str, @Nullable String str2) {
        int i12 = i11 == 1 ? R.mipmap.iot_sensor_t300_36 : i11 == 2 ? R.mipmap.iot_sensor_t300_48 : R.mipmap.iot_sensor_t300_70;
        if (com.tplink.libbaseui.base.core.m.i()) {
            i12 = R.drawable.kasa_iot_t300;
        }
        return enumSubGCommonAvatarType != null ? b(enumSubGCommonAvatarType, i11, i12) : i12;
    }

    public static String q(@Nullable Context context, @Nullable BaseALIoTDevice baseALIoTDevice, Long l11) {
        if (baseALIoTDevice == null || l11 == null || l11.longValue() == 0 || context == null) {
            return "";
        }
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(baseALIoTDevice.getDeviceRegion());
        Date date = new Date(l11.longValue() * 1000);
        return e00.a.q(date, com.tplink.libbaseui.base.utils.a0.l(date, new Date(), timeZoneD) ? com.tplink.libbaseui.base.utils.y.u(context) ? "H:mm" : "h:mm a" : com.tplink.libbaseui.base.utils.y.u(context) ? "MM/dd H:mm" : "MM/dd h:mm a", timeZoneD);
    }

    public static boolean r(@Nullable String str) {
        return x(str) || v(str) || t(str);
    }

    public static boolean s(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return t(baseALIoTDevice.getDeviceModel());
    }

    public static boolean t(@Nullable String str) {
        return yc0.c.e(str);
    }

    public static boolean u(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return v(baseALIoTDevice.getDeviceModel());
    }

    public static boolean v(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return yc0.c.p(str);
    }

    public static boolean w(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return x(baseALIoTDevice.getDeviceModel());
    }

    public static boolean x(@Nullable String str) {
        return yc0.c.v(str);
    }

    public static boolean y(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return false;
        }
        return z(baseALIoTDevice.getDeviceModel());
    }

    public static boolean z(@Nullable String str) {
        return yc0.c.A(str);
    }
}
