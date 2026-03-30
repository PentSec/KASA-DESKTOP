package com.tplinkra.router.iotrouter.rules;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.CreateRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.DeleteRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesRequest;
import com.tplinkra.router.iotrouter.rules.impl.ListRulesResponse;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.ReadRuleResponse;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleRequest;
import com.tplinkra.router.iotrouter.rules.impl.UpdateRuleResponse;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRouterRules extends ComplianceService implements RouterRules {
    public AbstractRouterRules(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new RouterRulesRequestFactory());
    }

    public IOTResponse<CreateRuleResponse> createRule(IOTRequest<CreateRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteRuleResponse> deleteRule(IOTRequest<DeleteRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "router/rules";
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListRulesResponse> listRules(IOTRequest<ListRulesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ReadRuleResponse> readRule(IOTRequest<ReadRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateRuleResponse> updateRule(IOTRequest<UpdateRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "listRules":
                return listRules(iOTRequest);
            case "readRule":
                return readRule(iOTRequest);
            case "updateRule":
                return updateRule(iOTRequest);
            case "createRule":
                return createRule(iOTRequest);
            case "deleteRule":
                return deleteRule(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
