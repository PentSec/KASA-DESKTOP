package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class EmailTemplate {

    @Element(name = "Location")
    private String location;

    @Element(name = "Type")
    private String type;

    public String getLocation() {
        return this.location;
    }

    public String getType() {
        return this.type;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
