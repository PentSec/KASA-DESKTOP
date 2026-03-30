package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeatures;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateAccountFeaturesResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccountFeatures f72080a;

    public AccountFeatures getAccountFeatures() {
        return this.f72080a;
    }

    public void setAccountFeatures(AccountFeatures accountFeatures) {
        this.f72080a = accountFeatures;
    }
}
