package com.tplinkra.router.iotrouter;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.IOTControl;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SensorStatus;
import com.tplinkra.tpcommon.tprouter.TPRouterUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRouterDeviceStateHelper {
    private static final SDKLogger logger = SDKLogger.v(IOTRouterDeviceStateHelper.class);

    /* JADX INFO: renamed from: com.tplinkra.router.iotrouter.IOTRouterDeviceStateHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory;

        static {
            int[] iArr = new int[ControlCategory.values().length];
            $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory = iArr;
            try {
                iArr[ControlCategory.CONTROL_TP_SENSITIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[ControlCategory.CONTROL_ON_OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[ControlCategory.CONTROL_LEVEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[ControlCategory.CONTROL_COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[ControlCategory.CONTROL_SATURATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[ControlCategory.CONTROL_ID_COLOR_TEMP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    IOTRouterDeviceStateHelper() {
    }

    private LightDeviceState createLightDeviceState(Map<ControlCategory, IOTControl> map) {
        LightDeviceState lightDeviceState = new LightDeviceState();
        LightState lightState = new LightState();
        lightState.setMode(LightMode.NORMAL);
        lightDeviceState.setLightState(lightState);
        HashMap map2 = new HashMap();
        for (Map.Entry<ControlCategory, IOTControl> entry : map.entrySet()) {
            ControlCategory key = entry.getKey();
            IOTControl value = entry.getValue();
            int i11 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[key.ordinal()];
            if (i11 == 2) {
                lightState.setRelayState(value.getStatus());
                insertControlStatusFlag(value, map2);
                lightDeviceState.setLastUpdateTimestamp(value.getTimestamp());
            } else if (i11 == 3) {
                lightState.setBrightness(value.getStatus());
                insertControlStatusFlag(value, map2);
            } else if (i11 == 4) {
                lightState.setHue(Integer.valueOf(TPRouterUtils.e(value.getStatus().intValue())));
                lightState.setSaturation(Integer.valueOf(TPRouterUtils.f(value.getStatus().intValue())));
                insertControlStatusFlag(value, map2);
            } else if (i11 == 5) {
                lightState.setSaturation(value.getStatus());
                insertControlStatusFlag(value, map2);
            } else if (i11 == 6) {
                lightState.setColorTemperature(value.getStatus());
                insertControlStatusFlag(value, map2);
            }
        }
        lightDeviceState.setControlStatusFlags(map2);
        return lightDeviceState;
    }

    private LockDeviceState createLockDeviceState(IOTControl iOTControl) {
        LockDeviceState lockDeviceState = new LockDeviceState();
        LockState lockStateValueOf = LockState.DOOR_LOCK_OFF;
        Integer status = iOTControl.getStatus();
        if (status != null) {
            lockStateValueOf = LockState.valueOf(status);
        }
        lockDeviceState.setLockState(lockStateValueOf);
        HashMap map = new HashMap();
        insertControlStatusFlag(iOTControl, map);
        lockDeviceState.setControlStatusFlags(map);
        lockDeviceState.setLastUpdateTimestamp(iOTControl.getTimestamp());
        return lockDeviceState;
    }

    private SensorDeviceState createSensorDeviceState(IOTControl iOTControl, Map<ControlCategory, IOTControl> map) {
        SensorDeviceState sensorDeviceState = new SensorDeviceState();
        SensorStatus sensorStatusValueOf = SensorStatus.NOT_TRIGGERED;
        Integer status = iOTControl.getStatus();
        if (status != null) {
            sensorStatusValueOf = SensorStatus.valueOf(status);
        }
        sensorDeviceState.setSensorStatus(sensorStatusValueOf);
        HashMap map2 = new HashMap();
        insertControlStatusFlag(iOTControl, map2);
        sensorDeviceState.setControlStatusFlags(map2);
        sensorDeviceState.setLastUpdateTimestamp(iOTControl.getTimestamp());
        for (Map.Entry<ControlCategory, IOTControl> entry : map.entrySet()) {
            ControlCategory key = entry.getKey();
            IOTControl value = entry.getValue();
            if (AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$router$impl$ControlCategory[key.ordinal()] == 1) {
                sensorDeviceState.setSensitivity(value.getStatus());
                insertControlStatusFlag(value, map2);
            }
        }
        return sensorDeviceState;
    }

    private IOTControl getSensorControl(Map<ControlCategory, IOTControl> map) {
        ControlCategory controlCategory = ControlCategory.CONTROL_OPEN_CLOSE;
        if (map.containsKey(controlCategory)) {
            return map.get(controlCategory);
        }
        ControlCategory controlCategory2 = ControlCategory.CONTROL_ID_MOTION;
        if (map.containsKey(controlCategory2)) {
            return map.get(controlCategory2);
        }
        return null;
    }

    private void insertControlStatusFlag(IOTControl iOTControl, Map<String, Integer> map) {
        if (iOTControl == null || iOTControl.getStatusFlag() == null) {
            return;
        }
        map.put(iOTControl.getControlCategory().value(), iOTControl.getStatusFlag());
    }

    private boolean isLightControl(Map<ControlCategory, IOTControl> map) {
        return map.containsKey(ControlCategory.CONTROL_ON_OFF) || map.containsKey(ControlCategory.CONTROL_LEVEL) || map.containsKey(ControlCategory.CONTROL_COLOR) || map.containsKey(ControlCategory.CONTROL_SATURATION) || map.containsKey(ControlCategory.CONTROL_ID_COLOR_TEMP);
    }

    @Nullable
    public DeviceState convert(DeviceCategory deviceCategory, Map<ControlCategory, IOTControl> map) {
        IOTControl sensorControl = getSensorControl(map);
        DeviceState deviceStateCreateSensorDeviceState = sensorControl != null ? createSensorDeviceState(sensorControl, map) : null;
        ControlCategory controlCategory = ControlCategory.CONTROL_DOOR_LOCK;
        if (map.containsKey(controlCategory)) {
            deviceStateCreateSensorDeviceState = createLockDeviceState(map.get(controlCategory));
        }
        return (DeviceCategory.DEVICE_LIGHT_BULB.equals(deviceCategory) && isLightControl(map)) ? createLightDeviceState(map) : deviceStateCreateSensorDeviceState;
    }
}
