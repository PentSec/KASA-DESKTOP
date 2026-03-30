package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: loaded from: classes7.dex */
public class CreateUserConsentRequest extends Request {
    private UserConsent userConsent;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createUserConsent";
    }

    public UserConsent getUserConsent() {
        return this.userConsent;
    }

    public void setUserConsent(UserConsent userConsent) {
        this.userConsent = userConsent;
    }
}
