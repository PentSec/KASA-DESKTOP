package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "set_timezoneResponse")
public class SetTimezoneResponse {

    @Element(name = "set_timezoneResult", required = false)
    private String setTimezoneResult;

    public String getSetTimezoneResult() {
        return this.setTimezoneResult;
    }

    public void setSetTimezoneResult(String str) {
        this.setTimezoneResult = str;
    }
}
