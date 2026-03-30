package com.tplinkra.tpcommon.tpclient;

import com.google.gson.h;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.SocketProvider;
import com.tplinkra.network.transport.tcp.TCPClient;
import com.tplinkra.network.transport.tcp.TCPResponse;
import com.tplinkra.network.transport.tcp.TCPSocketProvider;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public class TPTCPClient extends AbstractTPClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKLogger f73676a = SDKLogger.v(TPTCPClient.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f73677b = Configuration.getConfig().getNetwork().getTCPConfig().getConnectionTimeout().intValue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f73678c = Configuration.getConfig().getNetwork().getTCPConfig().getReadTimeout().intValue();

    public TPTCPClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    private SocketProvider a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String tCPSocketProvider = Configuration.getConfig().getNetwork().getTCPConfig().getTCPSocketProvider();
        return !Utils.h0(tCPSocketProvider) ? (SocketProvider) Class.forName(tCPSocketProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]) : TCPSocketProvider.getInstance();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() throws Throwable {
        try {
            String strA0 = Utils.A0(this.request);
            String strB0 = Utils.B0(this.request);
            f73676a.e(this.iotRequest.getRequestId(), "\nIP Address: " + this.iotContext.getDeviceContext().getIPAddress() + ", \nRequest: " + strB0);
            SocketProvider socketProviderA = a();
            DeviceContext deviceContextA = IOTUtils.A(this.iotRequest);
            if (deviceContextA == null) {
                deviceContextA = IOTUtils.t(this.iotRequest);
            }
            TCPClient tCPClient = new TCPClient(this.iotRequest.getRequestId(), deviceContextA.getIPAddress(), 9999, TPClientUtils.encode(strA0.getBytes()), socketProviderA);
            tCPClient.setReadTimeout(f73678c);
            tCPClient.setConnectionTimeout(f73677b);
            TCPResponse tCPResponseB = tCPClient.b();
            if (tCPResponseB.getData() != null) {
                String str = new String(TPClientUtils.decode(tCPResponseB.getData()));
                String strB02 = Utils.B0(Utils.C(str, h.class));
                f73676a.e(this.iotRequest.getRequestId(), "\nIP Address: " + deviceContextA.getIPAddress() + ", \nResponse: " + strB02);
                return new TPDeviceResponse(null, null, str);
            }
            if (tCPResponseB.getException() == null) {
                return new TPDeviceResponse();
            }
            Exception exception = tCPResponseB.getException();
            if (!(exception instanceof SocketTimeoutException) && !(exception instanceof IOException) && !(exception instanceof ConnectException)) {
                return new TPDeviceResponse(null, tCPResponseB.getException(), null);
            }
            if (!Utils.O(deviceContextA.isRemote(), false)) {
                return new TPDeviceResponse(null, tCPResponseB.getException(), null);
            }
            f73676a.e(this.iotRequest.getRequestId(), "Local transport connection failed. Switching to cloud ... ");
            return new TPCloudClient(this.iotRequest, this.request).send();
        } catch (Exception e11) {
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
