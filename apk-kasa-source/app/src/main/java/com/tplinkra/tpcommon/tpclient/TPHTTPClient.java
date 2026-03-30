package com.tplinkra.tpcommon.tpclient;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.devices.common.DeviceCipher;
import com.tplinkra.iot.devices.common.DeviceCipherHelper;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.network.transport.http.HttpResponseType;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URLConnection;
import java.net.URLEncoder;
import yg0.a;

/* JADX INFO: loaded from: classes7.dex */
public class TPHTTPClient extends AbstractTPClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SDKLogger f73670c = SDKLogger.v(TPHTTPClient.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f73671d = 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f73672e = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f73674b;

    public TPHTTPClient(IOTRequest iOTRequest, Object obj) {
        this(iOTRequest, obj, false);
    }

    public static String a(byte[] bArr) {
        return new String(TPClientUtils.decode(a.n(bArr)));
    }

    public static String b(String str) {
        return "content=" + URLEncoder.encode(new String(a.o(TPClientUtils.encode(str.getBytes()))));
    }

    private URLConnectionProvider c() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String httpUrlConnectionProvider = (Configuration.getConfig().getNetwork() == null || Configuration.getConfig().getNetwork().getHttpConfig() == null) ? null : Configuration.getConfig().getNetwork().getHttpConfig().getHttpUrlConnectionProvider();
        if (Utils.h0(httpUrlConnectionProvider)) {
            return null;
        }
        f73670c.a(this.iotRequest.getRequestId(), "urlConnectionProviderPath: " + httpUrlConnectionProvider);
        return (URLConnectionProvider) Class.forName(httpUrlConnectionProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
    }

    public int getPort() {
        return this.f73674b;
    }

    public String getUrlPath() {
        return this.f73673a;
    }

    public void setPort(int i11) {
        this.f73674b = i11;
    }

    public void setUrlPath(String str) {
        this.f73673a = str;
    }

    public TPHTTPClient(IOTRequest iOTRequest, Object obj, boolean z11) {
        super(iOTRequest, obj);
        if (Configuration.getConfig().getNetwork() != null && Configuration.getConfig().getNetwork().getHttpConfig() != null) {
            f73671d = Configuration.getConfig().getNetwork().getHttpConfig().getConnectionTimeout().intValue();
            f73672e = Configuration.getConfig().getNetwork().getHttpConfig().getReadTimeout().intValue();
        }
        setUrlPath(z11 ? "/data/LINKIE2.json" : "/data/LINKIE.json");
        setPort(10443);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        String strA0 = Utils.A0(this.request);
        f73670c.e(this.iotRequest.getRequestId(), "IP Address: " + this.iotContext.getDeviceContext().getIPAddress() + " Request: " + strA0);
        try {
            HttpClient httpClient = new HttpClient(this.iotRequest.getRequestId(), SSLClient.HTTPS_PREFIX + this.iotContext.getDeviceContext().getIPAddress() + SSLClient.COLON + getPort() + getUrlPath());
            httpClient.setRequest(b(strA0));
            httpClient.setUnencryptedRequest(strA0);
            httpClient.setResponseType(HttpResponseType.BYTES);
            httpClient.setRequestMethod(SSLClient.HTTP_POST);
            DeviceCipherHelper deviceCipherHelper = new DeviceCipherHelper();
            DeviceCipher deviceCipher = this.iotContext.getDeviceContext().getDeviceCipher();
            qb0.a.b("DebugCamera: TPHTTPClient userName = " + this.iotContext.getDeviceContext().getUsername());
            qb0.a.b("DebugCamera: TPHTTPClient password = " + this.iotContext.getDeviceContext().getPassword());
            if (deviceCipherHelper.isDeviceCipherTypeDefined(deviceCipher)) {
                httpClient.b("Authorization", "Basic " + deviceCipherHelper.getBasicAuthorizationHeaderCredentials(this.iotContext.getDeviceContext().getUsername(), this.iotContext.getDeviceContext().getPassword(), deviceCipher));
            } else {
                httpClient.a(this.iotContext.getDeviceContext().getUsername(), this.iotContext.getDeviceContext().getPassword());
            }
            httpClient.setContentType(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
            httpClient.setConnectionTimeout(f73671d);
            httpClient.setReadTimeout(f73672e);
            httpClient.setTestContext(IOTUtils.F(this.iotRequest));
            URLConnectionProvider<URLConnection> uRLConnectionProviderC = c();
            if (uRLConnectionProviderC != null) {
                httpClient.setUrlConnectionProvider(uRLConnectionProviderC);
            }
            HttpResponse httpResponseI = httpClient.i();
            if (httpResponseI.getException() == null) {
                String strA = a(httpResponseI.getBytes());
                f73670c.e(this.iotRequest.getRequestId(), "Response: " + strA);
                return new TPDeviceResponse(null, null, strA);
            }
            Exception exception = httpResponseI.getException();
            if (!(exception instanceof SocketTimeoutException) && !(exception instanceof IOException) && !(exception instanceof ConnectException)) {
                return new TPDeviceResponse(null, httpResponseI.getException(), null);
            }
            if (!Utils.O(this.iotContext.getDeviceContext().isRemote(), false)) {
                return new TPDeviceResponse(null, httpResponseI.getException(), null);
            }
            f73670c.e(this.iotRequest.getRequestId(), "Local transport connection failed. Switching to cloud ... ");
            return new TPCloudClient(this.iotRequest, this.request).send();
        } catch (Exception e11) {
            f73670c.b(this.iotRequest.getRequestId(), e11.getMessage());
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
