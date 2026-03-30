package com.tplinkra.tplink.appserver.internal;

import androidx.core.app.NotificationCompat;
import androidx.work.WorkRequest;
import com.google.gson.j;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.config.AppServerParams;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.TPLINKAppServer;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.common.URLBuilder;
import com.tplinkra.network.protocol.SDKTrustManager;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponse;
import com.tplinkra.tplink.appserver.TokenExpiryHandler;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes7.dex */
class AppServerHttpClient<REQ, RES> {
    private static final TokenExpirationLock EXPIRATION_HANDLER_LOCK = new TokenExpirationLock();
    protected TPLINKAppServer appServerConfig;
    private AppServerParams appServerParams;
    private String appServerUrl;
    protected String appServerUrlPath;
    protected IOTRequest context;
    private String method;
    private REQ request;
    private String requestId;
    private Class<RES> responseClz;
    protected Integer timeout;
    protected String token;
    protected boolean tokenExpired = false;
    protected TokenExpiryHandler tokenExpiryHandler;

    public static class Builder<REQ, RES> {
        protected TPLINKAppServer appServerConfig;
        protected AppServerParams appServerParams;
        protected String appServerUrl;
        protected String appServerUrlPath;
        protected IOTRequest context;
        protected String method;
        protected REQ request;
        protected String requestId;
        protected Class<RES> responseClz;
        protected Integer timeout;
        protected String token;
        protected TokenExpiryHandler tokenExpiryHandler;

        public Builder<REQ, RES> appServerConfig(TPLINKAppServer tPLINKAppServer) {
            this.appServerConfig = tPLINKAppServer;
            return this;
        }

        public Builder<REQ, RES> appServerParams(AppServerParams appServerParams) {
            this.appServerParams = appServerParams;
            return this;
        }

        public Builder<REQ, RES> appServerUrl(String str) {
            this.appServerUrl = str;
            return this;
        }

        public Builder<REQ, RES> appServerUrlPath(String str) {
            this.appServerUrlPath = str;
            return this;
        }

        public AppServerHttpClient<REQ, RES> build() {
            AppServerHttpClient<REQ, RES> appServerHttpClient = new AppServerHttpClient<>();
            appServerHttpClient.setRequestId(this.requestId);
            appServerHttpClient.setAppServerUrl(this.appServerUrl);
            appServerHttpClient.setAppServerUrlPath(this.appServerUrlPath);
            appServerHttpClient.setMethod(this.method);
            appServerHttpClient.setRequest(this.request);
            appServerHttpClient.setResponseClz(this.responseClz);
            appServerHttpClient.setToken(this.token);
            appServerHttpClient.setAppServerConfig(this.appServerConfig);
            appServerHttpClient.setAppServerParams(this.appServerParams);
            appServerHttpClient.setTokenExpiryHandler(this.tokenExpiryHandler);
            appServerHttpClient.setContext(this.context);
            appServerHttpClient.setTimeout(this.timeout);
            return appServerHttpClient;
        }

        public Builder<REQ, RES> context(IOTRequest iOTRequest) {
            this.context = iOTRequest;
            return this;
        }

        public Builder<REQ, RES> method(String str) {
            this.method = str;
            return this;
        }

        public Builder<REQ, RES> request(REQ req) {
            this.request = req;
            return this;
        }

        public Builder<REQ, RES> requestId(String str) {
            this.requestId = str;
            return this;
        }

        public Builder<REQ, RES> responseClz(Class<RES> cls) {
            this.responseClz = cls;
            return this;
        }

        public Builder<REQ, RES> timeout(Integer num) {
            this.timeout = num;
            return this;
        }

        public Builder<REQ, RES> token(String str) {
            this.token = str;
            return this;
        }

        public Builder<REQ, RES> tokenExpiryHandler(TokenExpiryHandler tokenExpiryHandler) {
            this.tokenExpiryHandler = tokenExpiryHandler;
            return this;
        }
    }

    private static final class TokenExpirationLock {
        private String renewedToken;
        private boolean valid;

        private TokenExpirationLock() {
            this.valid = false;
        }

        private void startTimer() {
            new Timer().schedule(new TimerTask() { // from class: com.tplinkra.tplink.appserver.internal.AppServerHttpClient.TokenExpirationLock.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    TokenExpirationLock.this.invalidate();
                }
            }, WorkRequest.MIN_BACKOFF_MILLIS);
        }

        public void invalidate() {
            this.valid = false;
            this.renewedToken = null;
        }

        public boolean isValid() {
            return this.valid;
        }

        public String renewedToken() {
            return this.renewedToken;
        }

        public void setRenewedToken(String str) {
            this.renewedToken = str;
            this.valid = true;
            startTimer();
        }
    }

    AppServerHttpClient() {
    }

    protected static boolean verifyCertificate() {
        TPLINKAppServer tplinkAppServer = Configuration.getConfig().getTplinkAppServer();
        if (tplinkAppServer == null) {
            return false;
        }
        return Utils.O(tplinkAppServer.getVerifyCertificate(), false);
    }

    protected AppServerRes<RES> analysisResponse(j jVar) throws Exception {
        AppServerRes<RES> appServerRes = new AppServerRes<>();
        if (jVar.v("error_code")) {
            appServerRes.setErrorCode(Integer.valueOf(jVar.s("error_code").c()));
        }
        if (jVar.v(NotificationCompat.CATEGORY_MESSAGE)) {
            appServerRes.setMsg(jVar.s(NotificationCompat.CATEGORY_MESSAGE).j());
        }
        return appServerRes;
    }

    public TPLINKAppServer getAppServerConfig() {
        return this.appServerConfig;
    }

    public AppServerParams getAppServerParams() {
        return this.appServerParams;
    }

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public String getAppServerUrlPath() {
        return this.appServerUrlPath;
    }

    public IOTRequest getContext() {
        return this.context;
    }

    public String getMethod() {
        return this.method;
    }

    public REQ getRequest() {
        return this.request;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public Class<RES> getResponseClz() {
        return this.responseClz;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public String getToken() {
        return this.token;
    }

    public TokenExpiryHandler getTokenExpiryHandler() {
        return this.tokenExpiryHandler;
    }

    public String getUrl(String str, String str2, String str3) {
        if (Utils.h0(str)) {
            str = this.appServerConfig.getEndpoint();
        }
        URLBuilder uRLBuilder = new URLBuilder(str);
        if (!Utils.h0(str3)) {
            uRLBuilder.m(str3);
        }
        if (!Utils.h0(str2)) {
            uRLBuilder.a("token", str2);
        }
        AppServerParams appServerParams = this.appServerParams;
        if (appServerParams != null) {
            if (!Utils.h0(appServerParams.getAppName())) {
                uRLBuilder.a("appName", this.appServerParams.getAppName());
            }
            if (!Utils.h0(this.appServerParams.getAppVersion())) {
                uRLBuilder.a("appVer", this.appServerParams.getAppVersion());
            }
            if (!Utils.h0(this.appServerParams.getTerminalID())) {
                uRLBuilder.a("termID", this.appServerParams.getTerminalID());
            }
            if (!Utils.h0(this.appServerParams.getOsPlatform())) {
                uRLBuilder.a("ospf", this.appServerParams.getOsPlatform());
            }
            if (!Utils.h0(this.appServerParams.getNetworkType())) {
                uRLBuilder.a("netType", this.appServerParams.getNetworkType());
            }
            if (!Utils.h0(this.appServerParams.getBizCloudType())) {
                uRLBuilder.a("bizCloudType", this.appServerParams.getBizCloudType());
            }
            if (Utils.h0(this.appServerParams.getLocale())) {
                uRLBuilder.a(AuthenticationConstants.FACET_LOCALE, Locale.getDefault().toString());
            } else {
                uRLBuilder.a(AuthenticationConstants.FACET_LOCALE, this.appServerParams.getLocale());
            }
            if (!Utils.h0(this.appServerParams.getBrand())) {
                uRLBuilder.a("brand", this.appServerParams.getBrand());
            }
            if (!Utils.h0(this.appServerParams.getTermModel())) {
                uRLBuilder.a("model", this.appServerParams.getTermModel());
            }
            if (!Utils.h0(this.appServerParams.getTermName())) {
                uRLBuilder.a("termName", this.appServerParams.getTermName());
            }
            if (Utils.h0(this.appServerParams.getTermMeta())) {
                uRLBuilder.a("termMeta", "1");
            } else {
                uRLBuilder.a("termMeta", this.appServerParams.getTermMeta());
            }
        }
        return uRLBuilder.toString();
    }

    protected void handleOtherError(AppServerRes<RES> appServerRes) {
        throw new IOTRuntimeException(appServerRes.getErrorCode(), appServerRes.getMsg());
    }

    protected AppServerRes<RES> handleTokenError(AppServerRes<RES> appServerRes) throws Exception {
        AppServerRes<RES> appServerResPost;
        this.tokenExpired = true;
        TokenExpirationLock tokenExpirationLock = EXPIRATION_HANDLER_LOCK;
        synchronized (tokenExpirationLock) {
            if (tokenExpirationLock.isValid()) {
                this.token = tokenExpirationLock.renewedToken();
            } else {
                String strA = this.tokenExpiryHandler.a(this.context);
                if (Utils.h0(strA)) {
                    throw new IOTRuntimeException(appServerRes.getErrorCode(), appServerRes.getMsg());
                }
                this.token = strA;
                tokenExpirationLock.setRenewedToken(strA);
            }
            appServerResPost = post();
        }
        return appServerResPost;
    }

    protected boolean needToRefreshToken(Integer num) {
        return num.intValue() == -20651 || num.intValue() == -20675;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <REQ, RES> AppServerRes<RES> post() throws Exception {
        AppServerReq appServerReq = new AppServerReq();
        appServerReq.setMethod(getMethod());
        appServerReq.setParams(getRequest());
        HttpClient httpClient = new HttpClient(getRequestId(), getUrl(getAppServerUrl(), getToken(), getAppServerUrlPath()));
        httpClient.setRequest(Utils.A0(appServerReq));
        httpClient.setReadTimeout(this.appServerConfig.getTimeout().intValue());
        httpClient.setContentType(HttpHeaders.Values.APPLICATION_JSON);
        httpClient.setTestContext(IOTUtils.F(this.context));
        Integer num = this.timeout;
        if (num != null) {
            httpClient.setConnectionTimeout(num.intValue());
            httpClient.setReadTimeout(this.timeout.intValue());
        }
        if (verifyCertificate()) {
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
        if (appServerResAnalysisResponse.getErrorCode().intValue() != 0) {
            handleOtherError(appServerResAnalysisResponse);
        }
        if (jVarS0.v("result")) {
            appServerResAnalysisResponse.setResult(Utils.B(jVarS0.u("result"), getResponseClz()));
        }
        return appServerResAnalysisResponse;
    }

    void setAppServerConfig(TPLINKAppServer tPLINKAppServer) {
        this.appServerConfig = tPLINKAppServer;
    }

    void setAppServerParams(AppServerParams appServerParams) {
        this.appServerParams = appServerParams;
    }

    void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    void setAppServerUrlPath(String str) {
        this.appServerUrlPath = str;
    }

    void setContext(IOTRequest iOTRequest) {
        this.context = iOTRequest;
    }

    void setMethod(String str) {
        this.method = str;
    }

    void setRequest(REQ req) {
        this.request = req;
    }

    void setRequestId(String str) {
        this.requestId = str;
    }

    void setResponseClz(Class<RES> cls) {
        this.responseClz = cls;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }

    void setToken(String str) {
        this.token = str;
    }

    void setTokenExpiryHandler(TokenExpiryHandler tokenExpiryHandler) {
        this.tokenExpiryHandler = tokenExpiryHandler;
    }
}
