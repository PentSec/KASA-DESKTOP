package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "pause_internet_accessResponse")
public class PauseInternetAccessResponse {

    @Element(name = "pause_internet_accessResult", required = false)
    private String pauseInternetAccessResult;

    public String getPauseInternetAccessResult() {
        return this.pauseInternetAccessResult;
    }

    public void setPauseInternetAccessResult(String str) {
        this.pauseInternetAccessResult = str;
    }
}
