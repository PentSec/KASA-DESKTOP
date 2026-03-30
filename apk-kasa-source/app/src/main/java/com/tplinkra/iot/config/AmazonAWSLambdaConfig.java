package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class AmazonAWSLambdaConfig {

    @Element(name = "Alias", required = false)
    private String alias;

    @Element(name = "Name", required = false)
    private String name;

    @Element(name = "SourceARN", required = false)
    private String sourceArn;

    public String getAlias() {
        return this.alias;
    }

    public String getName() {
        return this.name;
    }

    public String getSourceArn() {
        return this.sourceArn;
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSourceArn(String str) {
        this.sourceArn = str;
    }
}
