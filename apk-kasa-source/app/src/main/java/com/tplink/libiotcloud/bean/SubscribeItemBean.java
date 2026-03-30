package com.tplink.libiotcloud.bean;

import android.text.TextUtils;
import com.tplink.libiotcloud.enumerate.EnumMsgSubscribeType;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import w10.c;

/* JADX INFO: loaded from: classes6.dex */
public class SubscribeItemBean implements Serializable {
    private static final int BIT_CAMERA_MOTION = 1;
    public static final int DEVICE_SUBSCRIBE_OFF = 1;
    public static final int DEVICE_SUBSCRIBE_ON = 0;
    private static HashMap<EnumMsgSubscribeType, Integer> subscribeTypeBitMap;
    private String deviceId;
    private int deviceSubscribeOffBit;

    @Deprecated
    private int subscribeBit;

    /* JADX INFO: renamed from: com.tplink.libiotcloud.bean.SubscribeItemBean$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType;

        static {
            int[] iArr = new int[EnumDeviceType.values().length];
            $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType = iArr;
            try {
                iArr[EnumDeviceType.TAPO_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_DOORBELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_REMODEL_KASA_PLUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_HUB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_REMODEL_KASA_HUB.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_SWITCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_REMODEL_KASA_SWITCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_SENSOR.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_ENERGY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.TAPO_REMODEL_KASA_ENERGY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.ROBOVAC.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.KASA_CAMERA.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.KASA_PLUG.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[EnumDeviceType.KASA_HUB.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    static {
        HashMap<EnumMsgSubscribeType, Integer> map = new HashMap<>();
        subscribeTypeBitMap = map;
        map.put(EnumMsgSubscribeType.CAMERA_MOTION, 1);
    }

    public SubscribeItemBean(String str) {
        this.deviceId = str;
    }

    private boolean isDeviceSubscribeByType(EnumMsgSubscribeType enumMsgSubscribeType) {
        Integer num;
        if (enumMsgSubscribeType == null || (num = subscribeTypeBitMap.get(enumMsgSubscribeType)) == null) {
            return false;
        }
        return (num.intValue() & this.deviceSubscribeOffBit) == 0;
    }

    private void subscribeDefaultDeviceType(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
        } else if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
    }

    private void subscribeKasaCamera(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.CAMERA_MOTION.getName());
            list.add(EnumMsgSubscribeType.IOT_DEVICE_MOTION_TRIGGERED_STOP.getName());
            list.add(EnumMsgSubscribeType.CAMERA_CRYING.getName());
            list.add(EnumMsgSubscribeType.CAMERA_AUDIO.getName());
            list.add(EnumMsgSubscribeType.CAMERA_PERSON_DETECTED.getName());
            list.add(EnumMsgSubscribeType.CAMERA_PERSON_ENHANCED.getName());
            list.add(EnumMsgSubscribeType.RING_EVENT.getName());
            list.add(EnumMsgSubscribeType.IOT_DEVICE_MANUAL_RECORDING.getName());
            list.add(EnumMsgSubscribeType.IOT_DEVICE_VIDEO_SUMMARY.getName());
        }
    }

    private void subscribeKasaHub(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.IOT_DEVICE_TRANSACTION_TIMEOUT.getName());
            list.add(EnumMsgSubscribeType.IOT_DOOR_BELL_RING.getName());
        }
    }

    private void subscribeKasaPlug(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.IOT_DEVICE_ACTIVITY.getName());
            list.add(EnumMsgSubscribeType.IOT_DEVICE_TEMP_OVERHEAT.getName());
            list.add(EnumMsgSubscribeType.KASA_KS230_DEVICE_ABNORMAL.getName());
            list.add(EnumMsgSubscribeType.KASA_KS230_DEVICE_LOAD_ABNORMAL.getName());
        }
    }

    private void subscribeTapoCamera(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        list.add(EnumMsgSubscribeType.ANTI_THEFT.getName());
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.CAMERA_MOTION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_AREA_INTRUSION_DETECTION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_LINE_CROSSING_DETECTION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_TAMPERING.getName());
            list.add(EnumMsgSubscribeType.CAMERA_PERSON_DETECTED.getName());
            list.add(EnumMsgSubscribeType.CAMERA_PERSON_ENHANCED.getName());
            list.add(EnumMsgSubscribeType.CAMERA_CRYING.getName());
            list.add(EnumMsgSubscribeType.CAMERA_AUDIO.getName());
            list.add(EnumMsgSubscribeType.GLASS_DETECTION.getName());
            list.add(EnumMsgSubscribeType.MEOW_DETECTION.getName());
            list.add(EnumMsgSubscribeType.BARK_DETECTION.getName());
            list.add(EnumMsgSubscribeType.SMOKE_ALARM_DETECTION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_PET_DETECTED.getName());
            list.add(EnumMsgSubscribeType.CAMERA_VEHICLE_DETECTED.getName());
            list.add(EnumMsgSubscribeType.PICK_UP_PACKAGE_DETECTED.getName());
            list.add(EnumMsgSubscribeType.DELIVER_PACKAGE_DETECTED.getName());
            list.add(EnumMsgSubscribeType.RING_EVENT.getName());
            list.add(EnumMsgSubscribeType.MISS_RING_EVENT.getName());
            list.add(EnumMsgSubscribeType.CHARGING_PRIVACY_MODE_ENABLE.getName());
            list.add(EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.getName());
        }
    }

    private void subscribeTapoEnergy(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.TAPO_THERMOSTAT_RADIATOR_VALVE.getName());
        }
        list.add(EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName());
    }

    private void subscribeTapoHub(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.TAPO_HUB_TRIGGERED.getName());
            list.add(EnumMsgSubscribeType.CAMERA_SD_NEED_INITIALIZATION.getName());
            list.add(EnumMsgSubscribeType.CAMERA_SD_INSUFFICIENT_STORAGE.getName());
        }
    }

    private void subscribeTapoPlug(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.DEVICE_ACTIVITY.getName());
        }
        list.add(EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName());
    }

    private void subscribeTapoRobovac(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.ROBOT_BATTERY_EXCEPTION_EVENT.getName());
            list.add(EnumMsgSubscribeType.ROBOT_CLEAN_RELATIVE_EVENT.getName());
            list.add(EnumMsgSubscribeType.ROBOT_LOCATE_FAIL_EVENT.getName());
            list.add(EnumMsgSubscribeType.ROBOT_ISSUE_DETECTED.getName());
        }
    }

    private void subscribeTapoSensor(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.TAPO_MOTION_SENSOR_TRIGGERED.getName());
            list.add(EnumMsgSubscribeType.TAPO_CONTACT_SENSOR_TRIGGERED.getName());
            list.add(EnumMsgSubscribeType.TAPO_SMART_BUTTON_TRIGGERED.getName());
        }
        list.add(EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName());
        list.add(EnumMsgSubscribeType.TAPO_SENSOR_FREQUENTLY_TRIGGERED.getName());
    }

    private void subscribeTapoSwitch(List<String> list, boolean z11, boolean z12) {
        if (z11 && this.deviceSubscribeOffBit == 0 && z12) {
            list.add(EnumMsgSubscribeType.ALL.getName());
            return;
        }
        if (z11) {
            list.add(EnumMsgSubscribeType.NEW_FIRMWARE.getName());
        }
        list.add(EnumMsgSubscribeType.TAPO_DEVICE_LOW_BATTERY.getName());
        if (isSubscribeCameraMotion() && z12) {
            list.add(EnumMsgSubscribeType.TAPO_SMART_SWITCH_TRIGGERED.getName());
        }
    }

    public void addSubscribeFunc(EnumMsgSubscribeType enumMsgSubscribeType) {
        Integer num;
        if (enumMsgSubscribeType == null || (num = subscribeTypeBitMap.get(enumMsgSubscribeType)) == null) {
            return;
        }
        int iIntValue = this.deviceSubscribeOffBit | num.intValue();
        this.deviceSubscribeOffBit = iIntValue;
        this.deviceSubscribeOffBit = num.intValue() ^ iIntValue;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public int getDeviceSubscribeOffBit() {
        return this.deviceSubscribeOffBit;
    }

    @Deprecated
    public int getSubscribeBit() {
        return this.subscribeBit;
    }

    public boolean isSubscribeCameraMotion() {
        return isDeviceSubscribeByType(EnumMsgSubscribeType.CAMERA_MOTION);
    }

    @Deprecated
    public boolean isSubscribeCameraMotionOld() {
        return (this.subscribeBit & 4) == 4;
    }

    @Deprecated
    public boolean isSubscribeNewFirmwareOld() {
        return (this.subscribeBit & 1) == 1;
    }

    public void removeSubscribeFunc(EnumMsgSubscribeType enumMsgSubscribeType) {
        Integer num;
        if (enumMsgSubscribeType == null || (num = subscribeTypeBitMap.get(enumMsgSubscribeType)) == null) {
            return;
        }
        this.deviceSubscribeOffBit = num.intValue() | this.deviceSubscribeOffBit;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceSubscribeOffBit(int i11) {
        this.deviceSubscribeOffBit = i11;
    }

    @Deprecated
    public void setSubscribeBit(int i11) {
        this.subscribeBit = i11;
    }

    public List<String> toSubscribeList(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.deviceId)) {
            boolean zK = c.K();
            boolean zB = c.b();
            switch (AnonymousClass1.$SwitchMap$com$tplink$libutility$enumerate$EnumDeviceType[(TextUtils.isEmpty(str) ? EnumDeviceType.UNKNOWN : EnumDeviceType.fromType(str)).ordinal()]) {
                case 1:
                case 2:
                    subscribeTapoCamera(arrayList, zK, zB);
                    break;
                case 3:
                case 4:
                    subscribeTapoPlug(arrayList, zK, zB);
                    break;
                case 5:
                case 6:
                    subscribeTapoHub(arrayList, zK, zB);
                    break;
                case 7:
                case 8:
                    subscribeTapoSwitch(arrayList, zK, zB);
                    break;
                case 9:
                    subscribeTapoSensor(arrayList, zK, zB);
                    break;
                case 10:
                case 11:
                    subscribeTapoEnergy(arrayList, zK, zB);
                    break;
                case 12:
                    subscribeTapoRobovac(arrayList, zK, zB);
                    break;
                case 13:
                    subscribeKasaCamera(arrayList, zK, zB);
                    break;
                case 14:
                    subscribeKasaPlug(arrayList, zK, zB);
                    break;
                case 15:
                    subscribeKasaHub(arrayList, zK, zB);
                    break;
                default:
                    subscribeDefaultDeviceType(arrayList, zK, zB);
                    break;
            }
        }
        return arrayList;
    }

    public SubscribeItemBean(String str, int i11) {
        this.deviceId = str;
        this.deviceSubscribeOffBit = i11;
    }
}
