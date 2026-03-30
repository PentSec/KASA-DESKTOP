package com.tplinkra.iot.factory;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.db.android.model.LocalDBLocation;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.ActorContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.RequestBuilder;
import com.tplinkra.iot.RequestOptions;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.AuthenticationUtils;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iot.util.JsonIotRequestExtractor;
import com.tplinkra.qa.TestContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class JsonIotRequestBuilder implements RequestBuilder<IOTRequest> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final SDKLogger f72905j = SDKLogger.v(JsonIotRequestBuilder.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected j f72906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f72907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected RequestBuilder.RequestFactory f72908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f72909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected j f72910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected j f72911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected j f72912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected j f72913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected j f72914i;

    public static class Builder<T extends Builder<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j f72915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f72916b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RequestBuilder.RequestFactory f72917c;

        public JsonIotRequestBuilder d() {
            return new JsonIotRequestBuilder(this);
        }

        public Builder e(j jVar) {
            this.f72915a = jVar;
            return this;
        }
    }

    protected JsonIotRequestBuilder(Builder<?> builder) {
        this.f72906a = ((Builder) builder).f72915a;
        this.f72907b = ((Builder) builder).f72916b;
        this.f72908c = ((Builder) builder).f72917c;
        JsonIotRequestExtractor jsonIotRequestExtractor = new JsonIotRequestExtractor(((Builder) builder).f72915a);
        this.f72909d = jsonIotRequestExtractor.getIotContext();
        this.f72911f = jsonIotRequestExtractor.getUserContext();
        this.f72910e = jsonIotRequestExtractor.getDeviceContext();
        this.f72912g = jsonIotRequestExtractor.getAdminContext();
        this.f72913h = jsonIotRequestExtractor.getActorContext();
        this.f72914i = jsonIotRequestExtractor.getTestContext();
        if (this.f72908c != null) {
            this.f72908c = ((Builder) builder).f72917c;
            return;
        }
        String module = getModule();
        if (!Utils.h0(module)) {
            this.f72908c = RequestFactory.a(module);
            return;
        }
        String str = "Unable to resolve module for request. Method: " + getMethod();
        DeviceContext deviceContext = getDeviceContext();
        if (deviceContext != null) {
            str = str + ", DeviceModel: " + IOTUtils.o(deviceContext) + ", DeviceId: " + deviceContext.getDeviceId() + ", DeviceType: " + deviceContext.getDeviceType();
        }
        throw new InvalidRequestException(str);
    }

    private IOTRequest b() {
        return IOTRequest.builder().requestId(getRequestId()).correlationId(getCorrelationId()).module(getModule()).method(getMethod()).iotContext(getIOTContext()).version(getVersion()).source(getSource()).sourceRegion(getSourceRegion()).connectionId(getConnectionId()).options(d()).testContext(f()).skipRedirection(getSkipRedirection()).build();
    }

    public static Builder c() {
        return new Builder();
    }

    private RequestOptions d() {
        j jVar = this.f72906a;
        if (jVar == null || !jVar.v("options")) {
            return null;
        }
        return (RequestOptions) Utils.B(this.f72906a.u("options"), RequestOptions.class);
    }

    private TestContext f() {
        j jVar = this.f72914i;
        if (jVar == null) {
            return null;
        }
        return (TestContext) Utils.B(jVar, TestContext.class);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IOTRequest build() {
        IOTRequest iOTRequestB = b();
        iOTRequestB.setData(getRequest());
        return iOTRequestB;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public List<IOTRequest> buildAll() {
        ArrayList arrayList = new ArrayList();
        if (isRequestArray()) {
            IOTRequest iOTRequestB = b();
            Iterator<Request> it = getRequests().iterator();
            while (it.hasNext()) {
                arrayList.add(iOTRequestB.clone(it.next()));
            }
        } else {
            arrayList.add(build());
        }
        return arrayList;
    }

    protected Map<String, String[]> e() {
        return new HashMap();
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public Long getAccountId() {
        return Utils.V(this.f72911f, "accountId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAccountToken() {
        return Utils.W(this.f72911f, "accountToken");
    }

    public ActorContext getActorContext() {
        j jVar = this.f72913h;
        ActorContext actorContext = jVar != null ? (ActorContext) Utils.C(jVar.toString(), ActorContext.class) : null;
        String shardId = getShardId();
        String entityId = getEntityId();
        if (!Utils.h0(shardId) || !Utils.h0(entityId)) {
            if (actorContext == null) {
                actorContext = new ActorContext();
            }
            actorContext.setEntityId(entityId);
            actorContext.setShardId(shardId);
        }
        return actorContext;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminClientId() {
        return Utils.W(this.f72912g, "clientId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminClientSecret() {
        return Utils.W(this.f72912g, "clientSecret");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public UserContext getAdminContext() {
        j jVar = this.f72912g;
        UserContextImpl userContextImpl = jVar != null ? (UserContextImpl) Utils.C(jVar.toString(), UserContextImpl.class) : null;
        String adminEmail = getAdminEmail();
        String adminToken = getAdminToken();
        String str = (AuthenticationUtils.isAdminIotToken(adminToken) || AuthenticationUtils.isAdminJwtToken(adminToken)) ? adminToken : null;
        String adminClientId = getAdminClientId();
        String adminClientSecret = getAdminClientSecret();
        String adminTerminalId = getAdminTerminalId();
        String adminTimezoneId = getAdminTimezoneId();
        String adminPassword = getAdminPassword();
        if (!Utils.h0(adminEmail) || !Utils.h0(adminPassword) || !Utils.h0(adminTerminalId) || !Utils.h0(str) || !Utils.h0(adminClientId) || !Utils.h0(adminClientSecret)) {
            if (userContextImpl == null) {
                userContextImpl = new UserContextImpl();
            }
            userContextImpl.setEmail(adminEmail);
            userContextImpl.setPassword(adminPassword);
            userContextImpl.setAccountToken(str);
            userContextImpl.setClientId(adminClientId);
            userContextImpl.setClientSecret(adminClientSecret);
            userContextImpl.setTerminalId(adminTerminalId);
            userContextImpl.setTimezoneId(adminTimezoneId);
        }
        return userContextImpl;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminEmail() {
        return Utils.W(this.f72912g, "email");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminPassword() {
        return Utils.W(this.f72912g, "password");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminTerminalId() {
        return Utils.W(this.f72912g, "terminalId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminTimezoneId() {
        return Utils.W(this.f72912g, LocalDBLocation.TIMEZONEID);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAdminToken() {
        return Utils.W(this.f72912g, "accountToken");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getAppServerUrl() {
        return Utils.W(this.f72910e, Device.APP_SERVER_URL);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getClientId() {
        return Utils.W(this.f72911f, "clientId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getClientSecret() {
        return Utils.W(this.f72911f, "clientSecret");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getConnectionId() {
        return Utils.W(this.f72906a, "connectionId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getCorrelationId() {
        return Utils.W(this.f72906a, "correlationId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getDeviceCategory() {
        return Utils.W(this.f72910e, "deviceCategory");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public DeviceContext getDeviceContext() {
        j jVar;
        j jVar2 = this.f72910e;
        DeviceContextImpl deviceContextImpl = jVar2 != null ? (DeviceContextImpl) Utils.C(jVar2.toString(), DeviceContextImpl.class) : null;
        String deviceId = getDeviceId();
        String model = getModel();
        String deviceModel = getDeviceModel();
        String deviceType = getDeviceType();
        String appServerUrl = getAppServerUrl();
        String deviceToken = getDeviceToken();
        String hardwareVersion = getHardwareVersion();
        String deviceCategory = getDeviceCategory();
        DeviceCategory deviceCategoryFromValue = !Utils.h0(deviceCategory) ? DeviceCategory.fromValue(deviceCategory) : null;
        if (!Utils.h0(deviceId) || !Utils.h0(model) || !Utils.h0(deviceType) || !Utils.h0(appServerUrl) || !Utils.h0(deviceToken) || !Utils.h0(deviceModel) || deviceCategoryFromValue != null) {
            if (deviceContextImpl == null) {
                deviceContextImpl = new DeviceContextImpl();
            }
            deviceContextImpl.setDeviceId(deviceId).setModel(model).setDeviceType(deviceType).setAppServerUrl(appServerUrl).setDeviceModel(deviceModel).setDeviceToken(deviceToken).setDeviceCategory(deviceCategoryFromValue).setHardwareVersion(hardwareVersion);
            if (!Utils.h0(deviceContextImpl.getDeviceModel()) && Utils.h0(deviceContextImpl.getModel())) {
                String strA = DiscoveryUtils.a(deviceContextImpl.getDeviceModel(), deviceContextImpl.getHardwareVersion());
                deviceContextImpl.setModel(strA);
                j jVar3 = this.f72910e;
                if (jVar3 != null) {
                    jVar3.r("model", strA);
                }
            }
            if (Utils.k0(deviceCategory) && (jVar = this.f72910e) != null && !jVar.v("deviceCategory")) {
                this.f72910e.r("deviceCategory", deviceCategory);
            }
            String parentDeviceId = getParentDeviceId();
            String parentDeviceModel = getParentDeviceModel();
            String parentDeviceType = getParentDeviceType();
            String parentAppServerUrl = getParentAppServerUrl();
            String parentDeviceToken = getParentDeviceToken();
            String parentDeviceCategory = getParentDeviceCategory();
            DeviceCategory deviceCategoryFromValue2 = Utils.h0(parentDeviceCategory) ? null : DeviceCategory.fromValue(parentDeviceCategory);
            if (!Utils.h0(parentDeviceId) || !Utils.h0(parentDeviceModel) || !Utils.h0(parentDeviceType) || !Utils.h0(parentAppServerUrl) || !Utils.h0(parentDeviceToken)) {
                DeviceContextImpl parentDeviceContext = deviceContextImpl.getParentDeviceContext();
                if (parentDeviceContext == null) {
                    parentDeviceContext = new DeviceContextImpl();
                    deviceContextImpl.setParentDeviceContext(parentDeviceContext);
                }
                parentDeviceContext.setDeviceId(parentDeviceId).setDeviceModel(parentDeviceModel).setDeviceType(parentDeviceType).setAppServerUrl(parentAppServerUrl).setDeviceCategory(deviceCategoryFromValue2).setDeviceToken(parentDeviceToken);
                deviceContextImpl.setParentDeviceContext(parentDeviceContext);
            }
        }
        return deviceContextImpl;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getDeviceId() {
        return Utils.z0(Utils.W(this.f72910e, "deviceId"));
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getDeviceModel() {
        return Utils.W(this.f72910e, Device.DEVICE_MODEL);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getDeviceToken() {
        return Utils.W(this.f72910e, "deviceToken");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getDeviceType() {
        return Utils.W(this.f72910e, "deviceType");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getEmail() {
        return Utils.W(this.f72911f, "email");
    }

    public String getEntityId() {
        return Utils.W(this.f72913h, "entityId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getHardwareVersion() {
        return Utils.W(this.f72910e, Device.HARDWARE_VERSION);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public IOTContext getIOTContext() {
        DeviceContext deviceContext = getDeviceContext();
        UserContext userContext = getUserContext();
        UserContext adminContext = getAdminContext();
        ActorContext actorContext = getActorContext();
        if (deviceContext == null && userContext == null && adminContext == null && actorContext == null) {
            return null;
        }
        return new IOTContextImpl(userContext, deviceContext, actorContext, adminContext);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getMethod() {
        return Utils.W(this.f72906a, FirebaseAnalytics.Param.METHOD);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getModel() {
        return Utils.W(this.f72910e, "model");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getModule() {
        if (!Utils.h0(this.f72907b)) {
            return this.f72907b;
        }
        String strW = Utils.W(this.f72906a, "module");
        if (!Utils.h0(strW)) {
            return strW;
        }
        RequestBuilder.RequestFactory requestFactory = this.f72908c;
        if (requestFactory != null) {
            return requestFactory.getModule();
        }
        String deviceType = getDeviceType();
        String deviceModel = getDeviceModel();
        String model = getModel();
        if (Utils.a(deviceType, deviceModel, model)) {
            return null;
        }
        try {
            DeviceFactoryProvider deviceFactoryProvider = RequestFactory.getDeviceFactoryProvider();
            if (deviceFactoryProvider != null) {
                String hardwareVersion = getHardwareVersion();
                if (!Utils.h0(deviceModel) && Utils.h0(model)) {
                    model = DiscoveryUtils.a(deviceModel, hardwareVersion);
                }
                return deviceFactoryProvider.a(deviceType, model);
            }
            if (Utils.h0(deviceModel)) {
                deviceModel = model;
            }
            f72905j.z("DeviceFactoryProvider not configured. Unable to identify module for : Model: " + deviceModel + ", DeviceType: " + deviceType);
            return null;
        } catch (Exception e11) {
            f72905j.c(getRequestId(), Utils.A(e11), e11);
            return null;
        }
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentAppServerUrl() {
        j jVar = this.f72910e;
        if (jVar == null || !jVar.v("parentDeviceContext")) {
            return null;
        }
        return Utils.W(this.f72910e.u("parentDeviceContext"), Device.APP_SERVER_URL);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentDeviceCategory() {
        j jVar = this.f72910e;
        if (jVar == null || !jVar.v("parentDeviceContext")) {
            return null;
        }
        return Utils.W(this.f72910e.u("parentDeviceContext"), "deviceCategory");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentDeviceId() {
        j jVar = this.f72910e;
        if (jVar == null || !jVar.v("parentDeviceContext")) {
            return null;
        }
        return Utils.z0(Utils.W(this.f72910e.u("parentDeviceContext"), "deviceId"));
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentDeviceModel() {
        j jVar = this.f72910e;
        if (jVar == null || !jVar.v("parentDeviceContext")) {
            return null;
        }
        return Utils.W(this.f72910e.u("parentDeviceContext"), Device.DEVICE_MODEL);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentDeviceToken() {
        j jVar = this.f72910e;
        if (jVar != null && jVar.v("parentDeviceContext")) {
            return Utils.W(this.f72910e.u("parentDeviceContext"), "deviceToken");
        }
        return null;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getParentDeviceType() {
        j jVar = this.f72910e;
        if (jVar == null || !jVar.v("parentDeviceContext")) {
            return null;
        }
        return Utils.W(this.f72910e.u("parentDeviceContext"), "deviceType");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getPassword() {
        return Utils.W(this.f72911f, "password");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public Request getRequest() {
        j jVar = this.f72906a;
        String string = jVar != null ? jVar.toString() : null;
        RequestBuilder.RequestFactory requestFactory = this.f72908c;
        if (requestFactory == null) {
            return null;
        }
        return requestFactory.build(e(), string);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getRequestId() {
        return Utils.W(this.f72906a, "requestId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public List<Request> getRequests() {
        e eVarT;
        if (this.f72908c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        j jVar = this.f72906a;
        if (jVar == null || (eVarT = jVar.t("data")) == null) {
            return arrayList;
        }
        j jVarS0 = Utils.s0(this.f72906a.toString());
        jVarS0.o("iotContext", Utils.s0(Utils.A0(getIOTContext())));
        jVarS0.y("data");
        for (int i11 = 0; i11 < eVarT.size(); i11++) {
            jVarS0.o("data", eVarT.s(i11).f());
            arrayList.add(this.f72908c.build(e(), jVarS0.toString()));
        }
        return arrayList;
    }

    public String getShardId() {
        return Utils.W(this.f72913h, "shardId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public Boolean getSkipRedirection() {
        return Utils.R(this.f72906a, "skipRedirection");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getSource() {
        return Utils.W(this.f72906a, "source");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getSourceRegion() {
        return Utils.W(this.f72906a, "sourceRegion");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getTerminalId() {
        return Utils.W(this.f72911f, "terminalId");
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public String getTimezoneId() {
        return Utils.W(this.f72911f, LocalDBLocation.TIMEZONEID);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public UserContext getUserContext() {
        j jVar = this.f72911f;
        UserContextImpl userContextImpl = jVar != null ? (UserContextImpl) Utils.C(jVar.toString(), UserContextImpl.class) : null;
        String email = getEmail();
        Long accountId = getAccountId();
        String accountToken = getAccountToken();
        String str = AuthenticationUtils.isAdminToken(accountToken) ? null : accountToken;
        String clientId = getClientId();
        String clientSecret = getClientSecret();
        String terminalId = getTerminalId();
        String timezoneId = getTimezoneId();
        String password = getPassword();
        if (accountId != null || !Utils.h0(terminalId) || !Utils.h0(str) || !Utils.h0(clientId) || !Utils.h0(clientSecret) || !Utils.h0(email) || !Utils.h0(password)) {
            if (userContextImpl == null) {
                userContextImpl = new UserContextImpl();
            }
            userContextImpl.setEmail(email);
            userContextImpl.setAccountId(accountId);
            userContextImpl.setPassword(password);
            userContextImpl.setAccountToken(str);
            userContextImpl.setClientId(clientId);
            userContextImpl.setClientSecret(clientSecret);
            userContextImpl.setTerminalId(terminalId);
            userContextImpl.setTimezoneId(timezoneId);
        }
        return userContextImpl;
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public Integer getVersion() {
        return Utils.U(this.f72906a, LocalDBAbstractLightingEffect.VERSION);
    }

    @Override // com.tplinkra.iot.RequestBuilder
    public boolean isRequestArray() {
        j jVar = this.f72906a;
        return jVar != null && jVar.v("data") && this.f72906a.s("data").k();
    }
}
