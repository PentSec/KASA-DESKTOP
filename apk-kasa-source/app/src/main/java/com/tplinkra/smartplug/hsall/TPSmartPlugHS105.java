package com.tplinkra.smartplug.hsall;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoRequest;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartPlugHS105 extends TPSmartPlugV2 {
    private static final SDKLogger logger = SDKLogger.v(TPSmartPlugHS105.class);

    public TPSmartPlugHS105(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<DisableThirdPartyIntegrationResponse> disableThirdPartyIntegration(IOTRequest<DisableThirdPartyIntegrationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newWeaveCommand(TPSmartPlugCommand.Weave.Disable.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DisableThirdPartyIntegrationResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.weave.disable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DisableThirdPartyIntegrationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<EnableThirdPartyIntegrationResponse> enableThirdPartyIntegration(IOTRequest<EnableThirdPartyIntegrationRequest> iOTRequest) {
        TPSmartPlugCommand.Weave weave;
        try {
            checkRequired(iOTRequest);
            TPSmartPlugCommand tPSmartPlugCommandNewWeaveCommand = TPSmartPlugUtils.newWeaveCommand(TPSmartPlugCommand.Weave.SetTicket.class);
            tPSmartPlugCommandNewWeaveCommand.weave.set_ticket.ticket = ((EnableThirdPartyIntegrationRequest) iOTRequest.getData()).getTicket();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewWeaveCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EnableThirdPartyIntegrationResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.weave.set_ticket : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            EnableThirdPartyIntegrationResponse enableThirdPartyIntegrationResponse = new EnableThirdPartyIntegrationResponse();
            if (tPSmartPlugResponse != null && (weave = tPSmartPlugResponse.weave) != null) {
                enableThirdPartyIntegrationResponse.setStatus(weave.set_ticket.status);
                enableThirdPartyIntegrationResponse.setErrorCode(tPSmartPlugResponse.weave.set_ticket.error_code);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, enableThirdPartyIntegrationResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetThirdPartyIntegrationInfoResponse> getThirdPartyIntegrationInfo(IOTRequest<GetThirdPartyIntegrationInfoRequest> iOTRequest) {
        TPSmartPlugCommand.Weave weave;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newWeaveCommand(TPSmartPlugCommand.Weave.GetInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetThirdPartyIntegrationInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.weave.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetThirdPartyIntegrationInfoResponse getThirdPartyIntegrationInfoResponse = new GetThirdPartyIntegrationInfoResponse();
            if (tPSmartPlugResponse != null && (weave = tPSmartPlugResponse.weave) != null) {
                getThirdPartyIntegrationInfoResponse.setDeamonRunning(weave.get_info.daemon_running);
                getThirdPartyIntegrationInfoResponse.setRegistration(tPSmartPlugResponse.weave.get_info.registration);
                getThirdPartyIntegrationInfoResponse.setRegistrationStatus(tPSmartPlugResponse.weave.get_info.reg_status);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getThirdPartyIntegrationInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
