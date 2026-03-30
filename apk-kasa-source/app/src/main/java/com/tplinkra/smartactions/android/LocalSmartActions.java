package com.tplinkra.smartactions.android;

import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.LocationSupplier;
import com.tplinkra.iot.authentication.TimezoneSupplier;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.SmartActionsUtils;
import com.tplinkra.smartactions.impl.CreateRuleRequest;
import com.tplinkra.smartactions.impl.CreateRuleResponse;
import com.tplinkra.smartactions.impl.DeleteDeviceRequest;
import com.tplinkra.smartactions.impl.DeleteDeviceResponse;
import com.tplinkra.smartactions.impl.DeleteRuleRequest;
import com.tplinkra.smartactions.impl.DeleteRuleResponse;
import com.tplinkra.smartactions.impl.DisableRuleRequest;
import com.tplinkra.smartactions.impl.DisableRuleResponse;
import com.tplinkra.smartactions.impl.EnableRuleRequest;
import com.tplinkra.smartactions.impl.EnableRuleResponse;
import com.tplinkra.smartactions.impl.ListRulesRequest;
import com.tplinkra.smartactions.impl.ListRulesResponse;
import com.tplinkra.smartactions.impl.RetrieveQuotaRequest;
import com.tplinkra.smartactions.impl.RetrieveQuotaResponse;
import com.tplinkra.smartactions.impl.RetrieveRuleRequest;
import com.tplinkra.smartactions.impl.RetrieveRuleResponse;
import com.tplinkra.smartactions.impl.UpdateRuleRequest;
import com.tplinkra.smartactions.impl.UpdateRuleResponse;
import com.tplinkra.smartactions.model.Rule;

/* JADX INFO: loaded from: classes7.dex */
public class LocalSmartActions extends AbstractSmartActions {
    private static final SDKLogger logger = SDKLogger.v(LocalSmartActions.class);
    private LocationSupplier locationSupplier;
    private CloudClient smartActionsClient;
    private TimezoneSupplier timezoneSupplier;

    public LocalSmartActions(MessageBroker messageBroker, LocationSupplier locationSupplier, TimezoneSupplier timezoneSupplier) {
        super(messageBroker);
        SmartActionsUtils.setCronProvider(new AndroidQuartzCronProvider());
        this.smartActionsClient = ClientFactory.getSmartActionsClient();
        this.locationSupplier = locationSupplier;
        this.timezoneSupplier = timezoneSupplier;
    }

    private void checkError(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            throw new GeneralException("Iot response is null");
        }
        if (iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
            if (iOTResponse.getErrorCode() != null) {
                throw new IOTRuntimeException(iOTResponse.getErrorCode(), iOTResponse.getMsg());
            }
            if (iOTResponse.getException() == null) {
                throw new GeneralException("Internal Server Error");
            }
            throw new GeneralException(iOTResponse.getException());
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<CreateRuleResponse> createRule(IOTRequest<CreateRuleRequest> iOTRequest) {
        try {
            CreateRuleRequest createRuleRequest = (CreateRuleRequest) iOTRequest.getData();
            IOTUtils.b(createRuleRequest, "data");
            Rule rule = createRuleRequest.getRule();
            IOTUtils.b(rule, "data.rule");
            LocalSmartActionsValidator.d().b(iOTRequest).c(this.locationSupplier).d(this.timezoneSupplier).a().r(rule);
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (CreateRuleResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<DeleteDeviceResponse> deleteDevice(IOTRequest<DeleteDeviceRequest> iOTRequest) {
        try {
            DeleteDeviceRequest deleteDeviceRequest = (DeleteDeviceRequest) iOTRequest.getData();
            IOTUtils.b(deleteDeviceRequest, "data");
            IOTUtils.b(deleteDeviceRequest.getDeviceId(), "data.deviceId");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteDeviceResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<DeleteRuleResponse> deleteRule(IOTRequest<DeleteRuleRequest> iOTRequest) {
        try {
            DeleteRuleRequest deleteRuleRequest = (DeleteRuleRequest) iOTRequest.getData();
            IOTUtils.b(deleteRuleRequest, "data");
            IOTUtils.b(deleteRuleRequest.getId(), "data.id");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DeleteRuleResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<DisableRuleResponse> disableRule(IOTRequest<DisableRuleRequest> iOTRequest) {
        try {
            DisableRuleRequest disableRuleRequest = (DisableRuleRequest) iOTRequest.getData();
            IOTUtils.b(disableRuleRequest, "data");
            IOTUtils.b(disableRuleRequest.getId(), "data.id");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (DisableRuleResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<EnableRuleResponse> enableRule(IOTRequest<EnableRuleRequest> iOTRequest) {
        try {
            EnableRuleRequest enableRuleRequest = (EnableRuleRequest) iOTRequest.getData();
            IOTUtils.b(enableRuleRequest, "data");
            IOTUtils.b(enableRuleRequest.getId(), "data.id");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (EnableRuleResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<ListRulesResponse> listRules(IOTRequest<ListRulesRequest> iOTRequest) {
        try {
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (ListRulesResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<RetrieveQuotaResponse> retrieveQuota(IOTRequest<RetrieveQuotaRequest> iOTRequest) {
        try {
            RetrieveQuotaRequest retrieveQuotaRequest = (RetrieveQuotaRequest) iOTRequest.getData();
            IOTUtils.b(retrieveQuotaRequest, "data");
            IOTUtils.b(retrieveQuotaRequest.getKey(), "key");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrieveQuotaResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<RetrieveRuleResponse> retrieveRule(IOTRequest<RetrieveRuleRequest> iOTRequest) {
        try {
            RetrieveRuleRequest retrieveRuleRequest = (RetrieveRuleRequest) iOTRequest.getData();
            IOTUtils.b(retrieveRuleRequest, "data");
            IOTUtils.b(retrieveRuleRequest.getId(), "data.id");
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, (RetrieveRuleResponse) iOTResponseInvoke.getData());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartactions.AbstractSmartActions
    public IOTResponse<UpdateRuleResponse> updateRule(IOTRequest<UpdateRuleRequest> iOTRequest) {
        try {
            UpdateRuleRequest updateRuleRequest = (UpdateRuleRequest) iOTRequest.getData();
            IOTUtils.b(updateRuleRequest, "data");
            Rule rule = updateRuleRequest.getRule();
            IOTUtils.b(rule, "data.rule");
            LocalSmartActionsValidator.d().b(iOTRequest).c(this.locationSupplier).d(this.timezoneSupplier).a().r(rule);
            IOTResponse iOTResponseInvoke = this.smartActionsClient.invoke(iOTRequest);
            checkError(iOTResponseInvoke);
            UpdateRuleResponse updateRuleResponse = (UpdateRuleResponse) iOTResponseInvoke.getData();
            updateRuleResponse.setRule(rule);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateRuleResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
