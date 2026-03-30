package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.legalese.model.UserConsent;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveUserConsentResponse extends Response {
    private UserConsent userConsent;

    public UserConsent getUserConsent() {
        return this.userConsent;
    }

    public void setUserConsent(UserConsent userConsent) {
        this.userConsent = userConsent;
    }
}
