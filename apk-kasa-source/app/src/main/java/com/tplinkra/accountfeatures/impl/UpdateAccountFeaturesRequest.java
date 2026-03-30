package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeatures;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccountFeatures f72079a;

    public AccountFeatures getAccountFeatures() {
        return this.f72079a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateAccountFeatures";
    }

    public void setAccountFeatures(AccountFeatures accountFeatures) {
        this.f72079a = accountFeatures;
    }
}
