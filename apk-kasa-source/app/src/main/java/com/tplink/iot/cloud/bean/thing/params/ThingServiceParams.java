package com.tplink.iot.cloud.bean.thing.params;

import com.google.gson.h;
import com.google.gson.j;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ThingServiceParams {
    private h inputParams;
    private String serviceId;

    public ThingServiceParams() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ThingServiceParams thingServiceParams = (ThingServiceParams) obj;
        return Objects.equals(this.serviceId, thingServiceParams.serviceId) && Objects.equals(this.inputParams, thingServiceParams.inputParams);
    }

    public h getInputParams() {
        return this.inputParams;
    }

    public String getServiceId() {
        return this.serviceId;
    }

    public int hashCode() {
        return Objects.hash(this.serviceId, this.inputParams);
    }

    public void setInputParams(h hVar) {
        this.inputParams = hVar;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public ThingServiceParams(String str) {
        this.serviceId = str;
        this.inputParams = new j();
    }

    public ThingServiceParams(String str, h hVar) {
        this.serviceId = str;
        this.inputParams = hVar;
    }
}
