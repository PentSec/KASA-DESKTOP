package com.tplinkra.router.iotrouter.xml;

import com.tplinkra.router.iotrouter.api.SOAPAction;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = SOAPAction.NAMESPACE)
@Root(name = "WpaInfo")
public class WpaInfo {

    @Element(name = "encryption", required = false)
    private Encryption encryption;

    @Element(name = "password", required = false)
    private String password;

    public Encryption getEncryption() {
        return this.encryption;
    }

    public String getPassword() {
        return this.password;
    }

    public void setEncryption(Encryption encryption) {
        this.encryption = encryption;
    }

    public void setPassword(String str) {
        this.password = str;
    }
}
