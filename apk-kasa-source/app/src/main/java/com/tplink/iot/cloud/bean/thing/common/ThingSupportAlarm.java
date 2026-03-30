package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingSupportAlarm {

    @c("alarm_type_list")
    private List<String> alarmTypeList;

    public List<String> getAlarmTypeList() {
        return this.alarmTypeList;
    }

    public void setAlarmTypeList(List<String> list) {
        this.alarmTypeList = list;
    }
}
