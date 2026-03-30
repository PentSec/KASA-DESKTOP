package com.tplinkra.tplink.appserver.internal;

import com.google.gson.j;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.protocol.SDKTrustManager;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.tplink.appserver.TokenExpiryHandler;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClient;
import io.netty.handler.codec.http.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerHttpClientV2FA<REQ, RES> extends AppServerHttpClient<REQ, RES> {

    public static final class BuilderV2FA<REQ, RES> extends AppServerHttpClient.Builder<REQ, RES> {
        @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient.Builder
        public AppServerHttpClientV2FA build() {
            AppServerHttpClientV2FA appServerHttpClientV2FA = new AppServerHttpClientV2FA();
            appServerHttpClientV2FA.setRequestId(this.requestId);
            appServerHttpClientV2FA.setAppServerUrl(this.appServerUrl);
            appServerHttpClientV2FA.setAppServerUrlPath(this.appServerUrlPath);
            appServerHttpClientV2FA.setMethod(this.method);
            appServerHttpClientV2FA.setRequest(this.request);
            appServerHttpClientV2FA.setResponseClz(this.responseClz);
            appServerHttpClientV2FA.setToken(this.token);
            appServerHttpClientV2FA.setAppServerConfig(this.appServerConfig);
            appServerHttpClientV2FA.setAppServerParams(this.appServerParams);
            appServerHttpClientV2FA.setTokenExpiryHandler(this.tokenExpiryHandler);
            appServerHttpClientV2FA.setContext(this.context);
            appServerHttpClientV2FA.setTimeout(this.timeout);
            return appServerHttpClientV2FA;
        }
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ TPLINKAppServer getAppServerConfig() {
        return super.getAppServerConfig();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ AppServerParams getAppServerParams() {
        return super.getAppServerParams();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getAppServerUrl() {
        return super.getAppServerUrl();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getAppServerUrlPath() {
        return super.getAppServerUrlPath();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ IOTRequest getContext() {
        return super.getContext();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getMethod() {
        return super.getMethod();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ Object getRequest() {
        return super.getRequest();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getRequestId() {
        return super.getRequestId();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ Class getResponseClz() {
        return super.getResponseClz();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ Integer getTimeout() {
        return super.getTimeout();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getToken() {
        return super.getToken();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ TokenExpiryHandler getTokenExpiryHandler() {
        return super.getTokenExpiryHandler();
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ String getUrl(String str, String str2, String str3) {
        return super.getUrl(str, str2, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public <REQ, RES> AppServerRes<RES> post() throws Exception {
        HttpClient httpClient = new HttpClient(getRequestId(), getUrl(getAppServerUrl(), getToken(), getAppServerUrlPath()));
        httpClient.setRequest(Utils.A0(getRequest()));
        httpClient.setReadTimeout(this.appServerConfig.getTimeout().intValue());
        httpClient.setContentType(HttpHeaders.Values.APPLICATION_JSON);
        httpClient.setTestContext(IOTUtils.F(this.context));
        String contentMD5 = AppServerHttpClientHelper.getContentMD5(Utils.A0(getRequest()));
        httpClient.b("Content-MD5", contentMD5);
        String nonce = AppServerHttpClientHelper.getNonce();
        String signature = AppServerHttpClientHelper.getSignature(contentMD5, "9999999999", nonce, this.appServerUrlPath, this.appServerConfig.getSecretKey());
        if (signature != null) {
            httpClient.b(SSLClient.X_AUTHORIZATION, AppServerHttpClientHelper.getAuthorization("9999999999", nonce, this.appServerConfig.getAccessKey(), signature));
        }
        Integer num = this.timeout;
        if (num != null) {
            httpClient.setConnectionTimeout(num.intValue());
            httpClient.setReadTimeout(this.timeout.intValue());
        }
        if (AppServerHttpClient.verifyCertificate()) {
            httpClient.setSslContext(new SDKTrustManager(false).getSSLContext());
        }
        HttpResponse httpResponseI = httpClient.i();
        if (httpResponseI.getException() != null) {
            throw httpResponseI.getException();
        }
        if (httpResponseI.getResponseCode() != 200) {
            throw new IOTRuntimeException(Integer.valueOf(httpResponseI.getResponseCode()), httpResponseI.getResponseMessage());
        }
        String data = httpResponseI.getData();
        if (Utils.h0(data)) {
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_IO_EXCEPTION), "No response");
        }
        j jVarS0 = Utils.s0(data);
        if (jVarS0 == null) {
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_IO_EXCEPTION), "No response");
        }
        AppServerRes<RES> appServerResAnalysisResponse = analysisResponse(jVarS0);
        if (jVarS0.v("result")) {
            appServerResAnalysisResponse.setResult(Utils.B(jVarS0.u("result"), getResponseClz()));
        }
        if (appServerResAnalysisResponse.getErrorCode().intValue() != 0) {
            if (this.tokenExpiryHandler == null || !needToRefreshToken(Integer.valueOf(Utils.J(appServerResAnalysisResponse.getErrorCode(), 0))) || this.tokenExpired) {
                handleOtherError(appServerResAnalysisResponse);
            } else {
                handleTokenError(appServerResAnalysisResponse);
            }
        }
        return appServerResAnalysisResponse;
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    public /* bridge */ /* synthetic */ void setTimeout(Integer num) {
        super.setTimeout(num);
    }
}
