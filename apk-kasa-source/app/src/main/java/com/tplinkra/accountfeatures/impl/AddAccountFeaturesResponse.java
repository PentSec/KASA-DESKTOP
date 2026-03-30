package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeatures;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AddAccountFeaturesResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<AccountFeatures> f72065a;

    public List<AccountFeatures> getAccountFeatures() {
        return this.f72065a;
    }

    public void setAccountFeatures(List<AccountFeatures> list) {
        this.f72065a = list;
    }
}
