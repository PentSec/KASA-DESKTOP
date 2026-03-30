package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AmazonSESConfig {

    @Element(name = "Region", required = false)
    private String region;

    @Element(name = "SourceArn", required = false)
    private String sourceArn;

    public String getRegion() {
        return this.region;
    }

    public String getSourceArn() {
        return this.sourceArn;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setSourceArn(String str) {
        this.sourceArn = str;
    }
}
