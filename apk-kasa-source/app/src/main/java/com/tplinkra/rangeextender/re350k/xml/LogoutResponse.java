package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "logoutResponse")
public class LogoutResponse {

    @Element(name = "logoutResult", required = false)
    private String logoutResult;

    public String getLogoutResult() {
        return this.logoutResult;
    }

    public void setLogoutResult(String str) {
        this.logoutResult = str;
    }
}
