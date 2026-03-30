package com.tplinkra.iot.devices;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.devices.common.AccountSyncResponse;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.DisableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.DiscoveryRequest;
import com.tplinkra.iot.devices.common.DiscoveryResponse;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationRequest;
import com.tplinkra.iot.devices.common.EnableThirdPartyIntegrationResponse;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetDeviceIconRequest;
import com.tplinkra.iot.devices.common.GetDeviceIconResponse;
import com.tplinkra.iot.devices.common.GetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.GetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.GetLinkieOnRequest;
import com.tplinkra.iot.devices.common.GetLinkieOnResponse;
import com.tplinkra.iot.devices.common.GetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.GetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoRequest;
import com.tplinkra.iot.devices.common.GetThirdPartyIntegrationInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.RebootRequest;
import com.tplinkra.iot.devices.common.RebootResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ResetResponse;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceIconRequest;
import com.tplinkra.iot.devices.common.SetDeviceIconResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetLinkieOnRequest;
import com.tplinkra.iot.devices.common.SetLinkieOnResponse;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.SetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetSupHoldOnResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetSupHoldOnRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetSupHoldOnResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.exceptions.UnsupportedCapabilityException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSmartDevice extends Base implements SmartDevice {
    public static final String MODULE = "smartdevice";
    public static final String accountSync = "account_sync";
    public static final String bindCloud = "bindCloud";
    public static final String disableThirdPartyIntegration = "disableThirdPartyIntegration";
    public static final String discover = "discover";
    public static final String enableThirdPartyIntegration = "enableThirdPartyIntegration";
    public static final String getCloudInfo = "getCloudInfo";
    public static final String getDeviceContext = "getDeviceContext";
    public static final String getDeviceIcon = "getDeviceIcon";
    public static final String getDeviceLocation = "getDeviceLocation";
    public static final String getFirmwareList = "getFirmwareList";
    public static final String getLinkieOn = "getLinkieOn";
    public static final String getOnboardingStatus = "getOnboardingStatus";
    public static final String getSupHoldOn = "getSupHoldOn";
    public static final String getSystemInfo = "getSystemInfo";
    public static final String getThirdPartyIntegrationInfo = "getThirdPartyIntegrationInfo";
    public static final String getTime = "getTime";
    public static final String getTimeZone = "getTimeZone";
    public static final String getWiFiInfo = "getWiFiInfo";
    private static final SDKLogger logger = SDKLogger.w(AbstractSmartDevice.class.getName());
    public static final String reboot = "reboot";
    public static final String reset = "reset";
    public static final String scanWiFi = "scanWiFi";
    public static final String setDeviceAlias = "setDeviceAlias";
    public static final String setDeviceIcon = "setDeviceIcon";
    public static final String setDeviceLocation = "setDeviceLocation";
    public static final String setDeviceServer = "setDeviceServer";
    public static final String setLinkieOn = "setLinkieOn";
    public static final String setOnboardingStatus = "setOnboardingStatus";
    public static final String setSupHoldOn = "setSupHoldOn";
    public static final String setTimeZone = "setTimeZone";
    public static final String setWiFiInfo = "setWiFiInfo";
    public static final String unbindCloud = "unbindCloud";
    public static final String updateFw = "updateFw";

    public AbstractSmartDevice(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new SmartDeviceRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<AccountSyncResponse> accountSync(IOTRequest<AccountSyncRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<DisableThirdPartyIntegrationResponse> disableThirdPartyIntegration(IOTRequest<DisableThirdPartyIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.Discoverable
    public IOTResponse<DiscoveryResponse> discover(IOTRequest<DiscoveryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<EnableThirdPartyIntegrationResponse> enableThirdPartyIntegration(IOTRequest<EnableThirdPartyIntegrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public DeviceContext getDeviceContext(String str) {
        return null;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceIconResponse> getDeviceIcon(IOTRequest<GetDeviceIconRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceLocationResponse> getDeviceLocation(IOTRequest<GetDeviceLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetFirmwareListResponse> getFirmwareList(IOTRequest<GetFirmwareListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetLinkieOnResponse> getLinkieOn(IOTRequest<GetLinkieOnRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetOnboardingStatusResponse> getOnboardingStatus(IOTRequest<GetOnboardingStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSupHoldOnResponse> getSupHoldOn(IOTRequest<GetSupHoldOnRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetThirdPartyIntegrationInfoResponse> getThirdPartyIntegrationInfo(IOTRequest<GetThirdPartyIntegrationInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("invalid request"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1971086481:
                if (method.equals(getFirmwareList)) {
                    b11 = 0;
                }
                break;
            case -1936609681:
                if (method.equals(setOnboardingStatus)) {
                    b11 = 1;
                }
                break;
            case -1916955091:
                if (method.equals(getThirdPartyIntegrationInfo)) {
                    b11 = 2;
                }
                break;
            case -1284784445:
                if (method.equals(getDeviceContext)) {
                    b11 = 3;
                }
                break;
            case -1174768586:
                if (method.equals(getSupHoldOn)) {
                    b11 = 4;
                }
                break;
            case -1110834793:
                if (method.equals(setLinkieOn)) {
                    b11 = 5;
                }
                break;
            case -1022254965:
                if (method.equals(getLinkieOn)) {
                    b11 = 6;
                }
                break;
            case -956110856:
                if (method.equals(bindCloud)) {
                    b11 = 7;
                }
                break;
            case -934938715:
                if (method.equals(reboot)) {
                    b11 = 8;
                }
                break;
            case -890413230:
                if (method.equals(scanWiFi)) {
                    b11 = 9;
                }
                break;
            case -887671425:
                if (method.equals(unbindCloud)) {
                    b11 = 10;
                }
                break;
            case -436075059:
                if (method.equals(getCloudInfo)) {
                    b11 = 11;
                }
                break;
            case -392881821:
                if (method.equals(getOnboardingStatus)) {
                    b11 = 12;
                }
                break;
            case -267747323:
                if (method.equals(setWiFiInfo)) {
                    b11 = 13;
                }
                break;
            case -179167495:
                if (method.equals(getWiFiInfo)) {
                    b11 = 14;
                }
                break;
            case -87860581:
                if (method.equals(setTimeZone)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -75121853:
                if (method.equals(getTime)) {
                    b11 = 16;
                }
                break;
            case 719247:
                if (method.equals(getTimeZone)) {
                    b11 = 17;
                }
                break;
            case 108404047:
                if (method.equals(reset)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 273184745:
                if (method.equals(discover)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 312133592:
                if (method.equals(setDeviceAlias)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 344806259:
                if (method.equals("getSystemInfo")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 354591021:
                if (method.equals(setDeviceLocation)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 374224042:
                if (method.equals(setSupHoldOn)) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 483093477:
                if (method.equals(getDeviceIcon)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 1091411309:
                if (method.equals(accountSync)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 1257224689:
                if (method.equals(setDeviceIcon)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 1294743841:
                if (method.equals(getDeviceLocation)) {
                    b11 = 27;
                }
                break;
            case 1322595194:
                if (method.equals(updateFw)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 1595354811:
                if (method.equals(setDeviceServer)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 1983790290:
                if (method.equals(enableThirdPartyIntegration)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 1986527373:
                if (method.equals(disableThirdPartyIntegration)) {
                    b11 = 31;
                }
                break;
        }
        switch (b11) {
            case 0:
                return getFirmwareList(iOTRequest);
            case 1:
                return setOnboardingStatus(iOTRequest);
            case 2:
                return getThirdPartyIntegrationInfo(iOTRequest);
            case 3:
                return getDeviceContext((IOTRequest<GetDeviceContextRequest>) iOTRequest);
            case 4:
                return getSupHoldOn(iOTRequest);
            case 5:
                return setLinkieOn(iOTRequest);
            case 6:
                return getLinkieOn(iOTRequest);
            case 7:
                return bindCloud(iOTRequest);
            case 8:
                return reboot(iOTRequest);
            case 9:
                return scanWiFi(iOTRequest);
            case 10:
                return unbindCloud(iOTRequest);
            case 11:
                return getCloudInfo(iOTRequest);
            case 12:
                return getOnboardingStatus(iOTRequest);
            case 13:
                return setWiFiInfo(iOTRequest);
            case 14:
                return getWiFiInfo(iOTRequest);
            case 15:
                return setTimeZone(iOTRequest);
            case 16:
                return getTime(iOTRequest);
            case 17:
                return getTimeZone(iOTRequest);
            case 18:
                return reset(iOTRequest);
            case 19:
                return discover(iOTRequest);
            case 20:
                return setDeviceAlias(iOTRequest);
            case 21:
                return getSystemInfo(iOTRequest);
            case 22:
                return setDeviceLocation(iOTRequest);
            case 23:
                return setSupHoldOn(iOTRequest);
            case 24:
                return getDeviceIcon(iOTRequest);
            case 25:
                return accountSync(iOTRequest);
            case 26:
                return setDeviceIcon(iOTRequest);
            case 27:
                return getDeviceLocation(iOTRequest);
            case 28:
                return updateFw(iOTRequest);
            case 29:
                return setDeviceServer(iOTRequest);
            case 30:
                return enableThirdPartyIntegration(iOTRequest);
            case 31:
                return disableThirdPartyIntegration(iOTRequest);
            default:
                return iOTRequest.clone(new UnsupportedCapabilityException(method + " not supported."));
        }
    }

    public IOTResponse<RebootResponse> reboot(IOTRequest<RebootRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public List<DeviceContext> resolveVirtualDevices(DeviceContext deviceContext) {
        return null;
    }

    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceIconResponse> setDeviceIcon(IOTRequest<SetDeviceIconRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetLinkieOnResponse> setLinkieOn(IOTRequest<SetLinkieOnRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetOnboardingStatusResponse> setOnboardingStatus(IOTRequest<SetOnboardingStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetSupHoldOnResponse> setSupHoldOn(IOTRequest<SetSupHoldOnRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        iOTRequest.setResponseHandler(responseHandler);
        DeviceCommandQueue.getInstance().insert(this, iOTRequest);
    }
}
