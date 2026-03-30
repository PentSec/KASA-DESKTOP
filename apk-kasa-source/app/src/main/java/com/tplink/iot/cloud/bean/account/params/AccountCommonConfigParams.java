package com.tplink.iot.cloud.bean.account.params;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class AccountCommonConfigParams {
    private String homeAssistantCompatibility;

    public AccountCommonConfigParams(String str) {
        this.homeAssistantCompatibility = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.homeAssistantCompatibility, ((AccountCommonConfigParams) obj).homeAssistantCompatibility);
    }

    public String getHomeAssistantCompatibility() {
        return this.homeAssistantCompatibility;
    }

    public int hashCode() {
        return Objects.hash(this.homeAssistantCompatibility);
    }

    public void setHomeAssistantCompatibility(String str) {
        this.homeAssistantCompatibility = str;
    }
}
