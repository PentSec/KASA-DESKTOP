package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeatures;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class CreateAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccountFeatures f72066a;

    public AccountFeatures getAccountFeatures() {
        return this.f72066a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createAccountFeatures";
    }

    public void setAccountFeatures(AccountFeatures accountFeatures) {
        this.f72066a = accountFeatures;
    }
}
