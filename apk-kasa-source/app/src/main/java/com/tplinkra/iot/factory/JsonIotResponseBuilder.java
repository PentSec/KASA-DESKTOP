package com.tplinkra.iot.factory;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.request.ActionRequest;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.RequestBuilder;
import com.tplinkra.iot.ResponseBuilder;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class JsonIotResponseBuilder implements ResponseBuilder {
    private static final SDKLogger logger = SDKLogger.v(JsonIotResponseBuilder.class);
    private RequestBuilder.RequestFactory factory;
    protected j j_response;
    private String method;
    private String module;
    protected IOTRequest request;
    protected Class<? extends Response> responseClz;

    public static class Builder<T extends Builder<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected IOTRequest f72918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected Class<? extends Response> f72919b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected j f72920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RequestBuilder.RequestFactory f72921d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f72922e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f72923f;

        public JsonIotResponseBuilder d() {
            return new JsonIotResponseBuilder(this);
        }

        public Builder e(IOTRequest iOTRequest) {
            this.f72918a = iOTRequest;
            return this;
        }

        public Builder f(j jVar) {
            this.f72920c = jVar;
            return this;
        }

        public Builder g(Class<? extends Response> cls) {
            this.f72919b = cls;
            return this;
        }
    }

    protected JsonIotResponseBuilder(Builder<?> builder) {
        this.request = builder.f72918a;
        this.responseClz = builder.f72919b;
        this.j_response = builder.f72920c;
        this.factory = ((Builder) builder).f72921d;
        this.module = ((Builder) builder).f72922e;
        this.method = ((Builder) builder).f72923f;
    }

    public static Builder builder() {
        return new Builder();
    }

    public j buildJsonObject(IOTRequest iOTRequest) {
        if (iOTRequest.getMethod() != null) {
            this.j_response.r(FirebaseAnalytics.Param.METHOD, iOTRequest.getMethod());
        }
        if (iOTRequest.getModule() != null) {
            this.j_response.r("module", iOTRequest.getModule());
        }
        if (iOTRequest.getRequestId() != null) {
            this.j_response.r("requestId", iOTRequest.getRequestId());
        }
        if (iOTRequest.getCorrelationId() != null) {
            this.j_response.r("correlationId", iOTRequest.getCorrelationId());
        }
        if (iOTRequest.getSource() != null) {
            this.j_response.r("source", iOTRequest.getSource());
        }
        if (iOTRequest.getSourceRegion() != null) {
            this.j_response.r("sourceRegion", iOTRequest.getSourceRegion());
        }
        if (iOTRequest.getTestContext() != null) {
            this.j_response.o("testContext", JsonUtils.q(iOTRequest.getTestContext()));
        }
        return this.j_response;
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getCorrelationId() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.W(jVar, "correlationId");
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public Response getData() {
        j jVar = this.j_response;
        if (jVar == null || !jVar.v("data")) {
            return null;
        }
        j jVarU = this.j_response.u("data");
        String module = getModule();
        String method = getMethod();
        Class cls = this.responseClz;
        if (cls == null) {
            RequestBuilder.RequestFactory requestFactory = this.factory;
            if (requestFactory != null) {
                cls = requestFactory.getResponseClass(method);
            }
            if (cls == null && !Utils.h0(module) && !Utils.h0(method)) {
                cls = RequestFactory.c(module, method);
            }
            if (cls == null && jVarU.v(ActionRequest.TYPE_URI)) {
                try {
                    cls = Class.forName(Utils.W(jVarU, ActionRequest.TYPE_URI));
                } catch (ClassNotFoundException e11) {
                    logger.n(Utils.A(e11), e11);
                }
            }
        }
        if (cls == null) {
            return null;
        }
        return (Response) JsonUtils.b(jVarU, cls);
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getDescription() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.W(jVar, "description");
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public Integer getErrorCode() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.U(jVar, "code");
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public Exception getException() {
        return null;
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getMethod() {
        if (!Utils.h0(this.method)) {
            return this.method;
        }
        j jVar = this.j_response;
        if (jVar != null && jVar.v(FirebaseAnalytics.Param.METHOD)) {
            String strW = Utils.W(this.j_response, FirebaseAnalytics.Param.METHOD);
            if (Utils.k0(strW)) {
                return strW;
            }
        }
        IOTRequest iOTRequest = this.request;
        if (iOTRequest != null) {
            return iOTRequest.getMethod();
        }
        return null;
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getModule() {
        if (!Utils.h0(this.module)) {
            return this.module;
        }
        j jVar = this.j_response;
        if (jVar != null && jVar.v("module")) {
            String strW = Utils.W(this.j_response, "module");
            if (Utils.k0(strW)) {
                return strW;
            }
        }
        IOTRequest iOTRequest = this.request;
        if (iOTRequest != null) {
            return iOTRequest.getModule();
        }
        return null;
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getMsg() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.W(jVar, NotificationCompat.CATEGORY_MESSAGE);
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public String getRequestId() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        String strW = Utils.W(jVar, "requestId");
        if (!Utils.h0(strW)) {
            return strW;
        }
        String requestId = this.request.getRequestId();
        if (Utils.h0(requestId)) {
            return null;
        }
        return requestId;
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public Long getResponseTime() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.V(jVar, "responseTime");
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public IOTResponseStatus getStatus() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        String strW = Utils.W(jVar, "status");
        if (Utils.h0(strW)) {
            return null;
        }
        return IOTResponseStatus.valueOf(strW);
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public Integer getStatusCode() {
        j jVar = this.j_response;
        if (jVar == null) {
            return null;
        }
        return Utils.U(jVar, "statusCode");
    }

    @Override // com.tplinkra.iot.ResponseBuilder
    public IOTResponse build() {
        IOTResponse iOTResponse = new IOTResponse();
        iOTResponse.setStatus(getStatus());
        iOTResponse.setErrorCode(getErrorCode());
        iOTResponse.setMsg(getMsg());
        iOTResponse.setDescription(getDescription());
        iOTResponse.setData(getData());
        iOTResponse.setResponseTime(getResponseTime());
        iOTResponse.setRequestId(getRequestId());
        iOTResponse.setCorrelationId(getCorrelationId());
        iOTResponse.setStatusCode(getStatusCode());
        iOTResponse.setModule(getModule());
        iOTResponse.setMethod(getMethod());
        return iOTResponse;
    }
}
