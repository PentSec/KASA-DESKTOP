package com.tplink.libtapoiotnetwork.bean.sub.params;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: SubDeviceInfoParams.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u00108\u001a\u00020\u00042\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020=0<H\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\"\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\"\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001b\u0010\u0006\"\u0004\b\u001c\u0010\bR\"\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010\bR\"\u0010 \u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u000fR\"\u0010#\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000fR\"\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000fR\"\u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\"\u0010,\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010\u000fR \u0010/\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R \u00105\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00102\"\u0004\b7\u00104¨\u0006>"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/sub/params/SubDeviceInfoParams;", "Lcom/tplink/libtapoiotnetwork/bean/common/params/DeviceInfoParams;", "()V", EnumTRVState.TRV_BOOST, "", "getBoost", "()Ljava/lang/Boolean;", "setBoost", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "defaultBoostTime", "", "getDefaultBoostTime", "()Ljava/lang/Integer;", "setDefaultBoostTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "defaultHoldOnTime", "getDefaultHoldOnTime", "setDefaultHoldOnTime", "frostProtectionOn", "getFrostProtectionOn", "setFrostProtectionOn", "hidden", "getHidden", "setHidden", "holdOn", "getHoldOn", "setHoldOn", "inAlarm", "getInAlarm", "setInAlarm", "maxControlTemp", "getMaxControlTemp", "setMaxControlTemp", "minControlTemp", "getMinControlTemp", "setMinControlTemp", "targetTemp", "getTargetTemp", "setTargetTemp", "tempHumNotification", "getTempHumNotification", "setTempHumNotification", "tempOffset", "getTempOffset", "setTempOffset", "tempUnit", "", "getTempUnit", "()Ljava/lang/String;", "setTempUnit", "(Ljava/lang/String;)V", "waterLeakStatus", "getWaterLeakStatus", "setWaterLeakStatus", "isMatchThingModel", "thingModel", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "toMap", "", "", "libtapoiotnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SubDeviceInfoParams extends DeviceInfoParams {

    @c(EnumTRVState.TRV_BOOST)
    private Boolean boost;

    @c("default_boost_time")
    private Integer defaultBoostTime;

    @c("default_hold_on_time")
    private Integer defaultHoldOnTime;

    @c("frost_protection_on")
    private Boolean frostProtectionOn;

    @c("hidden")
    private Boolean hidden;

    @c(EnumTRVState.TRV_HOLD_ON)
    private Boolean holdOn;

    @c("in_alarm")
    private Boolean inAlarm;

    @c("max_control_temp")
    private Integer maxControlTemp;

    @c("min_control_temp")
    private Integer minControlTemp;

    @c("target_temp")
    private Integer targetTemp;

    @c("temp_humidity_notification")
    private Boolean tempHumNotification;

    @c("temp_offset")
    private Integer tempOffset;

    @c("temp_unit")
    private String tempUnit;

    @c("water_leak_status")
    private String waterLeakStatus;

    public final Boolean getBoost() {
        return this.boost;
    }

    public final Integer getDefaultBoostTime() {
        return this.defaultBoostTime;
    }

    public final Integer getDefaultHoldOnTime() {
        return this.defaultHoldOnTime;
    }

    public final Boolean getFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public final Boolean getHoldOn() {
        return this.holdOn;
    }

    public final Boolean getInAlarm() {
        return this.inAlarm;
    }

    public final Integer getMaxControlTemp() {
        return this.maxControlTemp;
    }

    public final Integer getMinControlTemp() {
        return this.minControlTemp;
    }

    public final Integer getTargetTemp() {
        return this.targetTemp;
    }

    public final Boolean getTempHumNotification() {
        return this.tempHumNotification;
    }

    public final Integer getTempOffset() {
        return this.tempOffset;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final String getWaterLeakStatus() {
        return this.waterLeakStatus;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        return thingModel != null;
    }

    public final void setBoost(Boolean bool) {
        this.boost = bool;
    }

    public final void setDefaultBoostTime(Integer num) {
        this.defaultBoostTime = num;
    }

    public final void setDefaultHoldOnTime(Integer num) {
        this.defaultHoldOnTime = num;
    }

    public final void setFrostProtectionOn(Boolean bool) {
        this.frostProtectionOn = bool;
    }

    public final void setHidden(Boolean bool) {
        this.hidden = bool;
    }

    public final void setHoldOn(Boolean bool) {
        this.holdOn = bool;
    }

    public final void setInAlarm(Boolean bool) {
        this.inAlarm = bool;
    }

    public final void setMaxControlTemp(Integer num) {
        this.maxControlTemp = num;
    }

    public final void setMinControlTemp(Integer num) {
        this.minControlTemp = num;
    }

    public final void setTargetTemp(Integer num) {
        this.targetTemp = num;
    }

    public final void setTempHumNotification(Boolean bool) {
        this.tempHumNotification = bool;
    }

    public final void setTempOffset(Integer num) {
        this.tempOffset = num;
    }

    public final void setTempUnit(String str) {
        this.tempUnit = str;
    }

    public final void setWaterLeakStatus(String str) {
        this.waterLeakStatus = str;
    }

    @Override // com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams
    public Map<String, Object> toMap() {
        HashMap map = new HashMap();
        String str = this.tempUnit;
        if (str != null) {
            map.put("temp_unit", str);
        }
        Integer num = this.targetTemp;
        if (num != null) {
            map.put("target_temp", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.tempOffset;
        if (num2 != null) {
            map.put("temp_offset", Integer.valueOf(num2.intValue()));
        }
        Boolean bool = this.frostProtectionOn;
        if (bool != null) {
            map.put("frost_protection_on", Boolean.valueOf(bool.booleanValue()));
        }
        Integer num3 = this.minControlTemp;
        if (num3 != null) {
            map.put("min_control_temp", Integer.valueOf(num3.intValue()));
        }
        Integer num4 = this.maxControlTemp;
        if (num4 != null) {
            map.put("max_control_temp", Integer.valueOf(num4.intValue()));
        }
        Boolean bool2 = this.inAlarm;
        if (bool2 != null) {
            map.put("in_alarm", Boolean.valueOf(bool2.booleanValue()));
        }
        String str2 = this.waterLeakStatus;
        if (str2 != null) {
            map.put("water_leak_status", str2);
        }
        Integer num5 = this.defaultBoostTime;
        if (num5 != null) {
            map.put("default_boost_time", Integer.valueOf(num5.intValue()));
        }
        Integer num6 = this.defaultHoldOnTime;
        if (num6 != null) {
            map.put("default_hold_on_time", Integer.valueOf(num6.intValue()));
        }
        Boolean bool3 = this.tempHumNotification;
        if (bool3 != null) {
            map.put("temp_humidity_notification", Boolean.valueOf(bool3.booleanValue()));
        }
        Boolean bool4 = this.hidden;
        if (bool4 != null) {
            map.put("hidden", Boolean.valueOf(bool4.booleanValue()));
        }
        return map;
    }
}
