package com.tplinkra.tpcommon.tpclient.klap;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Hex;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.network.transport.http.HttpResponseType;
import com.tplinkra.tpcommon.tpclient.AbstractTPClient;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import com.tplinkra.tpcommon.tpclient.klap.utils.AESUtil;
import com.tplinkra.tpcommon.tpclient.klap.utils.ByteConvertUtils;
import com.tplinkra.tpcommon.tpclient.klap.utils.ByteUtils;
import com.tplinkra.tpcommon.tpclient.klap.utils.EncryptUtils;
import java.lang.reflect.InvocationTargetException;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.DecoderException;

/* JADX INFO: loaded from: classes7.dex */
public class TPKLAPClient extends AbstractTPClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SDKLogger f73700c = SDKLogger.v(TPKLAPClient.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f73701d = 10000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f73702e = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f73703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f73704b;

    public TPKLAPClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
        if (Configuration.getConfig().getNetwork() == null || Configuration.getConfig().getNetwork().getHttpConfig() == null) {
            return;
        }
        f73701d = Configuration.getConfig().getNetwork().getHttpConfig().getConnectionTimeout().intValue();
        f73702e = Configuration.getConfig().getNetwork().getHttpConfig().getReadTimeout().intValue();
    }

    private String a(byte[] bArr, SessionInfo sessionInfo) {
        if (sessionInfo != null && bArr != null) {
            try {
                ByteUtils.d(bArr, 0, 32);
                return Hex.f(AESUtil.a(ByteUtils.d(bArr, 32, bArr.length - 32), Hex.a(sessionInfo.getLsk()), this.f73704b));
            } catch (DecoderException e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    private String b(String str, SessionInfo sessionInfo) {
        if (sessionInfo == null) {
            return null;
        }
        try {
            byte[] bArrB = ByteConvertUtils.b(sessionInfo.getSeq());
            this.f73704b = ByteUtils.a(ByteUtils.d(Hex.a(sessionInfo.getIvb()), 0, r1.length - 4), bArrB);
            byte[] bArrB2 = AESUtil.b(str.getBytes(StandardCharsets.UTF_8), Hex.a(sessionInfo.getLsk()), this.f73704b);
            byte[] bArrC = EncryptUtils.c(ByteUtils.b(Hex.a(sessionInfo.getLdk()), bArrB, bArrB2));
            this.f73703a = bArrC;
            return Hex.f(ByteUtils.a(bArrC, bArrB2));
        } catch (DecoderException e11) {
            e11.printStackTrace();
            return str;
        }
    }

    private URLConnectionProvider c() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String httpUrlConnectionProvider = (Configuration.getConfig().getNetwork() == null || Configuration.getConfig().getNetwork().getHttpConfig() == null) ? null : Configuration.getConfig().getNetwork().getHttpConfig().getHttpUrlConnectionProvider();
        if (Utils.h0(httpUrlConnectionProvider)) {
            return null;
        }
        f73700c.a(this.iotRequest.getRequestId(), "urlConnectionProviderPath: " + httpUrlConnectionProvider);
        return (URLConnectionProvider) Class.forName(httpUrlConnectionProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        String strA0 = Utils.A0(this.request);
        f73700c.e(this.iotRequest.getRequestId(), "IP Address: " + this.iotContext.getDeviceContext().getIPAddress() + " Request: " + strA0);
        String upperCase = Utils.Y(this.iotContext.getDeviceContext().getDeviceId()).toUpperCase();
        KLAPSessionManager kLAPSessionManager = KLAPSessionManager.INSTANCE;
        SessionInfo sessionInfoByDeviceIdMD5 = kLAPSessionManager.getSessionInfoByDeviceIdMD5(upperCase);
        if (sessionInfoByDeviceIdMD5 != null) {
            sessionInfoByDeviceIdMD5.setSeq(sessionInfoByDeviceIdMD5.getSeq() + 1);
        } else {
            if (!new HandShakerClient(this.iotRequest, upperCase, this.iotContext.getDeviceContext().getKlapVer(), this.iotContext.getDeviceContext().getANS()).l()) {
                return new TPDeviceResponse(null, null, null);
            }
            sessionInfoByDeviceIdMD5 = kLAPSessionManager.getSessionInfoByDeviceIdMD5(upperCase);
            sessionInfoByDeviceIdMD5.setSeq(sessionInfoByDeviceIdMD5.getSeq() + 1);
        }
        try {
            HttpClient httpClient = new HttpClient(this.iotRequest.getRequestId(), SSLClient.HTTP_PREFIX + this.iotContext.getDeviceContext().getIPAddress() + SSLClient.COLON + "80/app/request?seq=" + sessionInfoByDeviceIdMD5.getSeq());
            httpClient.setResponseType(HttpResponseType.BYTES);
            httpClient.setRequestMethod(SSLClient.HTTP_POST);
            httpClient.b("User-Agent", "Mozilla/4.0");
            httpClient.b("Accept", "*/*");
            httpClient.b("Connection", "Keep-Alive");
            httpClient.b("Cookie", sessionInfoByDeviceIdMD5.getCookie());
            httpClient.setConnectionTimeout(f73701d);
            httpClient.setReadTimeout(f73702e);
            httpClient.setTestContext(IOTUtils.F(this.iotRequest));
            httpClient.setRequest(b(strA0, sessionInfoByDeviceIdMD5));
            httpClient.setIsTransferByHex(true);
            URLConnectionProvider<URLConnection> uRLConnectionProviderC = c();
            if (uRLConnectionProviderC != null) {
                httpClient.setUrlConnectionProvider(uRLConnectionProviderC);
            }
            HttpResponse httpResponseI = httpClient.i();
            int responseCode = httpResponseI.getResponseCode();
            f73700c.e("klap request", "request responseCode = " + responseCode);
            if (responseCode != 200) {
                if (responseCode != 403) {
                    return null;
                }
                kLAPSessionManager.removeSessionInfoByDeviceId(upperCase);
                return new TPDeviceResponse(null, httpResponseI.getException(), null);
            }
            String str = new String(Hex.a(a(httpResponseI.getBytes(), sessionInfoByDeviceIdMD5)));
            f73700c.e(this.iotRequest.getRequestId(), "Response: " + str);
            return new TPDeviceResponse(null, null, str);
        } catch (Exception e11) {
            f73700c.b(this.iotRequest.getRequestId(), e11.getMessage());
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
