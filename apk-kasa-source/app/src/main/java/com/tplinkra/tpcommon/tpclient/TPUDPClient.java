package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.SocketProvider;
import com.tplinkra.network.transport.tcp.TCPSocketProvider;
import com.tplinkra.network.transport.udp.UDPClient;
import com.tplinkra.network.transport.udp.UDPResponse;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public class TPUDPClient extends AbstractTPClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKLogger f73679a = SDKLogger.v(TPUDPClient.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f73680b = Configuration.getConfig().getNetwork().getUDPConfig().getTimeout().intValue();

    public TPUDPClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    private SocketProvider a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String uDPSocketProvider = Configuration.getConfig().getNetwork().getUDPConfig().getUDPSocketProvider();
        return !Utils.h0(uDPSocketProvider) ? (SocketProvider) Class.forName(uDPSocketProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]) : TCPSocketProvider.getInstance();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        try {
            String strA0 = Utils.A0(this.request);
            DeviceContext deviceContextA = IOTUtils.A(this.iotRequest);
            if (deviceContextA == null) {
                deviceContextA = IOTUtils.t(this.iotRequest);
            }
            f73679a.x("IP Address: %s, Request: %s", deviceContextA.getIPAddress(), strA0);
            UDPClient uDPClient = new UDPClient(deviceContextA.getIPAddress(), 9999, TPClientUtils.encode(strA0.getBytes()), a());
            uDPClient.setTimeout(f73680b);
            UDPResponse uDPResponseB = uDPClient.b();
            if (uDPResponseB.getException() != null) {
                return new TPDeviceResponse(null, uDPResponseB.getException(), null);
            }
            if (uDPResponseB.getData() == null) {
                return new TPDeviceResponse();
            }
            String str = new String(TPClientUtils.decode(uDPResponseB.getData()));
            f73679a.x("IP Address: %s, Response: %s", deviceContextA.getIPAddress(), str);
            return new TPDeviceResponse(null, null, str);
        } catch (Exception e11) {
            f73679a.n(e11.getMessage(), e11);
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
