package com.tplinkra.accountfeatures.impl;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f72068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f72069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f72071d;

    public Boolean getAccountOnly() {
        return this.f72069b;
    }

    public Boolean getAll() {
        return this.f72068a;
    }

    public List<String> getDeviceIds() {
        return this.f72071d;
    }

    public String getKey() {
        return this.f72070c;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteAccountFeatures";
    }

    public void setAccountOnly(Boolean bool) {
        this.f72069b = bool;
    }

    public void setAll(Boolean bool) {
        this.f72068a = bool;
    }

    public void setDeviceIds(List<String> list) {
        this.f72071d = list;
    }

    public void setKey(String str) {
        this.f72070c = str;
    }
}
