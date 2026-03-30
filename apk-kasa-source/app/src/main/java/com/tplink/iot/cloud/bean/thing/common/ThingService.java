package com.tplink.iot.cloud.bean.thing.common;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingService {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24869id;
    private List<ThingProperty> inputParams = new ArrayList();
    private List<ThingProperty> outputParams = new ArrayList();

    public String getId() {
        return this.f24869id;
    }

    public List<ThingProperty> getInputParams() {
        return this.inputParams;
    }

    public List<ThingProperty> getOutputParams() {
        return this.outputParams;
    }

    public void setId(String str) {
        this.f24869id = str;
    }

    public void setInputParams(List<ThingProperty> list) {
        this.inputParams = list;
    }

    public void setOutputParams(List<ThingProperty> list) {
        this.outputParams = list;
    }
}
