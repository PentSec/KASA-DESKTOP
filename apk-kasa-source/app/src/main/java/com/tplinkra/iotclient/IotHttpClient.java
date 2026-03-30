package com.tplinkra.iotclient;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.IOT;
import com.tplinkra.iot.config.IOTCloud;
import com.tplinkra.iot.factory.JsonIotResponseBuilder;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.protocol.SDKTrustManager;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.qa.TestContext;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes7.dex */
public class IotHttpClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractIOTCloudClient f73026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HttpClient f73027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTRequest f73028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Class<? extends Response> f73029d;

    private HttpClient c() {
        if (this.f73027b == null) {
            this.f73027b = new HttpClient();
        }
        return this.f73027b;
    }

    private IOTResponse d() {
        if (q()) {
            this.f73027b.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        return j(this.f73027b.get());
    }

    private IOTResponse e() {
        if (this.f73026a.getCircuitBreaker() == null) {
            return d();
        }
        if (!this.f73026a.getCircuitBreaker().d()) {
            return this.f73028c.clone(ErrorConstants.IOT_CIRCUIT_BREAKER_OPEN, "Service Unavailable: CircuitBreaker Open");
        }
        if (q()) {
            this.f73027b.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        HttpResponse httpResponse = this.f73027b.get();
        IOTResponse iOTResponseJ = j(httpResponse);
        i(httpResponse, iOTResponseJ);
        return iOTResponseJ;
    }

    private IOTResponse g() {
        if (q()) {
            this.f73027b.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        if (this.f73028c.getTimeout() != null) {
            this.f73027b.setReadTimeout(this.f73028c.getTimeout().intValue());
        }
        this.f73027b.b("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        return j(this.f73027b.i());
    }

    private IOTResponse h() {
        if (this.f73026a.getCircuitBreaker() == null) {
            return g();
        }
        if (!this.f73026a.getCircuitBreaker().d()) {
            return this.f73028c.clone(ErrorConstants.IOT_CIRCUIT_BREAKER_OPEN, "Service Unavailable: CircuitBreaker Open");
        }
        if (q()) {
            this.f73027b.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        if (this.f73028c.getTimeout() != null) {
            this.f73027b.setReadTimeout(this.f73028c.getTimeout().intValue());
        }
        this.f73027b.b("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        HttpResponse httpResponse = this.f73027b.get();
        IOTResponse iOTResponseJ = j(httpResponse);
        i(httpResponse, iOTResponseJ);
        return iOTResponseJ;
    }

    private void i(HttpResponse httpResponse, IOTResponse iOTResponse) {
        boolean z11 = true;
        if ((httpResponse.getException() == null || !(httpResponse.getException() instanceof SocketTimeoutException)) && !this.f73026a.getEndpoint().a(Integer.valueOf(httpResponse.getResponseCode())) && (iOTResponse.getErrorCode() == null || !this.f73026a.getEndpoint().c(iOTResponse.getErrorCode()))) {
            z11 = false;
        }
        if (z11) {
            this.f73026a.getCircuitBreaker().j();
        }
    }

    private IOTResponse j(HttpResponse httpResponse) {
        if (httpResponse.getException() != null) {
            return this.f73028c.clone(httpResponse.getException());
        }
        try {
            return JsonIotResponseBuilder.builder().f(Utils.s0(httpResponse.getData())).g(this.f73029d).e(this.f73028c).d().build();
        } catch (Exception e11) {
            return this.f73028c.clone(e11);
        }
    }

    private boolean q() {
        IOTCloud iotCloud;
        IOT iot = Configuration.getConfig().getIot();
        if (iot == null || (iotCloud = iot.getIotCloud()) == null) {
            return false;
        }
        return Utils.O(iotCloud.getVerifyCertificate(), false);
    }

    public IotHttpClient a(String str, String str2) {
        c().a(str, str2);
        return this;
    }

    public IotHttpClient b(AbstractIOTCloudClient abstractIOTCloudClient) {
        this.f73026a = abstractIOTCloudClient;
        return this;
    }

    public IOTResponse f() {
        return this.f73026a.getCircuitBreaker() != null ? h() : g();
    }

    public IOTResponse get() {
        return this.f73026a.getCircuitBreaker() != null ? e() : d();
    }

    public IotHttpClient k(int i11) {
        c().setReadTimeout(i11);
        return this;
    }

    public IotHttpClient l(IOTRequest iOTRequest) {
        this.f73028c = iOTRequest;
        c().setRequest(Utils.A0(iOTRequest));
        m(iOTRequest.getRequestId());
        o(IOTUtils.F(iOTRequest));
        return this;
    }

    public IotHttpClient m(String str) {
        if (Utils.h0(str)) {
            return this;
        }
        c().setRequestId(str);
        return this;
    }

    public IotHttpClient n(Class<? extends Response> cls) {
        this.f73029d = cls;
        return this;
    }

    public IotHttpClient o(TestContext testContext) {
        if (testContext == null) {
            return null;
        }
        c().setTestContext(testContext);
        return this;
    }

    public IotHttpClient p(String str) {
        c().setUrl(str);
        return this;
    }
}
