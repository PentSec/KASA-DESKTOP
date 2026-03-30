package com.tplinkra.tpcommon.tpclient.klap;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Hex;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseHandler;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.AccountSyncRequest;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.network.transport.http.HttpResponseType;
import com.tplinkra.tpcommon.tpclient.klap.utils.ByteConvertUtils;
import com.tplinkra.tpcommon.tpclient.klap.utils.ByteUtils;
import com.tplinkra.tpcommon.tpclient.klap.utils.EncryptUtils;
import io.netty.handler.codec.http.HttpHeaders;
import java.lang.reflect.InvocationTargetException;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.lang3.c;

/* JADX INFO: loaded from: classes7.dex */
public class HandShakerClient {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static SDKLogger f73681k = SDKLogger.v(HandShakerClient.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f73682l = 10000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f73683m = 10000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f73684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f73685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTRequest f73687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f73689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f73690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f73691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f73692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f73693j;

    class a extends IOTResponseHandler {
        a() {
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onComplete(IOTResponse iOTResponse) {
            HandShakerClient.f73681k.x(HandShakerClient.this.f73686c, "sync account onComplete");
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onException(IOTResponse iOTResponse) {
            HandShakerClient.f73681k.x(HandShakerClient.this.f73686c, "sync account onFailed");
        }

        @Override // com.tplinkra.iot.IOTResponseHandler
        public void onFailed(IOTResponse iOTResponse) {
            HandShakerClient.f73681k.x(HandShakerClient.this.f73686c, "sync account onFailed");
        }
    }

    public HandShakerClient(IOTRequest iOTRequest, String str, Integer num, Boolean bool) {
        this.f73687d = iOTRequest;
        this.f73686c = str;
        if (Configuration.getConfig().getNetwork() != null && Configuration.getConfig().getNetwork().getHttpConfig() != null) {
            f73682l = Configuration.getConfig().getNetwork().getHttpConfig().getConnectionTimeout().intValue();
            f73683m = Configuration.getConfig().getNetwork().getHttpConfig().getReadTimeout().intValue();
        }
        this.f73688e = u10.a.j();
        this.f73684a = num;
        this.f73685b = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    private void c() {
        try {
            byte[] bArrD = ByteUtils.d(Hex.a(EncryptUtils.d(ByteUtils.c("lsk".getBytes(StandardCharsets.UTF_8), this.f73691h, this.f73692i, this.f73689f))), 0, 16);
            byte[] bArrD2 = ByteUtils.d(Hex.a(EncryptUtils.d(ByteUtils.c("ldk".getBytes(StandardCharsets.UTF_8), this.f73691h, this.f73692i, this.f73689f))), 0, 28);
            String strD = EncryptUtils.d(ByteUtils.c("iv".getBytes(StandardCharsets.UTF_8), this.f73691h, this.f73692i, this.f73689f));
            byte[] bArrD3 = ByteUtils.d(Hex.a(strD), 0, 16);
            byte[] bArrA = Hex.a(strD);
            KLAPSessionManager.INSTANCE.saveSessionInfo(this.f73686c, new SessionInfo(this.f73690g, Hex.f(bArrD), Hex.f(bArrD2), Hex.f(bArrD3), ByteConvertUtils.a(ByteUtils.d(bArrA, bArrA.length - 4, 4)) & Integer.MAX_VALUE));
        } catch (DecoderException e11) {
            e11.printStackTrace();
        }
    }

    private void d() {
        String email = this.f73687d.getIotContext().getUserContext().getEmail();
        String str = ("kasa@tp-link.net".equals(email) || this.f73685b.booleanValue()) ? "kasaSetup" : this.f73688e;
        try {
            if (h()) {
                this.f73689f = Hex.a(EncryptUtils.d(ByteUtils.a(Hex.a(ac0.a.i(email)), Hex.a(ac0.a.i(str)))));
            } else {
                this.f73689f = Hex.a(EncryptUtils.a(ByteUtils.a(Hex.a(EncryptUtils.b(email)), Hex.a(EncryptUtils.b(str)))));
            }
        } catch (DecoderException e11) {
            e11.printStackTrace();
        }
    }

    private URLConnectionProvider e() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        String httpUrlConnectionProvider = (Configuration.getConfig().getNetwork() == null || Configuration.getConfig().getNetwork().getHttpConfig() == null) ? null : Configuration.getConfig().getNetwork().getHttpConfig().getHttpUrlConnectionProvider();
        if (Utils.h0(httpUrlConnectionProvider)) {
            return null;
        }
        f73681k.a(this.f73687d.getRequestId(), "urlConnectionProviderPath: " + httpUrlConnectionProvider);
        return (URLConnectionProvider) Class.forName(httpUrlConnectionProvider).getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
    }

    private boolean f() {
        d();
        try {
            f73681k.e(this.f73686c, "handshake1 new KLAP transport = " + h());
            this.f73691h = c.a(16);
            HttpResponse httpResponseI = k(SSLClient.HTTP_PREFIX + this.f73687d.getIotContext().getDeviceContext().getIPAddress() + SSLClient.COLON + "80/app/handshake1", Hex.f(this.f73691h), null).i();
            int responseCode = httpResponseI.getResponseCode();
            f73681k.e(this.f73686c, "handshake1 responseCode = " + responseCode);
            if (responseCode != 200) {
                if (responseCode == 403) {
                    KLAPSessionManager.INSTANCE.removeSessionInfoByDeviceId(this.f73686c);
                    m();
                }
                return false;
            }
            if (httpResponseI.getHeaders() != null && !httpResponseI.getHeaders().get(HttpHeaders.Names.SET_COOKIE).isEmpty()) {
                String str = httpResponseI.getHeaders().get(HttpHeaders.Names.SET_COOKIE).get(0);
                if (str != null) {
                    String[] strArrSplit = str.split(";");
                    if (strArrSplit.length == 2) {
                        this.f73690g = strArrSplit[0];
                    } else {
                        f73681k.info("cookie format error");
                    }
                }
                byte[] bytes = httpResponseI.getBytes();
                if (bytes != null && bytes.length == 48) {
                    this.f73692i = ByteUtils.d(bytes, 0, 16);
                    if ((h() ? EncryptUtils.d(ByteUtils.b(this.f73691h, this.f73692i, this.f73689f)) : EncryptUtils.d(ByteUtils.a(this.f73691h, this.f73689f))).equals(Hex.f(ByteUtils.d(bytes, 16, bytes.length - 16)))) {
                        f73681k.e(this.f73686c, "handshake1 dev confirm check success");
                        this.f73693j = h() ? Hex.a(EncryptUtils.d(ByteUtils.b(this.f73692i, this.f73691h, this.f73689f))) : Hex.a(EncryptUtils.d(ByteUtils.a(this.f73692i, this.f73689f)));
                        return true;
                    }
                    f73681k.e(this.f73686c, "handshake1 dev confirm check failed");
                    m();
                    return false;
                }
            }
            return true;
        } catch (Exception e11) {
            f73681k.b(this.f73686c, e11.getMessage());
            return false;
        }
    }

    private boolean g() {
        try {
            int responseCode = k(SSLClient.HTTP_PREFIX + this.f73687d.getIotContext().getDeviceContext().getIPAddress() + SSLClient.COLON + "80/app/handshake2", Hex.f(this.f73693j), this.f73690g).i().getResponseCode();
            SDKLogger sDKLogger = f73681k;
            String str = this.f73686c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("handshake2 responseCode = ");
            sb2.append(responseCode);
            sDKLogger.e(str, sb2.toString());
            if (responseCode != 200) {
                return false;
            }
            f73681k.e(this.f73686c, "handshake2 confirm check success");
            c();
            return true;
        } catch (Exception e11) {
            f73681k.b(this.f73686c, e11.getMessage());
            return false;
        }
    }

    private boolean h() {
        Integer num = this.f73684a;
        return num != null && num.intValue() >= 1;
    }

    private boolean i(SessionInfo sessionInfo) {
        return (sessionInfo == null || sessionInfo.getCookie() == null || sessionInfo.getIvb() == null || sessionInfo.getLdk() == null || sessionInfo.getLsk() == null || sessionInfo.getSeq() == 0) ? false : true;
    }

    private boolean j() {
        String str = this.f73686c;
        if (str == null) {
            return false;
        }
        SessionInfo sessionInfoByDeviceIdMD5 = KLAPSessionManager.INSTANCE.getSessionInfoByDeviceIdMD5(str);
        return sessionInfoByDeviceIdMD5 == null || !i(sessionInfoByDeviceIdMD5);
    }

    private HttpClient k(String str, String str2, String str3) {
        HttpClient httpClient = new HttpClient(Utils.G(), str);
        httpClient.setResponseType(HttpResponseType.BYTES);
        httpClient.setRequestMethod(SSLClient.HTTP_POST);
        httpClient.b("User-Agent", "Mozilla/4.0");
        httpClient.b("Accept", "*/*");
        httpClient.b("Connection", "Keep-Alive");
        if (str3 != null) {
            httpClient.b("Cookie", str3);
        }
        httpClient.setConnectionTimeout(f73682l);
        httpClient.setReadTimeout(f73683m);
        httpClient.setTestContext(IOTUtils.F(this.f73687d));
        httpClient.setRequest(str2);
        httpClient.setIsTransferByHex(true);
        try {
            URLConnectionProvider<URLConnection> uRLConnectionProviderE = e();
            if (uRLConnectionProviderE != null) {
                httpClient.setUrlConnectionProvider(uRLConnectionProviderE);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return httpClient;
    }

    private void m() {
        try {
            AccountSyncRequest accountSyncRequest = new AccountSyncRequest();
            String strI = ac0.a.i(this.f73687d.getIotContext().getUserContext().getEmail());
            String strI2 = ac0.a.i(this.f73688e);
            String strF = Hex.f(Utils.Y(this.f73687d.getIotContext().getUserContext().getEmail()).toUpperCase().getBytes());
            String strF2 = Hex.f(Utils.Y(this.f73688e).toUpperCase().getBytes());
            qb0.a.f("SyncAccount", "sync account email = " + this.f73687d.getIotContext().getUserContext().getEmail() + "\nsha1Email = " + strI + "\nmd5Email = " + strF + "\npassword = " + this.f73688e + "\nsha1Psw = " + strI2 + "\nmd5Psw = " + strF2 + "\nisNewKlap = " + h());
            accountSyncRequest.setNewKlap(Boolean.valueOf(h()));
            if (h()) {
                accountSyncRequest.setUsernameSha1(strI);
            } else {
                accountSyncRequest.setUsernameMd5(strF);
            }
            if (TextUtils.a(this.f73688e)) {
                f73681k.x(this.f73686c, "sync account onFailed for password is null...");
                return;
            }
            if (h()) {
                accountSyncRequest.setPasswordSha1(strI2);
            } else {
                accountSyncRequest.setPasswordMd5(strF2);
            }
            DeviceContextImpl deviceContext = this.f73687d.getIotContext().getDeviceContext();
            deviceContext.setIsLocal(Boolean.FALSE);
            IOTRequest iOTRequestBuild = IOTRequest.builder().deviceContext(deviceContext).userContext(this.f73687d.getIotContext().getUserContext()).request(accountSyncRequest).build();
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild.getIotContext().getDeviceContext().getDeviceType(), iOTRequestBuild.getIotContext().getDeviceContext().getModel());
            if (smartDeviceResolve != null) {
                smartDeviceResolve.invoke(iOTRequestBuild, new a());
            }
        } catch (Exception e11) {
            f73681k.b(this.f73686c, e11.getMessage());
        }
    }

    public boolean l() {
        if (!j()) {
            f73681k.info("already has session info, no need handshake");
            return true;
        }
        if (f()) {
            return g();
        }
        return false;
    }
}
