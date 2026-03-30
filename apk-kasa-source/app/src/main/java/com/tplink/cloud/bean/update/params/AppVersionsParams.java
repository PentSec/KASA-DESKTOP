package com.tplink.cloud.bean.update.params;

/* JADX INFO: loaded from: classes3.dex */
public class AppVersionsParams extends AppVersionParams {
    private int versionCode;

    public AppVersionsParams() {
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public void setVersionCode(int i11) {
        this.versionCode = i11;
    }

    public AppVersionsParams(String str, String str2, String str3, int i11) {
        super(str, str2, str3);
        this.versionCode = i11;
    }
}
