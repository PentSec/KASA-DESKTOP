package com.tplinkra.iot.config.json;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class JsonConfig {

    @Element(name = "GsonAdapters", required = false)
    private GsonAdapters gsonAdapters;

    public GsonAdapters getGsonAdapters() {
        return this.gsonAdapters;
    }

    public void setGsonAdapters(GsonAdapters gsonAdapters) {
        this.gsonAdapters = gsonAdapters;
    }
}
