package com.tplinkra.tplink.appserver.internal;

import com.google.gson.j;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.tplink.appserver.internal.AppServerHttpClient;

/* JADX INFO: loaded from: classes7.dex */
class AppServerHttpClientV2<REQ, RES> extends AppServerHttpClient<REQ, RES> {

    public static final class BuilderV2<REQ, RES> extends AppServerHttpClient.Builder<REQ, RES> {
        @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient.Builder
        public AppServerHttpClientV2 build() {
            AppServerHttpClientV2 appServerHttpClientV2 = new AppServerHttpClientV2();
            appServerHttpClientV2.setRequestId(this.requestId);
            appServerHttpClientV2.setAppServerUrl(this.appServerUrl);
            appServerHttpClientV2.setAppServerUrlPath(this.appServerUrlPath);
            appServerHttpClientV2.setMethod(this.method);
            appServerHttpClientV2.setRequest(this.request);
            appServerHttpClientV2.setResponseClz(this.responseClz);
            appServerHttpClientV2.setToken(this.token);
            appServerHttpClientV2.setAppServerConfig(this.appServerConfig);
            appServerHttpClientV2.setAppServerParams(this.appServerParams);
            appServerHttpClientV2.setTokenExpiryHandler(this.tokenExpiryHandler);
            appServerHttpClientV2.setContext(this.context);
            appServerHttpClientV2.setTimeout(this.timeout);
            return appServerHttpClientV2;
        }
    }

    AppServerHttpClientV2() {
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    protected AppServerRes analysisResponse(j jVar) throws Exception {
        AppServerRes appServerRes = new AppServerRes();
        if (jVar.v("error_code")) {
            Integer numValueOf = Integer.valueOf(jVar.s("error_code").c());
            if (numValueOf.intValue() != 0) {
                throw new IOTRuntimeException(numValueOf, "Server busy");
            }
        }
        if (jVar.v("result")) {
            j jVarU = jVar.u("result");
            if (jVarU.v("errorCode")) {
                appServerRes.setErrorCode(Integer.valueOf(jVarU.s("errorCode").c()));
            }
            if (jVarU.v("errorMsg")) {
                appServerRes.setMsg(jVarU.s("errorMsg").j());
            }
        }
        return appServerRes;
    }

    @Override // com.tplinkra.tplink.appserver.internal.AppServerHttpClient
    protected void handleOtherError(AppServerRes<RES> appServerRes) {
    }
}
