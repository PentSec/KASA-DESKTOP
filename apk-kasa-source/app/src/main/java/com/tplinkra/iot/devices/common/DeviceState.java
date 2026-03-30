package com.tplinkra.iot.devices.common;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.j;
import com.google.gson.m;
import com.google.gson.n;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.pii.PII;
import com.tplinkra.common.utils.Utils;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceState implements Serializable {
    private String activeMode;
    private Integer batteryLevel;
    private Map<String, Integer> controlStatusFlags;
    private String deviceServerUrl;
    private String deviceState;
    private Long deviceTimeDifference;
    private String feature;
    private Boolean isUpdating;
    private Integer lastUpdateTimestamp;

    @PII
    private Double latitude;

    @PII
    private Double longitude;
    private NextAction nextAction;
    private Long systemTime;
    private Integer connectionUnavailableCount = 0;
    private Long lastConnectionUnavailableTime = 0L;
    private Boolean ignoreConnectionUnavailableTracking = Boolean.FALSE;
    private String typeUri = getClass().getName();

    public static final class DeviceStateDeserializer implements g<DeviceState> {
        private static final SDKLogger logger = SDKLogger.v(DeviceStateDeserializer.class);
        private static final Gson gson = new Gson();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public DeviceState deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            Class cls;
            Class<?> cls2;
            j jVarF = hVar.f();
            String strW = Utils.W(jVarF, "typeUri");
            cls = DeviceState.class;
            if (Utils.h0(strW)) {
                return (DeviceState) gson.g(jVarF, cls);
            }
            try {
                cls2 = Class.forName(strW);
            } catch (ClassNotFoundException e11) {
                logger.n(e11.getMessage(), e11);
                cls2 = null;
            }
            return (DeviceState) gson.g(jVarF, cls2 != null ? cls2 : DeviceState.class);
        }
    }

    public static class DeviceStateSerializer implements n<DeviceState> {
        @Override // com.google.gson.n
        public h serialize(DeviceState deviceState, Type type, m mVar) {
            return JsonUtils.q(deviceState);
        }
    }

    public String getActiveMode() {
        return this.activeMode;
    }

    public Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public Integer getConnectionUnavailableCount() {
        return this.connectionUnavailableCount;
    }

    public Map<String, Integer> getControlStatusFlags() {
        return this.controlStatusFlags;
    }

    public String getDeviceServerUrl() {
        return this.deviceServerUrl;
    }

    public String getDeviceState() {
        return this.deviceState;
    }

    public Long getDeviceTimeDifference() {
        return this.deviceTimeDifference;
    }

    public String getFeature() {
        return this.feature;
    }

    public Long getLastConnectionUnavailableTime() {
        return this.lastConnectionUnavailableTime;
    }

    public Integer getLastUpdateTimestamp() {
        return this.lastUpdateTimestamp;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public DeviceState getNew() {
        return new DeviceState();
    }

    public NextAction getNextAction() {
        return this.nextAction;
    }

    public Long getSystemTime() {
        return this.systemTime;
    }

    public String getTypeUri() {
        return this.typeUri;
    }

    public Boolean getUpdating() {
        return this.isUpdating;
    }

    public Boolean isIgnoreConnectionUnavailableTracking() {
        return this.ignoreConnectionUnavailableTracking;
    }

    public void merge(DeviceState deviceState) {
        if (deviceState.getUpdating() != null) {
            setUpdating(deviceState.getUpdating());
        }
        if (deviceState.getDeviceState() != null) {
            setDeviceState(deviceState.getDeviceState());
        }
        if (deviceState.getActiveMode() != null) {
            setActiveMode(deviceState.getActiveMode());
        }
        if (deviceState.getFeature() != null) {
            setFeature(deviceState.getFeature());
        }
        if (deviceState.getLatitude() != null) {
            setLatitude(deviceState.getLatitude());
        }
        if (deviceState.getLongitude() != null) {
            setLongitude(deviceState.getLongitude());
        }
        if (deviceState.getNextAction() != null) {
            setNextAction(deviceState.getNextAction());
        }
        if (deviceState.getDeviceTimeDifference() != null) {
            setDeviceTimeDifference(deviceState.getDeviceTimeDifference());
        }
        if (deviceState.getDeviceServerUrl() != null) {
            setDeviceServerUrl(deviceState.getDeviceServerUrl());
        }
        if (deviceState.getConnectionUnavailableCount() != null) {
            setConnectionUnavailableCount(deviceState.getConnectionUnavailableCount());
        }
        if (deviceState.getLastConnectionUnavailableTime() != null) {
            setLastConnectionUnavailableTime(deviceState.getLastConnectionUnavailableTime());
        }
        if (deviceState.isIgnoreConnectionUnavailableTracking() != null) {
            setIgnoreConnectionUnavailableTracking(deviceState.isIgnoreConnectionUnavailableTracking());
        }
        if (deviceState.getBatteryLevel() != null) {
            setBatteryLevel(deviceState.getBatteryLevel());
        }
        if (deviceState.getLastUpdateTimestamp() != null) {
            setLastUpdateTimestamp(deviceState.getLastUpdateTimestamp());
        }
        if (deviceState.getControlStatusFlags() != null) {
            setControlStatusFlags(deviceState.getControlStatusFlags());
        }
    }

    public void setActiveMode(String str) {
        this.activeMode = str;
    }

    public void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public void setConnectionUnavailableCount(Integer num) {
        this.connectionUnavailableCount = num;
    }

    public void setControlStatusFlags(Map<String, Integer> map) {
        this.controlStatusFlags = map;
    }

    public void setDeviceServerUrl(String str) {
        this.deviceServerUrl = str;
    }

    public void setDeviceState(String str) {
        this.deviceState = str;
    }

    public void setDeviceTimeDifference(Long l11) {
        this.deviceTimeDifference = l11;
    }

    public void setFeature(String str) {
        this.feature = str;
    }

    public void setIgnoreConnectionUnavailableTracking(Boolean bool) {
        this.ignoreConnectionUnavailableTracking = bool;
    }

    public void setLastConnectionUnavailableTime(Long l11) {
        this.lastConnectionUnavailableTime = l11;
    }

    public void setLastUpdateTimestamp(Integer num) {
        if (Utils.J(num, 0) > Utils.J(this.lastUpdateTimestamp, 0)) {
            this.lastUpdateTimestamp = num;
        }
    }

    public void setLatitude(Double d11) {
        this.latitude = d11;
    }

    public void setLongitude(Double d11) {
        this.longitude = d11;
    }

    public void setNextAction(NextAction nextAction) {
        this.nextAction = nextAction;
    }

    public void setSystemTime(Long l11) {
        this.systemTime = l11;
    }

    public void setTypeUri(String str) {
        this.typeUri = str;
    }

    public void setUpdating(Boolean bool) {
        this.isUpdating = bool;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public DeviceState mo132clone() {
        DeviceState deviceState = getNew();
        deviceState.merge(this);
        return deviceState;
    }
}
