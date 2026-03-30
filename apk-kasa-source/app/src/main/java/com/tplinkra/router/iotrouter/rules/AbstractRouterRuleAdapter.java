package com.tplinkra.router.iotrouter.rules;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.router.iotrouter.rules.impl.ListRouterRulesRequest;
import com.tplinkra.router.iotrouter.rules.impl.ListRouterRulesResponse;
import com.tplinkra.router.iotrouter.scenes.impl.GetSoapMessageRequest;
import com.tplinkra.router.iotrouter.scenes.impl.GetSoapMessageResponse;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRouterRuleAdapter extends Base implements RouterRuleAdapter {
    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "rules/iotrouter";
    }

    public IOTResponse<GetSoapMessageResponse> getSoapMessage(IOTRequest<GetSoapMessageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListRouterRulesResponse> listRules(IOTRequest<ListRouterRulesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals(AbstractSmartActions.listRules)) {
            return listRules(iOTRequest);
        }
        if (method.equals("getSoapMessage")) {
            return getSoapMessage(iOTRequest);
        }
        return null;
    }
}
