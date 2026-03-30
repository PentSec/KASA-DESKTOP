package com.tplinkra.iot.context;

/* JADX INFO: loaded from: classes7.dex */
public class AccountTokenInstance {
    private static AccountTokenInstance singleton;
    private String token;

    public static AccountTokenInstance getInstance() {
        if (singleton == null) {
            singleton = new AccountTokenInstance();
        }
        return singleton;
    }

    public String getRefreshedToken() {
        return this.token;
    }

    public void refreshToken(String str) {
        this.token = str;
    }
}
