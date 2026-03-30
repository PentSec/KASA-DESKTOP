package com.tplink.iot.model.kasaDataMigration;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MigrationParamBean {

    @c("appCid")
    private String appCid;

    @c("authorization")
    private String authorization;

    public String getAppCid() {
        return this.appCid;
    }

    public String getAuthorization() {
        return this.authorization;
    }

    public void setAppCid(String str) {
        this.appCid = str;
    }

    public void setAuthorization(String str) {
        this.authorization = str;
    }
}
