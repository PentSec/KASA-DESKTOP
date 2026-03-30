package com.tplink.iot.cloud.bean.thing.common;

import com.tplink.iot.cloud.bean.common.MapJsonAdapter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Map;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRuleGuardMode {

    @b(MapJsonAdapter.class)
    @c("alarm_time")
    private Map<String, Object> alarmTime;

    @c("alarm_type")
    private String alarmType;

    @c("alarm_volume")
    private String alarmVolume;

    @c("device_id_list")
    private List<String> deviceIdList;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24865id;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GuardMode {
        public static final String AWAY = "away";
        public static final String HOME = "home";
        public static final String SLEEP = "sleep";
    }

    public ThingRuleGuardMode(String str, List<String> list, String str2, String str3, Map<String, Object> map) {
        this.f24865id = str;
        this.deviceIdList = list;
        this.alarmType = str2;
        this.alarmVolume = str3;
        this.alarmTime = map;
    }

    public Map<String, Object> getAlarmTime() {
        return this.alarmTime;
    }

    public String getAlarmType() {
        return this.alarmType;
    }

    public String getAlarmVolume() {
        return this.alarmVolume;
    }

    public List<String> getDeviceIdList() {
        return this.deviceIdList;
    }

    public String getId() {
        return this.f24865id;
    }

    public void setAlarmTime(Map<String, Object> map) {
        this.alarmTime = map;
    }

    public void setAlarmType(String str) {
        this.alarmType = str;
    }

    public void setAlarmVolume(String str) {
        this.alarmVolume = str;
    }

    public void setDeviceIdList(List<String> list) {
        this.deviceIdList = list;
    }

    public void setId(String str) {
        this.f24865id = str;
    }
}
