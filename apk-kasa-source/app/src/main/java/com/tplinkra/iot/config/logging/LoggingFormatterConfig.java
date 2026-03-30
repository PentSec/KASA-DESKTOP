package com.tplinkra.iot.config.logging;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class LoggingFormatterConfig extends LoggingBase {

    @Element(name = "Format", required = true)
    private String format;

    @Element(name = "Name", required = true)
    private String name;

    public String a() {
        return getName().concat(".format").concat(" = ").concat(getFormat()).concat(LoggingBase.f72828a);
    }

    public String getFormat() {
        return this.format;
    }

    public String getName() {
        return this.name;
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
