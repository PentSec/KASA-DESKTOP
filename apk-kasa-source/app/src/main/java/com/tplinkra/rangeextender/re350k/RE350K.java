package com.tplinkra.rangeextender.re350k;

import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.GetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender;
import com.tplinkra.iot.devices.rangeextender.impl.LoginRequest;
import com.tplinkra.iot.devices.rangeextender.impl.LoginResponse;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.rangeextender.re350k.xml.GetDeviceInfo;
import com.tplinkra.rangeextender.re350k.xml.GetDeviceInfoResponse;
import com.tplinkra.rangeextender.re350k.xml.GetDeviceName;
import com.tplinkra.rangeextender.re350k.xml.GetDeviceNameResponse;
import com.tplinkra.rangeextender.re350k.xml.Login;
import com.tplinkra.rangeextender.re350k.xml.RouterDeviceInfo;
import com.tplinkra.rangeextender.re350k.xml.SetTimezone;
import com.tplinkra.rangeextender.re350k.xml.SetTimezoneResponse;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;

/* JADX INFO: loaded from: classes7.dex */
public class RE350K extends AbstractRangeExtender {
    private static final String RESULT_OK = "OK";
    private static final SDKLogger logger = SDKLogger.v(RE350K.class);

    public RE350K(MessageBroker messageBroker) {
        super(messageBroker);
    }

    private DeviceState getDeviceState(j jVar) {
        if (jVar == null) {
            return null;
        }
        RangeExtenderDeviceState rangeExtenderDeviceState = new RangeExtenderDeviceState();
        rangeExtenderDeviceState.setEthernetMac(Utils.W(jVar, "Ethernet Mac"));
        rangeExtenderDeviceState.setMac2g(Utils.W(jVar, "W2.4G Mac"));
        rangeExtenderDeviceState.setMac5g(Utils.W(jVar, "W5G Mac"));
        rangeExtenderDeviceState.setEnabledUplink2G(Boolean.valueOf(Utils.U(jVar, "W2g_uplink_enabled").intValue() == 1));
        rangeExtenderDeviceState.setEnabledUplink5G(Boolean.valueOf(Utils.U(jVar, "W5g_uplink_enabled").intValue() == 1));
        rangeExtenderDeviceState.setEnabledDownlink2G(Boolean.valueOf(Utils.U(jVar, "W2g_downlink_enabled").intValue() == 1));
        rangeExtenderDeviceState.setEnabledDownlink5G(Boolean.valueOf(Utils.U(jVar, "W5g_downlink_enabled").intValue() == 1));
        rangeExtenderDeviceState.setConnectedUplink2G(Boolean.valueOf(Utils.R(jVar, "W2g_uplink_connected").booleanValue()));
        rangeExtenderDeviceState.setConnectedUplink5G(Boolean.valueOf(Utils.R(jVar, "W5g_uplink_connected").booleanValue()));
        rangeExtenderDeviceState.setClientNum2G(Utils.U(jVar, "W2g_client_count"));
        rangeExtenderDeviceState.setClientNum5G(Utils.U(jVar, "W5g_client_count"));
        rangeExtenderDeviceState.setUplinkTime2G(Utils.U(jVar, "W2g_uplink_time"));
        rangeExtenderDeviceState.setUplinkTime5G(Utils.U(jVar, "W5g_uplink_time"));
        return rangeExtenderDeviceState;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_RANGE_EXTENDER;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl rEDeviceContext = TPDiscoveryUtils.toREDeviceContext(jVarS0);
        rEDeviceContext.setDeviceState(getDeviceState(jVarS0));
        if (rEDeviceContext.getDeviceState() != null) {
            RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) rEDeviceContext.getDeviceState();
            rEDeviceContext.setDeviceId(rangeExtenderDeviceState.getMac2g());
            rEDeviceContext.setDeviceAddress(rangeExtenderDeviceState.getMac2g());
        }
        return rEDeviceContext;
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<GetDeviceAliasResponse> getDeviceName(IOTRequest<GetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            GetDeviceNameResponse getDeviceNameResponse = (GetDeviceNameResponse) RE350KUtils.getClient(iOTRequest, "http://iot.tpri.tp-link.com/get_device_name", new GetDeviceName(), GetDeviceNameResponse.class).send().getResponse();
            GetDeviceAliasResponse getDeviceAliasResponse = new GetDeviceAliasResponse();
            if (getDeviceNameResponse == null || !RESULT_OK.equals(getDeviceNameResponse.getGetDeviceNameResult())) {
                return iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null);
            }
            getDeviceAliasResponse.setDeviceAlias(getDeviceNameResponse.getDeviceName());
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceAliasResponse);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.RANGEEXTENDER";
    }

    @Override // com.tplinkra.iot.devices.rangeextender.AbstractRangeExtender, com.tplinkra.iot.devices.rangeextender.RangeExtender
    public IOTResponse<LoginResponse> login(IOTRequest<LoginRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            com.tplinkra.rangeextender.re350k.xml.LoginResponse loginResponse = (com.tplinkra.rangeextender.re350k.xml.LoginResponse) RE350KUtils.getClient(iOTRequest, "http://iot.tpri.tp-link.com/login", new Login(), com.tplinkra.rangeextender.re350k.xml.LoginResponse.class).send().getResponse();
            return (loginResponse == null || !RESULT_OK.equals(loginResponse.getLoginResult())) ? iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null) : iOTRequest.clone(IOTResponseStatus.SUCCESS, new LoginResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            SetTimeZoneRequest setTimeZoneRequest = (SetTimeZoneRequest) iOTRequest.getData();
            IOTUtils.b(setTimeZoneRequest.getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            SetTimezone setTimezone = new SetTimezone();
            TimeZone timeZoneResolveFromStandardId = TimeZone.resolveFromStandardId(setTimeZoneRequest.getTimezoneId());
            if (timeZoneResolveFromStandardId != null) {
                setTimezone.setTimezone(timeZoneResolveFromStandardId.getValue());
            }
            SetTimezoneResponse setTimezoneResponse = (SetTimezoneResponse) RE350KUtils.getClient(iOTRequest, "http://iot.tpri.tp-link.com/set_timezone", setTimezone, SetTimezoneResponse.class).send().getResponse();
            if (setTimezoneResponse == null || !RESULT_OK.equals(setTimezoneResponse.getSetTimezoneResult())) {
                return iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            GetDeviceInfoResponse getDeviceInfoResponse = (GetDeviceInfoResponse) RE350KUtils.getClient(iOTRequest, "http://iot.tpri.tp-link.com/get_device_info", new GetDeviceInfo(), GetDeviceInfoResponse.class).send().getResponse();
            if (RESULT_OK.equals(getDeviceInfoResponse.getGetDeviceInfoResult())) {
                RouterDeviceInfo routerDeviceInfo = getDeviceInfoResponse.getRouterDeviceInfo();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
                getDeviceContextResponse.setDeviceContext(deviceContextImpl);
                deviceContextImpl.setModel(routerDeviceInfo.getModel());
                deviceContextImpl.setFirmwareId(routerDeviceInfo.getFirmwareVer());
                deviceContextImpl.setHardwareVersion(routerDeviceInfo.getHardwareVer());
                deviceContextImpl.setRegion(routerDeviceInfo.getRegion());
                deviceContextImpl.setDeviceType(routerDeviceInfo.getDeviceType());
                RangeExtenderDeviceState rangeExtenderDeviceState = new RangeExtenderDeviceState();
                rangeExtenderDeviceState.setEthernetMac(routerDeviceInfo.getEthMacaddr());
                rangeExtenderDeviceState.setMac2g(routerDeviceInfo.getW2GMacaddr());
                rangeExtenderDeviceState.setMac5g(routerDeviceInfo.getW5GMacaddr());
                rangeExtenderDeviceState.setConnectedUplink2G(routerDeviceInfo.getW2GUplinkConnected());
                rangeExtenderDeviceState.setConnectedUplink5G(routerDeviceInfo.getW5GUplinkConnected());
                deviceContextImpl.setDeviceState(rangeExtenderDeviceState);
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceContextResponse);
            }
            return iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }
}
