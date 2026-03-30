package com.tplinkra.iot.devices.router;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.router.impl.AddParentalControlRequest;
import com.tplinkra.iot.devices.router.impl.AddParentalControlResponse;
import com.tplinkra.iot.devices.router.impl.BlockClientRequest;
import com.tplinkra.iot.devices.router.impl.BlockClientResponse;
import com.tplinkra.iot.devices.router.impl.ChangePasswordRequest;
import com.tplinkra.iot.devices.router.impl.ChangePasswordResponse;
import com.tplinkra.iot.devices.router.impl.CloneWanMacRequest;
import com.tplinkra.iot.devices.router.impl.CloneWanMacResponse;
import com.tplinkra.iot.devices.router.impl.CloseIOTNetworkEnrollmentRequest;
import com.tplinkra.iot.devices.router.impl.CloseIOTNetworkEnrollmentResponse;
import com.tplinkra.iot.devices.router.impl.CloseIOTNetworkRequest;
import com.tplinkra.iot.devices.router.impl.CloseIOTNetworkResponse;
import com.tplinkra.iot.devices.router.impl.ConfigureGuestWiFiRequest;
import com.tplinkra.iot.devices.router.impl.ConfigureGuestWiFiResponse;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.ControlIOTDeviceResponse;
import com.tplinkra.iot.devices.router.impl.DeleteParentalControlRequest;
import com.tplinkra.iot.devices.router.impl.DisableGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.DisableGuestWirelessResponse;
import com.tplinkra.iot.devices.router.impl.DisableWirelessRequest;
import com.tplinkra.iot.devices.router.impl.DisableWirelessResponse;
import com.tplinkra.iot.devices.router.impl.EnableGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.EnableGuestWirelessResponse;
import com.tplinkra.iot.devices.router.impl.EnableWirelessRequest;
import com.tplinkra.iot.devices.router.impl.EnableWirelessResponse;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneRequest;
import com.tplinkra.iot.devices.router.impl.ExecuteIOTSceneResponse;
import com.tplinkra.iot.devices.router.impl.ForceIOTDeviceResetRequest;
import com.tplinkra.iot.devices.router.impl.ForceIOTDeviceResetResponse;
import com.tplinkra.iot.devices.router.impl.GetBlockedClientCountRequest;
import com.tplinkra.iot.devices.router.impl.GetBlockedClientCountResponse;
import com.tplinkra.iot.devices.router.impl.GetClientsRequest;
import com.tplinkra.iot.devices.router.impl.GetClientsResponse;
import com.tplinkra.iot.devices.router.impl.GetGuestWiFiCredentialsRequest;
import com.tplinkra.iot.devices.router.impl.GetGuestWiFiCredentialsResponse;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.GetGuestWirelessResponse;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceInfoRequest;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceInfoResponse;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceListRequest;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceListResponse;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceRemoveStatusRequest;
import com.tplinkra.iot.devices.router.impl.GetIOTDeviceRemoveStatusResponse;
import com.tplinkra.iot.devices.router.impl.GetInternetSpeedRequest;
import com.tplinkra.iot.devices.router.impl.GetInternetSpeedResponse;
import com.tplinkra.iot.devices.router.impl.GetParentalControlInfoRequest;
import com.tplinkra.iot.devices.router.impl.GetParentalControlInfoResponse;
import com.tplinkra.iot.devices.router.impl.GetRegionRequest;
import com.tplinkra.iot.devices.router.impl.GetRegionResponse;
import com.tplinkra.iot.devices.router.impl.GetScreenAccessPinRequest;
import com.tplinkra.iot.devices.router.impl.GetScreenAccessPinResponse;
import com.tplinkra.iot.devices.router.impl.GetWANConfigRequest;
import com.tplinkra.iot.devices.router.impl.GetWANConfigResponse;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityRequest;
import com.tplinkra.iot.devices.router.impl.GetWANConnectivityResponse;
import com.tplinkra.iot.devices.router.impl.GetWirelessConfigRequest;
import com.tplinkra.iot.devices.router.impl.GetWirelessConfigResponse;
import com.tplinkra.iot.devices.router.impl.ListBlockedClientsRequest;
import com.tplinkra.iot.devices.router.impl.ListBlockedClientsResponse;
import com.tplinkra.iot.devices.router.impl.LoginRequest;
import com.tplinkra.iot.devices.router.impl.LoginResponse;
import com.tplinkra.iot.devices.router.impl.LogoutRequest;
import com.tplinkra.iot.devices.router.impl.LogoutResponse;
import com.tplinkra.iot.devices.router.impl.NotifyOnboardingStatusRequest;
import com.tplinkra.iot.devices.router.impl.NotifyOnboardingStatusResponse;
import com.tplinkra.iot.devices.router.impl.NotifyScreenAccessPinRequest;
import com.tplinkra.iot.devices.router.impl.NotifyScreenAccessPinResponse;
import com.tplinkra.iot.devices.router.impl.OpenIOTNetworkEnrollmentRequest;
import com.tplinkra.iot.devices.router.impl.OpenIOTNetworkEnrollmentResponse;
import com.tplinkra.iot.devices.router.impl.PauseClientInternetAccessRequest;
import com.tplinkra.iot.devices.router.impl.PauseClientInternetAccessResponse;
import com.tplinkra.iot.devices.router.impl.RemoveIOTDeviceRequest;
import com.tplinkra.iot.devices.router.impl.RemoveIOTDeviceResponse;
import com.tplinkra.iot.devices.router.impl.ResumeClientInternetAccessRequest;
import com.tplinkra.iot.devices.router.impl.ResumeClientInternetAccessResponse;
import com.tplinkra.iot.devices.router.impl.SetClientNicknameRequest;
import com.tplinkra.iot.devices.router.impl.SetClientNicknameResponse;
import com.tplinkra.iot.devices.router.impl.SetGuestWiFiRequest;
import com.tplinkra.iot.devices.router.impl.SetGuestWiFiResponse;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualRequest;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessDualResponse;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessRequest;
import com.tplinkra.iot.devices.router.impl.SetGuestWirelessResponse;
import com.tplinkra.iot.devices.router.impl.SetIOTDeviceNameRequest;
import com.tplinkra.iot.devices.router.impl.SetIOTDeviceNameResponse;
import com.tplinkra.iot.devices.router.impl.SetLoginCredentialsRequest;
import com.tplinkra.iot.devices.router.impl.SetLoginCredentialsResponse;
import com.tplinkra.iot.devices.router.impl.SetParentalContentRestrictionsRequest;
import com.tplinkra.iot.devices.router.impl.SetParentalContentRestrictionsResponse;
import com.tplinkra.iot.devices.router.impl.SetParentalControlInfoRequest;
import com.tplinkra.iot.devices.router.impl.SetParentalControlInfoResponse;
import com.tplinkra.iot.devices.router.impl.SetRegionRequest;
import com.tplinkra.iot.devices.router.impl.SetRegionResponse;
import com.tplinkra.iot.devices.router.impl.SetTimeRequest;
import com.tplinkra.iot.devices.router.impl.SetTimeResponse;
import com.tplinkra.iot.devices.router.impl.SetWANConfigRequest;
import com.tplinkra.iot.devices.router.impl.SetWANConfigResponse;
import com.tplinkra.iot.devices.router.impl.SetWiFiRequest;
import com.tplinkra.iot.devices.router.impl.SetWiFiResponse;
import com.tplinkra.iot.devices.router.impl.SetWirelessAdvancedRequest;
import com.tplinkra.iot.devices.router.impl.SetWirelessAdvancedResponse;
import com.tplinkra.iot.devices.router.impl.SetWirelessDualRequest;
import com.tplinkra.iot.devices.router.impl.SetWirelessDualResponse;
import com.tplinkra.iot.devices.router.impl.SetWirelessRequest;
import com.tplinkra.iot.devices.router.impl.SetWirelessResponse;
import com.tplinkra.iot.devices.router.impl.StartInternetSpeedTestRequest;
import com.tplinkra.iot.devices.router.impl.StartInternetSpeedTestResponse;
import com.tplinkra.iot.devices.router.impl.StopForceIOTDeviceResetRequest;
import com.tplinkra.iot.devices.router.impl.StopForceIOTDeviceResetResponse;
import com.tplinkra.iot.devices.router.impl.UnblockClientRequest;
import com.tplinkra.iot.devices.router.impl.UnblockClientResponse;
import com.tplinkra.iot.devices.router.impl.UpdateParentalControlRequest;
import com.tplinkra.iot.devices.router.impl.UpdateParentalControlResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRouter extends AbstractSmartDevice implements Router {
    public static final String MODULE = "router";
    public static final String addParentalControl = "addParentalControl";
    public static final String blockClient = "blockClient";
    public static final String changePassword = "changePassword";
    public static final String cloneWanMac = "cloneWanMac";
    public static final String closeIOTNetwork = "closeIOTNetwork";
    public static final String closeIOTNetworkEnrollment = "closeIOTNetworkEnrollment";
    public static final String configureGuestWiFi = "configureGuestWiFi";
    public static final String controlIOTDevice = "controlIOTDevice";
    public static final String deleteParentalControl = "deleteParentalControl";
    public static final String disableGuestWireless = "disableGuestWireless";
    public static final String disableWireless = "disableWireless";
    public static final String enableGuestWireless = "enableGuestWireless";
    public static final String enableWireless = "enableWireless";
    public static final String executeIOTScene = "executeIOTScene";
    public static final String forceIOTDeviceReset = "forceIOTDeviceReset";
    public static final String getBlockedClientCount = "getBlockedClientCount";
    public static final String getBlockedClientList = "getBlockedClientList";
    public static final String getClients = "getClients";
    public static final String getGuestWiFiCredentials = "getGuestWiFiCredentials";
    public static final String getGuestWireless = "getGuestWireless";
    public static final String getIOTDeviceInfo = "getIOTDeviceInfo";
    public static final String getIOTDeviceList = "getIOTDeviceList";
    public static final String getIOTDeviceRemoveStatus = "getIOTDeviceRemoveStatus";
    public static final String getInternetSpeed = "getInternetSpeed";
    public static final String getParentalControlInfo = "getParentalControlInfo";
    public static final String getRegion = "getRegion";
    public static final String getScreenAccessPin = "getScreenAccessPin";
    public static final String getWANConfig = "getWANConfig";
    public static final String getWANConnectivity = "getWANConnectivity";
    public static final String getWirelessConfig = "getWirelessConfig";
    public static final String listBlockedClients = "listBlockedClients";
    public static final String login = "login";
    public static final String logout = "logout";
    public static final String notifyOnboardingStatus = "notifyOnboardingStatus";
    public static final String notifyScreenAccessPin = "notifyScreenAccessPin";
    public static final String openIOTNetworkEnrollment = "openIOTNetworkEnrollment";
    public static final String pauseClientInternetAccess = "pauseClientInternetAccess";
    public static final String removeIOTDevice = "removeIOTDevice";
    public static final String resumeClientInternetAccess = "resumeClientInternetAccess";
    public static final String setClientNickname = "setClientNickname";
    public static final String setGuestWiFi = "setGuestWiFi";
    public static final String setGuestWireless = "setGuestWireless";
    public static final String setGuestWirelessDual = "setGuestWirelessDual";
    public static final String setIOTDeviceName = "setIOTDeviceName";
    public static final String setLoginCredentials = "setLoginCredentials";
    public static final String setParentalContentRestrictions = "setParentalContentRestrictions";
    public static final String setParentalControlInfo = "setParentalControlInfo";
    public static final String setRegion = "setRegion";
    public static final String setTime = "setTime";
    public static final String setWANConfig = "setWANConfig";
    public static final String setWiFi = "setWiFi";
    public static final String setWireless = "setWireless";
    public static final String setWirelessAdvanced = "setWirelessAdvanced";
    public static final String setWirelessDual = "setWirelessDual";
    public static final String startInternetSpeedTest = "startInternetSpeedTest";
    public static final String stopForceIOTDeviceReset = "stopForceIOTDeviceReset";
    public static final String unblockClient = "unblockClient";
    public static final String updateParentalControl = "updateParentalControl";

    public AbstractRouter(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new RouterRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<AddParentalControlResponse> addParentalControl(IOTRequest<AddParentalControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<BlockClientResponse> blockClient(IOTRequest<BlockClientRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ChangePasswordResponse> changePassword(IOTRequest<ChangePasswordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<CloneWanMacResponse> cloneWanMac(IOTRequest<CloneWanMacRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<CloseIOTNetworkResponse> closeIOTNetwork(IOTRequest<CloseIOTNetworkRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<CloseIOTNetworkEnrollmentResponse> closeIOTNetworkEnrollment(IOTRequest<CloseIOTNetworkEnrollmentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ConfigureGuestWiFiResponse> configureGuestWiFi(IOTRequest<ConfigureGuestWiFiRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ControlIOTDeviceResponse> controlIOTDevice(IOTRequest<ControlIOTDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<DeleteParentalControlRequest> deleteParentalControl(IOTRequest<DeleteParentalControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<DisableGuestWirelessResponse> disableGuestWireless(IOTRequest<DisableGuestWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<DisableWirelessResponse> disableWireless(IOTRequest<DisableWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<EnableGuestWirelessResponse> enableGuestWireless(IOTRequest<EnableGuestWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<EnableWirelessResponse> enableWireless(IOTRequest<EnableWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ExecuteIOTSceneResponse> executeIOTScene(IOTRequest<ExecuteIOTSceneRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ForceIOTDeviceResetResponse> forceIOTDeviceReset(IOTRequest<ForceIOTDeviceResetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetBlockedClientCountResponse> getBlockedClientCount(IOTRequest<GetBlockedClientCountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetClientsResponse> getClients(IOTRequest<GetClientsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetGuestWiFiCredentialsResponse> getGuestWiFiCredentials(IOTRequest<GetGuestWiFiCredentialsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetGuestWirelessResponse> getGuestWireless(IOTRequest<GetGuestWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetIOTDeviceInfoResponse> getIOTDeviceInfo(IOTRequest<GetIOTDeviceInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetIOTDeviceListResponse> getIOTDeviceList(IOTRequest<GetIOTDeviceListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetIOTDeviceRemoveStatusResponse> getIOTDeviceRemoveStatus(IOTRequest<GetIOTDeviceRemoveStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetInternetSpeedResponse> getInternetSpeed(IOTRequest<GetInternetSpeedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetParentalControlInfoResponse> getParentalControlInfo(IOTRequest<GetParentalControlInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetRegionResponse> getRegion(IOTRequest<GetRegionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetScreenAccessPinResponse> getScreenAccessPin(IOTRequest<GetScreenAccessPinRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetWANConfigResponse> getWANConfig(IOTRequest<GetWANConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetWANConnectivityResponse> getWANConnectivity(IOTRequest<GetWANConnectivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<GetWirelessConfigResponse> getWirelessConfig(IOTRequest<GetWirelessConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("Invalid request"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1999352025:
                if (method.equals(controlIOTDevice)) {
                    b11 = 0;
                }
                break;
            case -1991195569:
                if (method.equals(getScreenAccessPin)) {
                    b11 = 1;
                }
                break;
            case -1761762732:
                if (method.equals(setParentalControlInfo)) {
                    b11 = 2;
                }
                break;
            case -1740469574:
                if (method.equals(listBlockedClients)) {
                    b11 = 3;
                }
                break;
            case -1490151213:
                if (method.equals(enableGuestWireless)) {
                    b11 = 4;
                }
                break;
            case -1484602049:
                if (method.equals(updateParentalControl)) {
                    b11 = 5;
                }
                break;
            case -1430159904:
                if (method.equals(getGuestWireless)) {
                    b11 = 6;
                }
                break;
            case -1205600236:
                if (method.equals(stopForceIOTDeviceReset)) {
                    b11 = 7;
                }
                break;
            case -1097329270:
                if (method.equals("logout")) {
                    b11 = 8;
                }
                break;
            case -1018949522:
                if (method.equals(getBlockedClientCount)) {
                    b11 = 9;
                }
                break;
            case -1017955749:
                if (method.equals(setClientNickname)) {
                    b11 = 10;
                }
                break;
            case -933281561:
                if (method.equals(configureGuestWiFi)) {
                    b11 = 11;
                }
                break;
            case -720275460:
                if (method.equals(notifyScreenAccessPin)) {
                    b11 = 12;
                }
                break;
            case -691791747:
                if (method.equals(resumeClientInternetAccess)) {
                    b11 = 13;
                }
                break;
            case -656155071:
                if (method.equals(enableWireless)) {
                    b11 = 14;
                }
                break;
            case -570371486:
                if (method.equals(setWirelessAdvanced)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -554817668:
                if (method.equals(closeIOTNetworkEnrollment)) {
                    b11 = 16;
                }
                break;
            case -526821371:
                if (method.equals(getGuestWiFiCredentials)) {
                    b11 = 17;
                }
                break;
            case -499913584:
                if (method.equals(getWANConfig)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -495760299:
                if (method.equals("setLoginCredentials")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -129042856:
                if (method.equals(closeIOTNetwork)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 14140092:
                if (method.equals(setWirelessDual)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 70208365:
                if (method.equals(setIOTDeviceName)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 103149417:
                if (method.equals("login")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 145708936:
                if (method.equals(cloneWanMac)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 181757392:
                if (method.equals(getInternetSpeed)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 344396494:
                if (method.equals(openIOTNetworkEnrollment)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 350935894:
                if (method.equals(notifyOnboardingStatus)) {
                    b11 = 27;
                }
                break;
            case 419120824:
                if (method.equals(blockClient)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 546602486:
                if (method.equals("setRegion")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 555136966:
                if (method.equals(pauseClientInternetAccess)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 580888230:
                if (method.equals(disableWireless)) {
                    b11 = 31;
                }
                break;
            case 651285227:
                if (method.equals(setGuestWiFi)) {
                    b11 = 32;
                }
                break;
            case 705823667:
                if (method.equals(executeIOTScene)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 722149509:
                if (method.equals(getWANConnectivity)) {
                    b11 = 34;
                }
                break;
            case 734414576:
                if (method.equals(setGuestWirelessDual)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 761219562:
                if (method.equals(getRegion)) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 803784590:
                if (method.equals(disableGuestWireless)) {
                    b11 = 37;
                }
                break;
            case 835082208:
                if (method.equals(removeIOTDevice)) {
                    b11 = 38;
                }
                break;
            case 931431019:
                if (method.equals("changePassword")) {
                    b11 = 39;
                }
                break;
            case 989275680:
                if (method.equals(setWireless)) {
                    b11 = 40;
                }
                break;
            case 994288361:
                if (method.equals(setParentalContentRestrictions)) {
                    b11 = 41;
                }
                break;
            case 1033364564:
                if (method.equals(setGuestWireless)) {
                    b11 = 42;
                }
                break;
            case 1049079044:
                if (method.equals(setWANConfig)) {
                    b11 = 43;
                }
                break;
            case 1220076256:
                if (method.equals(getParentalControlInfo)) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 1276041831:
                if (method.equals(addParentalControl)) {
                    b11 = 45;
                }
                break;
            case 1419599364:
                if (method.equals(getIOTDeviceRemoveStatus)) {
                    b11 = 46;
                }
                break;
            case 1466930038:
                if (method.equals(forceIOTDeviceReset)) {
                    b11 = 47;
                }
                break;
            case 1517533942:
                if (method.equals(startInternetSpeedTest)) {
                    b11 = 48;
                }
                break;
            case 1560336413:
                if (method.equals(deleteParentalControl)) {
                    b11 = 49;
                }
                break;
            case 1610093942:
                if (method.equals(getWirelessConfig)) {
                    b11 = 50;
                }
                break;
            case 1764904575:
                if (method.equals(unblockClient)) {
                    b11 = 51;
                }
                break;
            case 1897447890:
                if (method.equals("getClients")) {
                    b11 = 52;
                }
                break;
            case 1901514524:
                if (method.equals(getIOTDeviceInfo)) {
                    b11 = 53;
                }
                break;
            case 1901599500:
                if (method.equals(getIOTDeviceList)) {
                    b11 = 54;
                }
                break;
            case 1984987727:
                if (method.equals(setTime)) {
                    b11 = 55;
                }
                break;
            case 1985075895:
                if (method.equals(setWiFi)) {
                    b11 = 56;
                }
                break;
        }
        switch (b11) {
            case 0:
                return controlIOTDevice(iOTRequest);
            case 1:
                return getScreenAccessPin(iOTRequest);
            case 2:
                return setParentalControlInfo(iOTRequest);
            case 3:
                return listBlockedClients(iOTRequest);
            case 4:
                return enableGuestWireless(iOTRequest);
            case 5:
                return updateParentalControl(iOTRequest);
            case 6:
                return getGuestWireless(iOTRequest);
            case 7:
                return stopForceIOTDeviceReset(iOTRequest);
            case 8:
                return logout(iOTRequest);
            case 9:
                return getBlockedClientCount(iOTRequest);
            case 10:
                return setClientNickname(iOTRequest);
            case 11:
                return configureGuestWiFi(iOTRequest);
            case 12:
                return notifyScreenAccessPin(iOTRequest);
            case 13:
                return resumeClientInternetAccess(iOTRequest);
            case 14:
                return enableWireless(iOTRequest);
            case 15:
                return setWirelessAdvanced(iOTRequest);
            case 16:
                return closeIOTNetworkEnrollment(iOTRequest);
            case 17:
                return getGuestWiFiCredentials(iOTRequest);
            case 18:
                return getWANConfig(iOTRequest);
            case 19:
                return setLoginCredentials(iOTRequest);
            case 20:
                return closeIOTNetwork(iOTRequest);
            case 21:
                return setWirelessDual(iOTRequest);
            case 22:
                return setIOTDeviceName(iOTRequest);
            case 23:
                return login(iOTRequest);
            case 24:
                return cloneWanMac(iOTRequest);
            case 25:
                return getInternetSpeed(iOTRequest);
            case 26:
                return openIOTNetworkEnrollment(iOTRequest);
            case 27:
                return notifyOnboardingStatus(iOTRequest);
            case 28:
                return blockClient(iOTRequest);
            case 29:
                return setRegion(iOTRequest);
            case 30:
                return pauseClientInternetAccess(iOTRequest);
            case 31:
                return disableWireless(iOTRequest);
            case 32:
                return setGuestWiFi(iOTRequest);
            case 33:
                return executeIOTScene(iOTRequest);
            case 34:
                return getWANConnectivity(iOTRequest);
            case 35:
                return setGuestWirelessDual(iOTRequest);
            case 36:
                return getRegion(iOTRequest);
            case 37:
                return disableGuestWireless(iOTRequest);
            case 38:
                return removeIOTDevice(iOTRequest);
            case 39:
                return changePassword(iOTRequest);
            case 40:
                return setWireless(iOTRequest);
            case 41:
                return setParentalContentRestrictions(iOTRequest);
            case 42:
                return setGuestWireless(iOTRequest);
            case 43:
                return setWANConfig(iOTRequest);
            case 44:
                return getParentalControlInfo(iOTRequest);
            case 45:
                return addParentalControl(iOTRequest);
            case 46:
                return getIOTDeviceRemoveStatus(iOTRequest);
            case 47:
                return forceIOTDeviceReset(iOTRequest);
            case 48:
                return startInternetSpeedTest(iOTRequest);
            case 49:
                return deleteParentalControl(iOTRequest);
            case 50:
                return getWirelessConfig(iOTRequest);
            case 51:
                return unblockClient(iOTRequest);
            case 52:
                return getClients(iOTRequest);
            case 53:
                return getIOTDeviceInfo(iOTRequest);
            case 54:
                return getIOTDeviceList(iOTRequest);
            case 55:
                return setTime(iOTRequest);
            case 56:
                return setWiFi(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ListBlockedClientsResponse> listBlockedClients(IOTRequest<ListBlockedClientsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<LogoutResponse> logout(IOTRequest<LogoutRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<NotifyOnboardingStatusResponse> notifyOnboardingStatus(IOTRequest<NotifyOnboardingStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<NotifyScreenAccessPinResponse> notifyScreenAccessPin(IOTRequest<NotifyScreenAccessPinRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<OpenIOTNetworkEnrollmentResponse> openIOTNetworkEnrollment(IOTRequest<OpenIOTNetworkEnrollmentRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<PauseClientInternetAccessResponse> pauseClientInternetAccess(IOTRequest<PauseClientInternetAccessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<RemoveIOTDeviceResponse> removeIOTDevice(IOTRequest<RemoveIOTDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<ResumeClientInternetAccessResponse> resumeClientInternetAccess(IOTRequest<ResumeClientInternetAccessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetClientNicknameResponse> setClientNickname(IOTRequest<SetClientNicknameRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetGuestWiFiResponse> setGuestWiFi(IOTRequest<SetGuestWiFiRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetGuestWirelessResponse> setGuestWireless(IOTRequest<SetGuestWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetGuestWirelessDualResponse> setGuestWirelessDual(IOTRequest<SetGuestWirelessDualRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetIOTDeviceNameResponse> setIOTDeviceName(IOTRequest<SetIOTDeviceNameRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetLoginCredentialsResponse> setLoginCredentials(IOTRequest<SetLoginCredentialsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetParentalContentRestrictionsResponse> setParentalContentRestrictions(IOTRequest<SetParentalContentRestrictionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetParentalControlInfoResponse> setParentalControlInfo(IOTRequest<SetParentalControlInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetRegionResponse> setRegion(IOTRequest<SetRegionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetTimeResponse> setTime(IOTRequest<SetTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetWANConfigResponse> setWANConfig(IOTRequest<SetWANConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetWiFiResponse> setWiFi(IOTRequest<SetWiFiRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetWirelessResponse> setWireless(IOTRequest<SetWirelessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetWirelessAdvancedResponse> setWirelessAdvanced(IOTRequest<SetWirelessAdvancedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<SetWirelessDualResponse> setWirelessDual(IOTRequest<SetWirelessDualRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<StartInternetSpeedTestResponse> startInternetSpeedTest(IOTRequest<StartInternetSpeedTestRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<StopForceIOTDeviceResetResponse> stopForceIOTDeviceReset(IOTRequest<StopForceIOTDeviceResetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<UnblockClientResponse> unblockClient(IOTRequest<UnblockClientRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.router.Router
    public IOTResponse<UpdateParentalControlResponse> updateParentalControl(IOTRequest<UpdateParentalControlRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
