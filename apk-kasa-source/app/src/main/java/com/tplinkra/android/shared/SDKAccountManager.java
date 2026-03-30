package com.tplinkra.android.shared;

/* JADX INFO: loaded from: classes4.dex */
public class SDKAccountManager {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SDKAccountManager f72121b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72122a;

    public static SDKAccountManager getInstance() {
        if (f72121b == null) {
            f72121b = new SDKAccountManager();
        }
        return f72121b;
    }

    public String getPassword() {
        String str = this.f72122a;
        return str != null ? str : "";
    }

    public void setPassword(String str) {
        this.f72122a = str;
    }
}
