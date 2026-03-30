package com.tplink.libtpnetwork.IoTNetwork.bean.hub.result;

import com.tplink.iot.cloud.bean.thing.common.ThingRealTimeInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class LoadInfoBean {

    @c("cur_load_num")
    private int curLoadNum;

    @c("load_level")
    private String loadLevel;

    @c("max_load_num")
    private int maxLoadNum;

    @c("memory_usage")
    private int memoryUsage;

    @c("total_memory")
    private int totalMemory;

    @c("used_memory")
    private int usedMemory;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LoadLevel {
        public static final String HIGH = "high";
        public static final String LIGHT = "light";
        public static final String MIDDLE = "middle";
    }

    public LoadInfoBean() {
    }

    private static int getIntValueFromInteger(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int getLoadLevelInt(String str) {
        if (LoadLevel.MIDDLE.equals(str)) {
            return 2;
        }
        return "high".equals(str) ? 3 : 1;
    }

    private static String getRealLoadLevel(int i11, int i12) {
        double d11 = i12;
        double d12 = i11;
        return d11 <= 0.4d * d12 ? "light" : d11 > d12 * 0.8d ? "high" : LoadLevel.MIDDLE;
    }

    public int getCurLoadNum() {
        return this.curLoadNum;
    }

    public String getLoadLevel() {
        return getRealLoadLevel(this.maxLoadNum, this.curLoadNum);
    }

    public int getMaxLoadNum() {
        return this.maxLoadNum;
    }

    public int getMemoryUsage() {
        return this.memoryUsage;
    }

    public int getTotalMemory() {
        return this.totalMemory;
    }

    public int getUsedMemory() {
        return this.usedMemory;
    }

    public void setCurLoadNum(int i11) {
        this.curLoadNum = i11;
    }

    public void setLoadLevel(String str) {
        this.loadLevel = str;
    }

    public void setMaxLoadNum(int i11) {
        this.maxLoadNum = i11;
    }

    public void setMemoryUsage(int i11) {
        this.memoryUsage = i11;
    }

    public void setTotalMemory(int i11) {
        this.totalMemory = i11;
    }

    public void setUsedMemory(int i11) {
        this.usedMemory = i11;
    }

    public LoadInfoBean(ThingRealTimeInfo thingRealTimeInfo) {
        if (thingRealTimeInfo != null) {
            this.usedMemory = getIntValueFromInteger(thingRealTimeInfo.getUsedMemory());
            this.totalMemory = getIntValueFromInteger(thingRealTimeInfo.getTotalMemory());
            this.maxLoadNum = getIntValueFromInteger(thingRealTimeInfo.getMaxLoadNum());
            this.curLoadNum = getIntValueFromInteger(thingRealTimeInfo.getCurLoadNum());
            this.loadLevel = thingRealTimeInfo.getLoadLevel();
        }
    }
}
