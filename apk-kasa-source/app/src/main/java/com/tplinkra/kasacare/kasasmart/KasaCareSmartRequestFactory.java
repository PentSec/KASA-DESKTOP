package com.tplinkra.kasacare.kasasmart;

import com.tplinkra.iot.AbstractRequestFactory;
import com.tplinkra.kasacare.kasasmart.imp.RetrieveKasaCareHomeRequest;
import com.tplinkra.kasacare.kasasmart.imp.RetrieveKasaCareHomeResponse;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareSmartRequestFactory extends AbstractRequestFactory {
    public KasaCareSmartRequestFactory() {
        super("kasasmart/kasacare-v3");
    }

    @Override // com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        this.requestClzMap.put("retrieveKasaCareHome", RetrieveKasaCareHomeRequest.class);
        this.responseClzMap.put("retrieveKasaCareHome", RetrieveKasaCareHomeResponse.class);
    }
}
