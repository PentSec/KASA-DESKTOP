package com.tplink.hellotp.features.accountmanagement.accountsetting;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSettingCountry implements Serializable {
    private String code;
    private Boolean eea;
    private Boolean isSelected;
    private String name;

    public String getCode() {
        return this.code;
    }

    public Boolean getEea() {
        return this.eea;
    }

    public String getName() {
        return this.name;
    }

    public Boolean getSelected() {
        return this.isSelected;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEea(Boolean bool) {
        this.eea = bool;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSelected(Boolean bool) {
        this.isSelected = bool;
    }
}
