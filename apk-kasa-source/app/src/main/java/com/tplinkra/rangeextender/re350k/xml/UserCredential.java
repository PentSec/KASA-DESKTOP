package com.tplinkra.rangeextender.re350k.xml;

import com.tplinkra.db.android.model.Device;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Namespace(reference = "http://iot.tpri.tp-link.com/")
@Root(name = "UserCredential")
public class UserCredential {

    @Element(name = "password", required = false)
    private String password;

    @Element(name = Device.USERNAME, required = false)
    private String username;

    public String getPassword() {
        return this.password;
    }

    public String getUsername() {
        return this.username;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
