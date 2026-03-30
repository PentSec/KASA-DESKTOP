package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "resume_internet_accessResponse")
public class ResumeInternetAccessResponse {

    @Element(name = "resume_internet_accessResult", required = false)
    private String resumeInternetAccessResult;

    public String getResumeInternetAccessResult() {
        return this.resumeInternetAccessResult;
    }

    public void setResumeInternetAccessResult(String str) {
        this.resumeInternetAccessResult = str;
    }
}
