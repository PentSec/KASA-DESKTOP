package com.tplink.iot.cloud.bean.thing.common;

import com.google.gson.e;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingPropertySpec {
    private String itemType;
    private double max;
    private double min;
    private double step;
    private String unit;
    private List<String> values;
    private e whiteList;

    public String getItemType() {
        return this.itemType;
    }

    public double getMax() {
        return this.max;
    }

    public double getMin() {
        return this.min;
    }

    public double getStep() {
        return this.step;
    }

    public String getUnit() {
        return this.unit;
    }

    public List<String> getValues() {
        return this.values;
    }

    public e getWhiteList() {
        return this.whiteList;
    }

    public void setItemType(String str) {
        this.itemType = str;
    }

    public void setMax(double d11) {
        this.max = d11;
    }

    public void setMin(double d11) {
        this.min = d11;
    }

    public void setStep(double d11) {
        this.step = d11;
    }

    public void setUnit(String str) {
        this.unit = str;
    }

    public void setValues(List<String> list) {
        this.values = list;
    }

    public void setWhiteList(e eVar) {
        this.whiteList = eVar;
    }
}
