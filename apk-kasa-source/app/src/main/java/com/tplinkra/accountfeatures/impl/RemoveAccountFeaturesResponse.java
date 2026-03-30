package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeatures;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RemoveAccountFeaturesResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<AccountFeatures> f72075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<AccountFeatures> f72076b;

    public List<AccountFeatures> getDeleted() {
        return this.f72075a;
    }

    public List<AccountFeatures> getUpdated() {
        return this.f72076b;
    }

    public void setDeleted(List<AccountFeatures> list) {
        this.f72075a = list;
    }

    public void setUpdated(List<AccountFeatures> list) {
        this.f72076b = list;
    }
}
