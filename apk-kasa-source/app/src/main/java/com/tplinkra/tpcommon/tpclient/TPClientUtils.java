package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.App;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.TPDeviceCommand;
import com.tplinkra.tpcommon.tpclient.klap.TPKLAPClient;

/* JADX INFO: loaded from: classes7.dex */
public class TPClientUtils {
    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse) {
        IOTResponse cloudResponse = tPDeviceResponse.getCloudResponse();
        if (tPDeviceResponse.getException() != null) {
            return iOTRequest.clone(tPDeviceResponse.getException());
        }
        if (cloudResponse != null && cloudResponse.getException() != null) {
            return iOTRequest.clone(cloudResponse.getException());
        }
        if (cloudResponse == null || cloudResponse.getStatus() == IOTResponseStatus.SUCCESS) {
            return null;
        }
        return iOTRequest.clone(cloudResponse.getErrorCode().intValue(), cloudResponse.getMsg());
    }

    public static byte[] decode(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            byte b11 = -85;
            int i11 = 0;
            while (i11 < bArr.length) {
                byte b12 = bArr[i11];
                bArr[i11] = (byte) (b11 ^ b12);
                i11++;
                b11 = b12;
            }
        }
        return bArr;
    }

    public static byte[] encode(byte[] bArr) {
        byte b11 = -85;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            b11 = (byte) (b11 ^ bArr[i11]);
            bArr[i11] = b11;
        }
        return bArr;
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPDeviceCommand tPDeviceCommand, boolean z11) {
        setContext(iOTRequest, tPDeviceCommand, z11);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return Utils.O(iotContext.getDeviceContext().isLocal(), false) ? Utils.O(iotContext.getDeviceContext().getKlap(), false) ? new TPKLAPClient(iOTRequest, tPDeviceCommand) : (iotContext.getDeviceContext().getProtocol() == null || iotContext.getDeviceContext().getProtocol() == Protocol.TCP) ? new TPTCPClient(iOTRequest, tPDeviceCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.TCP_UDP_HYBRID ? new TPHybridClient(iOTRequest, tPDeviceCommand) : new TPUDPClient(iOTRequest, tPDeviceCommand) : new TPCloudClient(iOTRequest, tPDeviceCommand);
    }

    @Nullable
    protected static String getContextSource(IOTRequest iOTRequest) {
        App app;
        UserContext userContextH = IOTUtils.H(iOTRequest);
        String appClientId = (userContextH == null || (app = userContextH.getApp()) == null) ? null : app.getAppClientId();
        if (!TextUtils.a(appClientId)) {
            return appClientId;
        }
        if (iOTRequest == null || TextUtils.a(iOTRequest.getSource())) {
            return null;
        }
        return iOTRequest.getSource();
    }

    @Nullable
    protected static String getContextTerminalId(IOTRequest iOTRequest) {
        UserContext userContextH = IOTUtils.H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getTerminalId();
    }

    public static void setContext(IOTRequest iOTRequest, TPDeviceCommand tPDeviceCommand, boolean z11) {
        DeviceContext deviceContextT = IOTUtils.t(iOTRequest);
        boolean z12 = z11 && DeviceFactory.deviceUsesTerminalID(deviceContextT.getDeviceType(), deviceContextT.getDeviceModel());
        String contextSource = getContextSource(iOTRequest);
        String contextTerminalId = getContextTerminalId(iOTRequest);
        if (z12 && !TextUtils.a(contextSource) && !TextUtils.a(contextTerminalId)) {
            tPDeviceCommand.setContext(contextSource, contextTerminalId);
        } else {
            if (TextUtils.a(contextSource)) {
                return;
            }
            tPDeviceCommand.setContext(contextSource);
        }
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, Method method) {
        if (method == null) {
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null);
            iOTResponseClone.setMsg("failed to resolve command");
            return iOTResponseClone;
        }
        if (method.err_code.intValue() != 0) {
            return iOTRequest.clone(method.err_code.intValue(), method.err_msg);
        }
        return null;
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, Method method) {
        IOTResponse iOTResponseCheckError = checkError(iOTRequest, tPDeviceResponse);
        return iOTResponseCheckError == null ? checkError(iOTRequest, method) : iOTResponseCheckError;
    }
}
