package com.tplinkra.rangeextender.re350k.xml;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "apply_changesResponse")
public class ApplyChangesResponse {

    @Element(name = "apply_changesResult", required = false)
    private String applyChangesResult;

    public String getApplyChangesResult() {
        return this.applyChangesResult;
    }

    public void setApplyChangesResult(String str) {
        this.applyChangesResult = str;
    }
}
