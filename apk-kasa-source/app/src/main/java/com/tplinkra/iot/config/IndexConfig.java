package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class IndexConfig {

    @Element(name = "Alias", required = false)
    private String alias;

    @Element(name = "BulkIndexSize", required = false)
    private Integer bulkIndexSize;

    @Element(name = "Interval", required = false)
    private String interval;

    @Element(name = "MaxIntervals", required = false)
    private Integer maxIntervals;

    @Element(name = "Name")
    private String name;

    @Element(name = "Type")
    private String type;

    public String getAlias() {
        return this.alias;
    }

    public Integer getBulkIndexSize() {
        return this.bulkIndexSize;
    }

    public String getInterval() {
        return this.interval;
    }

    public long getLowerBoundInMs() {
        String str;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        if (this.maxIntervals == null || (str = this.interval) == null) {
            return 0L;
        }
        str.hashCode();
        switch (str) {
            case "MINUTE":
                iIntValue = this.maxIntervals.intValue();
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            case "DAY":
                iIntValue2 = this.maxIntervals.intValue();
                iIntValue3 = iIntValue2 * 24;
                iIntValue = iIntValue3 * 60;
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            case "HOUR":
                iIntValue3 = this.maxIntervals.intValue();
                iIntValue = iIntValue3 * 60;
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            case "WEEK":
                iIntValue2 = this.maxIntervals.intValue() * 7;
                iIntValue3 = iIntValue2 * 24;
                iIntValue = iIntValue3 * 60;
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            case "YEAR":
                iIntValue4 = this.maxIntervals.intValue() * 365;
                iIntValue2 = iIntValue4 * 30;
                iIntValue3 = iIntValue2 * 24;
                iIntValue = iIntValue3 * 60;
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            case "MONTH":
                iIntValue4 = this.maxIntervals.intValue();
                iIntValue2 = iIntValue4 * 30;
                iIntValue3 = iIntValue2 * 24;
                iIntValue = iIntValue3 * 60;
                return System.currentTimeMillis() - (((long) (iIntValue * 60)) * 1000);
            default:
                throw new RuntimeException("Interval: " + this.interval + " not supported.");
        }
    }

    public Integer getMaxIntervals() {
        return this.maxIntervals;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setBulkIndexSize(Integer num) {
        this.bulkIndexSize = num;
    }

    public void setInterval(String str) {
        this.interval = str;
    }

    public void setMaxIntervals(Integer num) {
        this.maxIntervals = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
