package com.tplinkra.smartplug.hsall;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetProxyIdRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetProxyIdResponse;
import com.tplinkra.iot.devices.smartplug.impl.NotifyEventRequest;
import com.tplinkra.iot.devices.smartplug.impl.NotifyEventResponse;
import com.tplinkra.iot.devices.smartplug.impl.PeerOnboardStatus;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerCloudInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerCloudInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerDeviceInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerDeviceInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerStaInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerStaInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetProxyIdRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetProxyIdResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetupPeerStatusRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetupPeerStatusResponse;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.SmartPlugFirmwareUpgradeAgent;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class TPProxyDevice extends TPSmartPlug {
    public TPProxyDevice(MessageBroker messageBroker) {
        super(messageBroker);
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetProxyIdResponse> getProxyId(IOTRequest<GetProxyIdRequest> iOTRequest) {
        TPSmartPlugCommand.CnCloud cnCloud;
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.GetProxyId.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetProxyIdResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.get_proxy_id : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetProxyIdResponse getProxyIdResponse = new GetProxyIdResponse();
            if (tPSmartPlugResponse == null || (cnCloud = tPSmartPlugResponse.cnCloud) == null) {
                return iOTResponseCheckError;
            }
            getProxyIdResponse.setProxyId(cnCloud.get_proxy_id.proxy_id);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getProxyIdResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<NotifyEventResponse> notifyEvent(IOTRequest<NotifyEventRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewNetIfCommand = TPSmartPlugUtils.newNetIfCommand(TPSmartPlugCommand.NetIf.NotifyEvent.class);
            tPSmartPlugCommandNewNetIfCommand.netif.notify_event.event = ((NotifyEventRequest) iOTRequest.getData()).getEvent().getValue();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewNetIfCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<NotifyEventResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.netif.notify_event : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new NotifyEventResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerCloudInfoResponse> setPeerCloudInfo(IOTRequest<SetPeerCloudInfoRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewPeerOnboardCommand = TPSmartPlugUtils.newPeerOnboardCommand(TPSmartPlugCommand.PeerOnboard.SetPeerCloudInfo.class);
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_cloud_info.server_url = ((SetPeerCloudInfoRequest) iOTRequest.getData()).getServer_url();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_cloud_info.sef_server_url = ((SetPeerCloudInfoRequest) iOTRequest.getData()).getSef_server_url();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_cloud_info.proxy_id = ((SetPeerCloudInfoRequest) iOTRequest.getData()).getProxy_id();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_cloud_info.username = ((SetPeerCloudInfoRequest) iOTRequest.getData()).getUsername();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_cloud_info.password = ((SetPeerCloudInfoRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPeerOnboardCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPeerCloudInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.peerOnboard.set_peer_cloud_info : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPeerCloudInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerDeviceInfoResponse> setPeerDeviceInfo(IOTRequest<SetPeerDeviceInfoRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewPeerOnboardCommand = TPSmartPlugUtils.newPeerOnboardCommand(TPSmartPlugCommand.PeerOnboard.SetPeerDeviceInfo.class);
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.alias = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getAlias();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.longitude_i = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getLongitude_i();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.latitude_i = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getLatitude_i();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.year = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getYear();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.month = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getMonth();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.mday = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getMday();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.hour = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getHour();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.min = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getMin();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_device_info.sec = ((SetPeerDeviceInfoRequest) iOTRequest.getData()).getSec();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPeerOnboardCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPeerDeviceInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.peerOnboard.set_peer_device_info : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPeerDeviceInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerStaInfoResponse> setPeerStaInfo(IOTRequest<SetPeerStaInfoRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewPeerOnboardCommand = TPSmartPlugUtils.newPeerOnboardCommand(TPSmartPlugCommand.PeerOnboard.SetPeerStaInfo.class);
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.ssid = ((SetPeerStaInfoRequest) iOTRequest.getData()).getSsid();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.key_type = ((SetPeerStaInfoRequest) iOTRequest.getData()).getKey_type();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.password = ((SetPeerStaInfoRequest) iOTRequest.getData()).getPassword();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.peer_ssid = ((SetPeerStaInfoRequest) iOTRequest.getData()).getPeer_ssid();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.peer_key_type = ((SetPeerStaInfoRequest) iOTRequest.getData()).getPeer_key_type();
            tPSmartPlugCommandNewPeerOnboardCommand.peerOnboard.set_peer_stainfo.peer_password = ((SetPeerStaInfoRequest) iOTRequest.getData()).getPeer_password();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewPeerOnboardCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPeerStaInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.peerOnboard.set_peer_stainfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPeerStaInfoResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetProxyIdResponse> setProxyId(IOTRequest<SetProxyIdRequest> iOTRequest) {
        try {
            TPSmartPlugCommand tPSmartPlugCommandNewCloudCommand = TPSmartPlugUtils.newCloudCommand(TPSmartPlugCommand.CnCloud.SetProxyId.class);
            tPSmartPlugCommandNewCloudCommand.cnCloud.set_proxy_id.proxy_id = ((SetProxyIdRequest) iOTRequest.getData()).getProxyId();
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, tPSmartPlugCommandNewCloudCommand).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetProxyIdResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.cnCloud.set_proxy_id : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetProxyIdResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetupPeerStatusResponse> setupPeerStatus(IOTRequest<SetupPeerStatusRequest> iOTRequest) {
        TPSmartPlugCommand.PeerOnboard peerOnboard;
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newPeerOnboardCommand(TPSmartPlugCommand.PeerOnboard.SetupPeerStatus.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetupPeerStatusResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.peerOnboard.setup_peer_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetupPeerStatusResponse setupPeerStatusResponse = new SetupPeerStatusResponse();
            if (tPSmartPlugResponse != null && (peerOnboard = tPSmartPlugResponse.peerOnboard) != null) {
                setupPeerStatusResponse.setStatus(PeerOnboardStatus.fromValue(peerOnboard.setup_peer_status.status));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setupPeerStatusResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        return new SmartPlugFirmwareUpgradeAgent(iOTRequest, SmartPlugFirmwareUpgradeAgent.FirmwareUpgradeVersion.v2).send();
    }
}
