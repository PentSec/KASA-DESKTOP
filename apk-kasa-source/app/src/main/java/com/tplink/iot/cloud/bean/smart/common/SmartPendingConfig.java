package com.tplink.iot.cloud.bean.smart.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartPendingConfig {
    public static final int DEFAULT_DELAY_TIME = 5;
    private int delayTime;
    private int mode;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
        public static final int KEEP_FOR_TIME = 0;
        public static final int NOT_UPLOAD = 1;
    }

    public SmartPendingConfig() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartPendingConfig smartPendingConfig = (SmartPendingConfig) obj;
        return this.delayTime == smartPendingConfig.delayTime && this.mode == smartPendingConfig.mode;
    }

    public int getDelayTime() {
        return this.delayTime;
    }

    public int getMode() {
        return this.mode;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.delayTime), Integer.valueOf(this.mode));
    }

    public void setDelayTime(int i11) {
        this.delayTime = i11;
    }

    public void setMode(int i11) {
        this.mode = i11;
    }

    public SmartPendingConfig(int i11, int i12) {
        this.delayTime = i11;
        this.mode = i12;
    }
}
