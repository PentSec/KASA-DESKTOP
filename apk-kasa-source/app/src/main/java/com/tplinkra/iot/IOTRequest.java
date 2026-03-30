package com.tplinkra.iot;

import com.google.gson.j;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.schema.Ignore;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.exceptions.ForbiddenException;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.exceptions.UnauthorizedException;
import com.tplinkra.iot.profile.ProfileContext;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.qa.TestContext;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class IOTRequest<T extends Request> implements ServiceContext {
    private static final long serialVersionUID = 1;
    private String connectionId;
    private String correlationId;
    private T data;
    private transient String debugInfo;
    private IOTContextImpl iotContext;
    private String method;
    private String module;
    private RequestOptions options;
    private transient ProfileContext profile;

    @Ignore
    private String raw;
    private String requestId;
    private transient ResponseHandler responseHandler;
    private Boolean skipRedirection;
    private String source;
    private String sourceRegion;
    private TestContext testContext;
    private Integer timeout;
    private transient Long timestamp;
    private Integer version;

    public static class RequestBuilder<T extends Request> {
        private String connectionId;
        private String correlationId;
        private T data;
        private String debugInfo;
        private IOTContextImpl iotContext;
        private String method;
        private String module;
        private RequestOptions options;
        private ProfileContext profile;
        private String requestId;
        private transient ResponseHandler responseHandler;
        private Boolean skipRedirection;
        private String source;
        private String sourceRegion;
        private TestContext testContext;
        private Integer timeout;
        private transient Long timestamp;
        private Integer version;

        private UserContextImpl getOrCreateAdminContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            UserContextImpl adminContext = orCreateIotContext.getAdminContext();
            if (adminContext != null) {
                return adminContext;
            }
            UserContextImpl userContextImpl = new UserContextImpl();
            orCreateIotContext.setAdminContext(userContextImpl);
            return userContextImpl;
        }

        private DeviceContextImpl getOrCreateDeviceContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            DeviceContextImpl deviceContext = orCreateIotContext.getDeviceContext();
            if (deviceContext != null) {
                return deviceContext;
            }
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            orCreateIotContext.setDeviceContext(deviceContextImpl);
            return deviceContextImpl;
        }

        private IOTContextImpl getOrCreateIotContext() {
            if (this.iotContext == null) {
                this.iotContext = new IOTContextImpl();
            }
            return this.iotContext;
        }

        private DeviceContextImpl getOrCreateParentDeviceContext() {
            DeviceContextImpl orCreateDeviceContext = getOrCreateDeviceContext();
            DeviceContextImpl parentDeviceContext = orCreateDeviceContext.getParentDeviceContext();
            if (parentDeviceContext != null) {
                return parentDeviceContext;
            }
            DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
            orCreateDeviceContext.setParentDeviceContext(deviceContextImpl);
            return deviceContextImpl;
        }

        private UserContextImpl getOrCreateUserContext() {
            IOTContextImpl orCreateIotContext = getOrCreateIotContext();
            UserContextImpl userContext = orCreateIotContext.getUserContext();
            if (userContext != null) {
                return userContext;
            }
            UserContextImpl userContextImpl = new UserContextImpl();
            orCreateIotContext.setUserContext(userContextImpl);
            return userContextImpl;
        }

        public RequestBuilder<T> accountId(Long l11) {
            return withAccountId(l11);
        }

        public RequestBuilder<T> accountToken(String str) {
            return withAccountToken(str);
        }

        public RequestBuilder<T> actorContext(ActorContext actorContext) {
            return withActorContext(actorContext);
        }

        public <UC extends UserContext> RequestBuilder<T> adminContext(UC uc2) {
            getOrCreateIotContext().setAdminContext((UserContextImpl) uc2);
            return this;
        }

        public IOTRequest<T> build() {
            IOTRequest<T> iOTRequest = new IOTRequest<>();
            iOTRequest.setIotContext(this.iotContext);
            iOTRequest.setModule(this.module);
            iOTRequest.setMethod(this.method);
            iOTRequest.setData(this.data);
            iOTRequest.setRequestId(this.requestId);
            iOTRequest.setCorrelationId(this.correlationId);
            iOTRequest.setResponseHandler(this.responseHandler);
            iOTRequest.setTimestamp(this.timestamp);
            iOTRequest.setVersion(this.version);
            iOTRequest.setSource(this.source);
            iOTRequest.setTimeout(this.timeout);
            iOTRequest.setSourceRegion(this.sourceRegion);
            iOTRequest.setConnectionId(this.connectionId);
            iOTRequest.setOptions(this.options);
            iOTRequest.setProfile(this.profile);
            iOTRequest.setDebugInfo(this.debugInfo);
            iOTRequest.setTestContext(this.testContext);
            iOTRequest.setSkipRedirection(this.skipRedirection);
            if (Utils.h0(iOTRequest.getRequestId())) {
                iOTRequest.setRequestId(Utils.G());
            }
            if (iOTRequest.getTimestamp() == null) {
                iOTRequest.setTimestamp(Long.valueOf(System.currentTimeMillis()));
            }
            return iOTRequest;
        }

        public RequestBuilder<T> clientId(String str) {
            return withClientId(str);
        }

        public RequestBuilder<T> clientSecret(String str) {
            return withClientSecret(str);
        }

        public RequestBuilder<T> connectionId(String str) {
            return withConnectionId(str);
        }

        public RequestBuilder<T> correlationId(String str) {
            return withCorrelationId(str);
        }

        public RequestBuilder<T> debugInfo(String str) {
            return withDebugInfo(str);
        }

        public <DC extends DeviceContext> RequestBuilder<T> deviceContext(DC dc2) {
            return withDeviceContext(dc2);
        }

        public RequestBuilder<T> deviceId(String str) {
            return withDeviceId(str);
        }

        public RequestBuilder<T> deviceToken(String str) {
            return withDeviceToken(str);
        }

        public RequestBuilder<T> deviceType(String str) {
            return withDeviceType(str);
        }

        public RequestBuilder<T> email(String str) {
            return withEmail(str);
        }

        public <IOTC extends IOTContext> RequestBuilder<T> iotContext(IOTC iotc) {
            return withIotContext(iotc);
        }

        public RequestBuilder<T> method(String str) {
            return withMethod(str);
        }

        public RequestBuilder<T> model(String str) {
            return withModel(str);
        }

        public RequestBuilder<T> module(String str) {
            return withModule(str);
        }

        public RequestBuilder<T> options(RequestOptions requestOptions) {
            return withOptions(requestOptions);
        }

        public RequestBuilder<T> parentDeviceId(String str) {
            return withParentDeviceId(str);
        }

        public RequestBuilder<T> parentDeviceType(String str) {
            return withParentDeviceType(str);
        }

        public RequestBuilder<T> parentModel(String str) {
            return withParentModel(str);
        }

        public RequestBuilder<T> profile(ProfileContext profileContext) {
            return withProfile(profileContext);
        }

        public RequestBuilder<T> profileId(String str) {
            getOrCreateUserContext().setProfileId(str);
            return this;
        }

        public RequestBuilder<T> request(T t11) {
            return withRequest(t11);
        }

        public RequestBuilder<T> requestId(String str) {
            return withRequestId(str);
        }

        public RequestBuilder<T> responseHandler(ResponseHandler responseHandler) {
            return withResponseHandler(responseHandler);
        }

        public RequestBuilder<T> skipRedirection(Boolean bool) {
            this.skipRedirection = bool;
            return this;
        }

        public RequestBuilder<T> source(String str) {
            return withSource(str);
        }

        public RequestBuilder<T> sourceRegion(String str) {
            return withSourceRegion(str);
        }

        public RequestBuilder<T> terminalId(String str) {
            return withTerminalId(str);
        }

        public RequestBuilder<T> testContext(TestContext testContext) {
            return withTestContext(testContext);
        }

        public RequestBuilder<T> timeout(Integer num) {
            return withTimeout(num);
        }

        public RequestBuilder<T> timestamp(Long l11) {
            return withTimestamp(l11);
        }

        public RequestBuilder<T> timezoneId(String str) {
            return withTimezoneId(str);
        }

        public <UC extends UserContext> RequestBuilder<T> userContext(UC uc2) {
            return withUserContext(uc2);
        }

        public RequestBuilder<T> version(Integer num) {
            return withVersion(num);
        }

        @Deprecated
        public RequestBuilder<T> withAccountId(Long l11) {
            getOrCreateUserContext().setAccountId(l11);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withAccountToken(String str) {
            getOrCreateUserContext().setAccountToken(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withActorContext(ActorContext actorContext) {
            getOrCreateIotContext().setActorContext(actorContext);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withClientId(String str) {
            getOrCreateUserContext().setClientId(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withClientSecret(String str) {
            getOrCreateUserContext().setClientSecret(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withConnectionId(String str) {
            this.connectionId = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withCorrelationId(String str) {
            this.correlationId = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withDebugInfo(String str) {
            this.debugInfo = str;
            return this;
        }

        @Deprecated
        public <DC extends DeviceContext> RequestBuilder<T> withDeviceContext(DC dc2) {
            getOrCreateIotContext().setDeviceContext(dc2);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withDeviceId(String str) {
            getOrCreateDeviceContext().setDeviceId(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withDeviceToken(String str) {
            getOrCreateDeviceContext().setDeviceToken(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withDeviceType(String str) {
            getOrCreateDeviceContext().setDeviceType(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withEmail(String str) {
            getOrCreateUserContext().setEmail(Utils.v0(str));
            return this;
        }

        @Deprecated
        public <IOTC extends IOTContext> RequestBuilder<T> withIotContext(IOTC iotc) {
            this.iotContext = (IOTContextImpl) iotc;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withMethod(String str) {
            this.method = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withModel(String str) {
            getOrCreateDeviceContext().setModel(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withModule(String str) {
            this.module = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withOptions(RequestOptions requestOptions) {
            this.options = requestOptions;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withParentDeviceId(String str) {
            getOrCreateParentDeviceContext().setDeviceId(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withParentDeviceType(String str) {
            getOrCreateParentDeviceContext().setDeviceType(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withParentModel(String str) {
            getOrCreateParentDeviceContext().setModel(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withProfile(ProfileContext profileContext) {
            this.profile = profileContext;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withRequest(T t11) {
            if (t11 == null) {
                return this;
            }
            this.data = t11;
            this.method = t11.getMethod();
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withRequestId(String str) {
            this.requestId = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withResponseHandler(ResponseHandler responseHandler) {
            this.responseHandler = responseHandler;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withSource(String str) {
            this.source = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withSourceRegion(String str) {
            this.sourceRegion = str;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withTerminalId(String str) {
            getOrCreateUserContext().setTerminalId(str);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withTestContext(TestContext testContext) {
            this.testContext = testContext;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withTimeout(Integer num) {
            this.timeout = num;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withTimestamp(Long l11) {
            this.timestamp = l11;
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withTimezoneId(String str) {
            getOrCreateUserContext().setTimezoneId(str);
            return this;
        }

        @Deprecated
        public <UC extends UserContext> RequestBuilder<T> withUserContext(UC uc2) {
            getOrCreateIotContext().setUserContext(uc2);
            return this;
        }

        @Deprecated
        public RequestBuilder<T> withVersion(Integer num) {
            this.version = num;
            return this;
        }
    }

    public static class ResponseBuilder<R> {
        private String correlationId;
        private R data;
        private String debugInfo;
        private String description;
        private Integer errorCode;
        private transient Exception exception;
        private String method;
        private String module;
        private String msg;
        private String raw;
        private IOTRequest request;
        private String requestId;
        private Long responseTime;
        private IOTResponseStatus status;
        private TestContext testContext;
        private Integer version;

        public IOTResponse<R> build() {
            IOTRequest iOTRequest;
            IOTResponse<R> iOTResponse = new IOTResponse<>();
            iOTResponse.setRequest(this.request);
            iOTResponse.setStatus(this.status);
            iOTResponse.setErrorCode(this.errorCode);
            iOTResponse.setMsg(this.msg);
            iOTResponse.setDescription(this.description);
            iOTResponse.setData(this.data);
            iOTResponse.setRaw(this.raw);
            iOTResponse.setResponseTime(this.responseTime);
            iOTResponse.setRequestId(this.requestId);
            iOTResponse.setCorrelationId(this.correlationId);
            iOTResponse.setRaw(this.raw);
            iOTResponse.setVersion(this.version);
            iOTResponse.setTestContext(this.testContext);
            iOTResponse.setMethod(this.method);
            iOTResponse.setModule(this.module);
            iOTResponse.setDebugInfo(this.debugInfo);
            Exception exc = this.exception;
            if (exc != null) {
                iOTResponse.setException(exc);
                Exception exc2 = this.exception;
                if (exc2 instanceof UnauthorizedException) {
                    iOTResponse.setStatus(IOTResponseStatus.UNAUTHORIZED);
                } else if (exc2 instanceof ForbiddenException) {
                    iOTResponse.setStatus(IOTResponseStatus.FORBIDDEN);
                }
                Exception exc3 = this.exception;
                if (exc3 instanceof IOTRuntimeException) {
                    IOTRuntimeException iOTRuntimeException = (IOTRuntimeException) exc3;
                    if (iOTResponse.getErrorCode() == null) {
                        iOTResponse.setErrorCode(iOTRuntimeException.getErrorCode());
                    }
                    if (Utils.h0(iOTResponse.getMsg())) {
                        iOTResponse.setMsg(iOTRuntimeException.getMessage());
                    }
                    if (iOTResponse.getStatus() == null) {
                        iOTResponse.setStatus(IOTResponseStatus.FAILED);
                    }
                } else if (exc3 instanceof IOTException) {
                    IOTException iOTException = (IOTException) exc3;
                    if (iOTResponse.getErrorCode() == null) {
                        iOTResponse.setErrorCode(iOTException.getErrorCode());
                    }
                    if (Utils.h0(iOTResponse.getMsg())) {
                        iOTResponse.setMsg(iOTException.getMessage());
                    }
                    if (iOTResponse.getStatus() == null) {
                        iOTResponse.setStatus(IOTResponseStatus.FAILED);
                    }
                } else {
                    if (Utils.h0(iOTResponse.getMsg())) {
                        iOTResponse.setMsg(this.exception.getMessage());
                    }
                    if (iOTResponse.getErrorCode() == null) {
                        iOTResponse.setErrorCode(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION));
                    }
                    if (iOTResponse.getStatus() == null) {
                        iOTResponse.setStatus(IOTResponseStatus.ERROR);
                    }
                }
            }
            if (this.responseTime == null && this.request.getTimestamp() != null) {
                this.responseTime = Long.valueOf(System.currentTimeMillis() - this.request.getTimestamp().longValue());
            }
            if (Utils.h0(this.requestId) && (iOTRequest = this.request) != null) {
                this.requestId = iOTRequest.getRequestId();
            }
            return iOTResponse;
        }

        public ResponseBuilder<R> withCorrelationId(String str) {
            this.correlationId = str;
            return this;
        }

        public ResponseBuilder<R> withDebugInfo(String str) {
            this.debugInfo = str;
            return this;
        }

        public ResponseBuilder<R> withDescription(String str) {
            this.description = str;
            return this;
        }

        public ResponseBuilder<R> withErrorCode(Integer num) {
            this.errorCode = num;
            return this;
        }

        public ResponseBuilder<R> withException(Exception exc) {
            this.exception = exc;
            return this;
        }

        public ResponseBuilder<R> withIotRequest(IOTRequest iOTRequest) {
            this.request = iOTRequest;
            this.requestId = iOTRequest.getRequestId();
            this.correlationId = iOTRequest.getCorrelationId();
            this.version = iOTRequest.getVersion();
            return this;
        }

        public ResponseBuilder<R> withMethod(String str) {
            this.method = str;
            return this;
        }

        public ResponseBuilder<R> withModule(String str) {
            this.module = str;
            return this;
        }

        public ResponseBuilder<R> withMsg(String str) {
            this.msg = str;
            return this;
        }

        public ResponseBuilder<R> withRaw(String str) {
            this.raw = str;
            return this;
        }

        public ResponseBuilder<R> withRequestId(String str) {
            this.requestId = str;
            return this;
        }

        public ResponseBuilder<R> withResponse(R r11) {
            this.data = r11;
            return this;
        }

        public ResponseBuilder<R> withResponseTime(Long l11) {
            this.responseTime = l11;
            return this;
        }

        public ResponseBuilder<R> withStatus(IOTResponseStatus iOTResponseStatus) {
            this.status = iOTResponseStatus;
            return this;
        }

        public ResponseBuilder<R> withTestContext(TestContext testContext) {
            this.testContext = testContext;
            return this;
        }

        public ResponseBuilder<R> withVersion(Integer num) {
            this.version = num;
            return this;
        }
    }

    public IOTRequest() {
        this.requestId = Utils.G();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public static <T extends Request> RequestBuilder<T> builder() {
        return new RequestBuilder<>();
    }

    private void cloneCommon(IOTResponse iOTResponse) {
        ProfileContext profileContext;
        iOTResponse.setRequestId(this.requestId);
        iOTResponse.setCorrelationId(this.correlationId);
        iOTResponse.setMethod(this.method);
        iOTResponse.setModule(this.module);
        iOTResponse.setDebugInfo(this.debugInfo);
        TestContext testContext = this.testContext;
        if (testContext != null) {
            if (testContext.getCredentials() == null && (profileContext = this.profile) != null) {
                if (profileContext.getAdmin() != null) {
                    this.testContext.setAdminCredentials(this.profile.getAdmin().getCredentials());
                }
                if (this.profile.getCustomer() != null) {
                    this.testContext.setCustomerCredentials(this.profile.getCustomer().getCredentials());
                }
                if (this.profile.getClient() != null) {
                    this.testContext.setClientCredentials(this.profile.getClient().getCredentials());
                }
            }
            iOTResponse.setTestContext(this.testContext);
        }
    }

    private DeviceContextImpl getOrCreateDeviceContext() {
        IOTContextImpl orCreateIotContext = getOrCreateIotContext();
        DeviceContextImpl deviceContext = orCreateIotContext.getDeviceContext();
        if (deviceContext != null) {
            return deviceContext;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        orCreateIotContext.setDeviceContext(deviceContextImpl);
        return deviceContextImpl;
    }

    private IOTContextImpl getOrCreateIotContext() {
        IOTContextImpl iOTContextImpl = this.iotContext;
        if (iOTContextImpl == null) {
            iOTContextImpl = new IOTContextImpl();
        }
        this.iotContext = iOTContextImpl;
        return iOTContextImpl;
    }

    private DeviceContextImpl getOrCreateParentDeviceContext() {
        DeviceContextImpl orCreateDeviceContext = getOrCreateDeviceContext();
        DeviceContextImpl parentDeviceContext = orCreateDeviceContext.getParentDeviceContext();
        if (parentDeviceContext != null) {
            return parentDeviceContext;
        }
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        orCreateDeviceContext.setParentDeviceContext(deviceContextImpl);
        return deviceContextImpl;
    }

    private TestContext getOrCreateTestContext() {
        TestContext testContext = this.testContext;
        if (testContext == null) {
            testContext = new TestContext();
        }
        this.testContext = testContext;
        return testContext;
    }

    private UserContextImpl getOrCreateUserContext() {
        IOTContextImpl orCreateIotContext = getOrCreateIotContext();
        UserContextImpl userContext = orCreateIotContext.getUserContext();
        if (userContext != null) {
            return userContext;
        }
        UserContextImpl userContextImpl = new UserContextImpl();
        orCreateIotContext.setUserContext(userContextImpl);
        return userContextImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDebugInfo(String str) {
        this.debugInfo = str;
    }

    public void addDebugInfo(String str) {
        if (Utils.h0(str)) {
            return;
        }
        if (this.debugInfo == null) {
            this.debugInfo = str;
            return;
        }
        this.debugInfo += ", " + str;
    }

    public <REQ extends Request> IOTRequest<REQ> clone(REQ req) {
        IOTContextImpl iOTContextImpl = this.iotContext;
        IOTRequest<REQ> iOTRequest = new IOTRequest<>(iOTContextImpl != null ? iOTContextImpl.m130clone() : null, req);
        iOTRequest.setRequestId(this.requestId);
        iOTRequest.setCorrelationId(this.correlationId);
        iOTRequest.setSource(this.source);
        iOTRequest.setSourceRegion(this.sourceRegion);
        iOTRequest.setRaw(this.raw);
        iOTRequest.setOptions(this.options);
        iOTRequest.setProfile(this.profile);
        iOTRequest.setDebugInfo(this.debugInfo);
        iOTRequest.setTestContext(this.testContext);
        if (getTimeout() != null) {
            iOTRequest.setTimeout(getTimeout());
        }
        if (getConnectionId() != null) {
            iOTRequest.setConnectionId(getConnectionId());
        }
        return iOTRequest;
    }

    public <REQ extends Request> IOTRequest<REQ> cloneMinimal(REQ req) {
        IOTRequest<REQ> iOTRequest = new IOTRequest<>(req);
        iOTRequest.setRequestId(this.requestId);
        iOTRequest.setCorrelationId(this.correlationId);
        iOTRequest.setTestContext(this.testContext);
        return iOTRequest;
    }

    public <S extends Request> RequestBuilder<S> cloneUsingBuilder() {
        RequestBuilder<S> requestBuilder = new RequestBuilder<>();
        requestBuilder.iotContext(this.iotContext).requestId(this.requestId).responseHandler(this.responseHandler).source(this.source).sourceRegion(this.sourceRegion).timeout(this.timeout).connectionId(this.connectionId).correlationId(this.correlationId).options(this.options).debugInfo(this.debugInfo).testContext(this.testContext);
        return requestBuilder;
    }

    public <R> ResponseBuilder<R> cloneUsingResponseBuilder() {
        ResponseBuilder<R> responseBuilder = new ResponseBuilder<>();
        cloneCommon(responseBuilder);
        return responseBuilder;
    }

    public String getConnectionId() {
        return this.connectionId;
    }

    public String getCorrelationId() {
        return this.correlationId;
    }

    public T getData() {
        return this.data;
    }

    public String getDebugInfo() {
        return this.debugInfo;
    }

    public IOTContextImpl getIotContext() {
        return this.iotContext;
    }

    public String getMethod() {
        return this.method;
    }

    public String getModule() {
        return this.module;
    }

    public RequestOptions getOptions() {
        return this.options;
    }

    public ProfileContext getProfile() {
        return this.profile;
    }

    public String getRaw() {
        return this.raw;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public ResponseHandler getResponseHandler() {
        return this.responseHandler;
    }

    public Boolean getSkipRedirection() {
        return this.skipRedirection;
    }

    public String getSource() {
        return this.source;
    }

    public String getSourceRegion() {
        return this.sourceRegion;
    }

    public TestContext getTestContext() {
        return this.testContext;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public Integer getVersion() {
        return this.version;
    }

    public boolean hasAccountRegion() {
        IOTContextImpl iOTContextImpl = this.iotContext;
        if (iOTContextImpl == null || iOTContextImpl.getUserContext() == null) {
            return false;
        }
        return !Utils.h0(this.iotContext.getUserContext().getRegion());
    }

    public <R> ResponseBuilder<R> responseBuilder() {
        return new ResponseBuilder().withIotRequest(this);
    }

    public void setAccountId(Long l11) {
        getOrCreateUserContext().setAccountId(l11);
    }

    public void setAccountRegion(String str) {
        getOrCreateUserContext().setRegion(str);
    }

    public void setAccountToken(String str) {
        getOrCreateUserContext().setAccountToken(str);
    }

    public void setActorContext(ActorContext actorContext) {
        getOrCreateIotContext().setActorContext(actorContext);
    }

    public void setConnectionId(String str) {
        this.connectionId = str;
    }

    public void setCorrelationId(String str) {
        this.correlationId = str;
    }

    public void setData(T t11) {
        if (t11 == null) {
            return;
        }
        this.data = t11;
        this.method = t11.getMethod();
    }

    public void setDeviceContext(DeviceContext deviceContext) {
        getOrCreateIotContext().setDeviceContext(deviceContext);
    }

    public void setDeviceId(String str) {
        getOrCreateDeviceContext().setDeviceId(str);
    }

    public void setDeviceToken(String str) {
        getOrCreateDeviceContext().setDeviceToken(str);
    }

    public void setEmail(String str) {
        getOrCreateUserContext().setEmail(Utils.v0(str));
    }

    public void setIotContext(IOTContext iOTContext) {
        this.iotContext = (IOTContextImpl) iOTContext;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setModule(String str) {
        this.module = str;
    }

    public void setOptions(RequestOptions requestOptions) {
        this.options = requestOptions;
    }

    public void setParentDeviceToken(String str) {
        getOrCreateParentDeviceContext().setDeviceToken(str);
    }

    public void setProfile(ProfileContext profileContext) {
        this.profile = profileContext;
    }

    public void setProfileId(String str) {
        getOrCreateUserContext().setProfileId(str);
    }

    public void setRaw(String str) {
        this.raw = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public void setResponseHandler(ResponseHandler responseHandler) {
        this.responseHandler = responseHandler;
    }

    public void setSkipRedirection(Boolean bool) {
        this.skipRedirection = bool;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setSourceRegion(String str) {
        this.sourceRegion = str;
    }

    public void setTerminalId(String str) {
        getOrCreateUserContext().setTerminalId(str);
    }

    public void setTestContext(TestContext testContext) {
        this.testContext = testContext;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }

    public void setVersion(Integer num) {
        this.version = num;
    }

    public void setWhitelistRoles(Set<String> set) {
        getOrCreateUserContext().setWhitelistRoles(set);
    }

    public void setWhitelistStatus(Integer num) {
        getOrCreateUserContext().setWhitelistStatus(num);
    }

    public String toJSON() {
        return Utils.A0(this);
    }

    public j toJsonObject() {
        return Utils.s0(toJSON());
    }

    public IOTRequest(IOTContext iOTContext, T t11) {
        this.iotContext = (IOTContextImpl) iOTContext;
        this.data = t11;
        if (t11 != null) {
            this.method = t11.getMethod();
        }
        this.requestId = Utils.G();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public IOTRequest(IOTContext iOTContext) {
        this.iotContext = (IOTContextImpl) iOTContext;
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public IOTRequest(T t11) {
        this.data = t11;
        if (t11 != null) {
            this.method = t11.getMethod();
        }
        this.requestId = Utils.G();
        this.timestamp = Long.valueOf(System.currentTimeMillis());
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, RES res) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(iOTResponseStatus);
        cloneCommon(iOTResponse);
        iOTResponse.setData(res);
        return iOTResponse;
    }

    private <R> void cloneCommon(ResponseBuilder<R> responseBuilder) {
        ProfileContext profileContext;
        responseBuilder.withIotRequest(this);
        responseBuilder.withRequestId(this.requestId);
        responseBuilder.withCorrelationId(this.correlationId);
        responseBuilder.withMethod(this.method);
        responseBuilder.withModule(this.module);
        responseBuilder.withDebugInfo(this.debugInfo);
        TestContext testContext = this.testContext;
        if (testContext != null) {
            if (testContext.getCredentials() == null && (profileContext = this.profile) != null) {
                if (profileContext.getAdmin() != null) {
                    this.testContext.setAdminCredentials(this.profile.getAdmin().getCredentials());
                }
                if (this.profile.getCustomer() != null) {
                    this.testContext.setCustomerCredentials(this.profile.getCustomer().getCredentials());
                }
                if (this.profile.getClient() != null) {
                    this.testContext.setClientCredentials(this.profile.getClient().getCredentials());
                }
            }
            responseBuilder.withTestContext(this.testContext);
        }
    }

    public <RES extends Response> IOTResponse<RES> clone(Exception exc) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(exc);
        cloneCommon(iOTResponse);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, Exception exc) {
        IOTResponse<RES> iOTResponse = new IOTResponse<>(exc);
        iOTResponse.setStatus(iOTResponseStatus);
        cloneCommon(iOTResponse);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(int i11, String str, String str2) {
        IOTResponseStatus iOTResponseStatus = IOTResponseStatus.FAILED;
        if (i11 == -20651) {
            iOTResponseStatus = IOTResponseStatus.UNAUTHORIZED;
        } else if (i11 == -99106) {
            iOTResponseStatus = IOTResponseStatus.FORBIDDEN;
        }
        IOTResponse<RES> iOTResponse = new IOTResponse<>(iOTResponseStatus, Integer.valueOf(i11), str);
        cloneCommon(iOTResponse);
        iOTResponse.setDescription(str2);
        return iOTResponse;
    }

    public <RES extends Response> IOTResponse<RES> clone(IOTResponseStatus iOTResponseStatus, String str) {
        if (iOTResponseStatus == IOTResponseStatus.SUCCESS) {
            IOTResponse<RES> iOTResponse = new IOTResponse<>();
            cloneCommon(iOTResponse);
            iOTResponse.setStatus(iOTResponseStatus);
            iOTResponse.setMsg(str);
            return iOTResponse;
        }
        return clone(iOTResponseStatus.getCode(), str, null);
    }

    public <RES extends Response> IOTResponse<RES> clone(int i11, String str) {
        return clone(i11, str, null);
    }
}
