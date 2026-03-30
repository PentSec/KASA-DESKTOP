package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "rebootResponse")
public class RebootResponse {

    @Element(name = "rebootResult", required = false)
    private String rebootResult;

    public String getRebootResult() {
        return this.rebootResult;
    }

    public void setRebootResult(String str) {
        this.rebootResult = str;
    }
}
