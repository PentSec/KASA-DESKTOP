package com.tplink.cloud.bean.update.result;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppVersionsResult {
    private List<AppVersionResult> appVersions = new ArrayList();

    public List<AppVersionResult> getAppVersions() {
        return this.appVersions;
    }

    public void setAppVersions(List<AppVersionResult> list) {
        this.appVersions = list;
    }
}
