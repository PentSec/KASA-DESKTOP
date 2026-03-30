package com.tplink.libtapocameranetwork.bean;

import android.text.TextUtils;
import com.tplink.libtapocameranetwork.model.LastAlarmInfo;
import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CameraLastEvent implements Serializable {

    @c("alarm_time")
    private long alarmTime;

    @c("alarm_type")
    private String alarmType;

    public CameraLastEvent(LastAlarmInfo lastAlarmInfo) {
        this.alarmType = lastAlarmInfo.getAlarmType();
        this.alarmTime = getLongValue(lastAlarmInfo.getAlarmTime());
    }

    private long getLongValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    public long getAlarmTime() {
        return this.alarmTime;
    }

    public String getAlarmType() {
        return this.alarmType;
    }

    public void setAlarmTime(long j11) {
        this.alarmTime = j11;
    }

    public void setAlarmType(String str) {
        this.alarmType = str;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CameraLastEvent m94clone() {
        CameraLastEvent cameraLastEvent = new CameraLastEvent();
        cameraLastEvent.alarmType = this.alarmType;
        cameraLastEvent.alarmTime = this.alarmTime;
        return cameraLastEvent;
    }

    public CameraLastEvent() {
    }
}
