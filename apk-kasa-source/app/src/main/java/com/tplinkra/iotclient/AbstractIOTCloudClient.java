package com.tplinkra.iotclient;

import android.util.Pair;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.config.circuitbreakers.EventCountCircuitBreakerConfig;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotdomain.KasaCloudDomainLogUtils;
import com.tplinkra.iotdomain.KasaCloudDomainRegistry;
import com.tplinkra.network.response.ResponseHandler;
import df0.g;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.concurrent.b;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractIOTCloudClient extends Base implements CloudClient {
    private static final String EXECUTOR_KEY = "iotcloud.abstract-iot-cloud-client";
    private static final ConsoleLogger console = ConsoleLogger.c("CloudClient");
    private static final SDKLogger logger = SDKLogger.v(AbstractIOTCloudClient.class);
    private Boolean enableBasicAuthentication;
    private EndpointConfig endpoint;
    private b eventCountCircuitBreaker;
    private Boolean skipAuthorization;

    class a implements g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f72985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f72986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f72987c;

        a(String str, String str2, String str3) {
            this.f72985a = str;
            this.f72986b = str2;
            this.f72987c = str3;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            KasaCloudDomainLogUtils.b(SSLClient.WHITE_SPACE, "refreshIsolationDomainUrl: " + bool + "   url: " + this.f72985a);
            if (bool.booleanValue()) {
                AbstractIOTCloudClient.this.updateServerURLByCache(this.f72986b, this.f72987c);
            }
        }
    }

    public AbstractIOTCloudClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker);
        IOTUtils.b(endpointConfig, Device.ENDPOINT);
        this.endpoint = endpointConfig;
        checkAndInitializeCircuitBreaker();
    }

    private void checkAndInitializeCircuitBreaker() {
        EndpointConfig endpointConfig = this.endpoint;
        if (endpointConfig == null || endpointConfig.getCircuitBreaker() == null || this.endpoint.getCircuitBreaker().getEventCountCircuitBreaker() == null) {
            return;
        }
        EventCountCircuitBreakerConfig eventCountCircuitBreaker = this.endpoint.getCircuitBreaker().getEventCountCircuitBreaker();
        boolean z11 = true;
        if (eventCountCircuitBreaker.getOpeningInterval() != null && eventCountCircuitBreaker.getOpeningThreshold() != null && !Utils.h0(eventCountCircuitBreaker.getOpeningUnit()) && eventCountCircuitBreaker.getClosingInterval() != null && eventCountCircuitBreaker.getClosingThreshold() != null && !Utils.h0(eventCountCircuitBreaker.getClosingUnit())) {
            this.eventCountCircuitBreaker = new b(eventCountCircuitBreaker.getOpeningThreshold().intValue(), eventCountCircuitBreaker.getOpeningInterval().longValue(), TimeUnit.valueOf(eventCountCircuitBreaker.getOpeningUnit()), eventCountCircuitBreaker.getClosingThreshold().intValue(), eventCountCircuitBreaker.getClosingInterval().longValue(), TimeUnit.valueOf(eventCountCircuitBreaker.getClosingUnit()));
        } else if (eventCountCircuitBreaker.getOpeningThreshold() != null && eventCountCircuitBreaker.getCheckInterval() != null && !Utils.h0(eventCountCircuitBreaker.getCheckUnit()) && eventCountCircuitBreaker.getClosingThreshold() != null) {
            this.eventCountCircuitBreaker = new b(eventCountCircuitBreaker.getOpeningThreshold().intValue(), eventCountCircuitBreaker.getCheckInterval().longValue(), TimeUnit.valueOf(eventCountCircuitBreaker.getCheckUnit()), eventCountCircuitBreaker.getClosingThreshold().intValue());
        } else if (eventCountCircuitBreaker.getThreshold() == null || eventCountCircuitBreaker.getCheckInterval() == null || Utils.h0(eventCountCircuitBreaker.getCheckUnit())) {
            z11 = false;
        } else {
            this.eventCountCircuitBreaker = new b(eventCountCircuitBreaker.getThreshold().intValue(), eventCountCircuitBreaker.getCheckInterval().longValue(), TimeUnit.valueOf(eventCountCircuitBreaker.getCheckUnit()));
        }
        if (z11) {
            console.f("CircuitBreaker> Module: " + getModule() + ", CloudClient: " + getClass().getCanonicalName());
        }
    }

    private String getCachedUrl(String str) {
        Map<String, Pair<String, Long>> mapA;
        Pair<String, Long> pair;
        if (TextUtils.a(str) || u10.a.g() == null || (mapA = u10.a.g().a()) == null || !mapA.containsKey(str) || (pair = mapA.get(str)) == null) {
            return "";
        }
        String str2 = (String) pair.first;
        Object obj = pair.second;
        return (TextUtils.a(str2) || System.currentTimeMillis() >= (obj == null ? 0L : ((Long) obj).longValue())) ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getEndpointUrl$0(String str, Throwable th2) throws Exception {
        KasaCloudDomainLogUtils.b("", "refreshIsolationDomainUrl error: " + th2.toString() + "   url: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String updateServerURLByCache(String str, String str2) {
        return getCachedUrl(str2);
    }

    public b getCircuitBreaker() {
        return this.eventCountCircuitBreaker;
    }

    public String getDefaultClientId() {
        if (this.endpoint.getBasicAuthentication() == null) {
            return null;
        }
        return this.endpoint.getBasicAuthentication().getUsername();
    }

    public String getDefaultClientSecret() {
        if (this.endpoint.getBasicAuthentication() == null) {
            return null;
        }
        return this.endpoint.getBasicAuthentication().getPassword();
    }

    public int getDefaultReadTimeout() {
        return Utils.J(this.endpoint.getReadTimeout(), 15000);
    }

    public Boolean getEnableBasicAuthentication() {
        return this.enableBasicAuthentication;
    }

    public EndpointConfig getEndpoint() {
        return this.endpoint;
    }

    protected String getEndpointUrl() {
        if (isMock()) {
            return this.endpoint.getEndpoint();
        }
        final String url = getUrl();
        if ((!Utils.h0(url) && url.startsWith(SSLClient.HTTP_PREFIX)) || url.startsWith(SSLClient.HTTPS_PREFIX)) {
            return url;
        }
        String endpoint = this.endpoint.getEndpoint();
        if (!KasaCloudDomainRegistry.c(endpoint)) {
            return this.endpoint.getEndpoint() + url;
        }
        String strA = KasaCloudDomainRegistry.a(endpoint);
        String cachedUrl = getCachedUrl(strA);
        if (!TextUtils.a(cachedUrl)) {
            KasaCloudDomainLogUtils.b("getEndpointUrl", "CachedUrl: " + cachedUrl + "   url: " + url);
            return cachedUrl + url;
        }
        KasaCloudDomainLogUtils.b(SSLClient.WHITE_SPACE, "start refreshIsolationDomainUrl: ....url: " + url);
        ((PartitionIsolationGetManager) s7.b.a(u10.a.g(), PartitionIsolationGetManager.class)).b(strA).G(new a(url, cachedUrl, strA)).E(new g() { // from class: com.tplinkra.iotclient.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                AbstractIOTCloudClient.lambda$getEndpointUrl$0(url, (Throwable) obj);
            }
        }).L0();
        KasaCloudDomainLogUtils.b(SSLClient.WHITE_SPACE, "after refreshIsolationDomainUrl: " + cachedUrl + "   url: " + url);
        if (TextUtils.a(cachedUrl)) {
            return this.endpoint.getEndpoint() + url;
        }
        return cachedUrl + url;
    }

    protected long getMaxResponseTime() {
        if (isMock()) {
            return Utils.L(this.endpoint.getMaxResponseTimeMs(), 0L);
        }
        return 0L;
    }

    protected long getMinResponseTime() {
        if (isMock()) {
            return Utils.L(this.endpoint.getMinResponseTimeMs(), 0L);
        }
        return 0L;
    }

    public Boolean getSkipAuthorization() {
        return this.skipAuthorization;
    }

    protected abstract String getUrl();

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        iOTRequest.setResponseHandler(responseHandler);
        ExecutorFactory.f(EXECUTOR_KEY).submit(new IOTCloudCommand(this, iOTRequest));
    }

    public Invoker invoker() {
        return Invoker.i().b(this).a();
    }

    protected boolean isMock() {
        EndpointConfig endpointConfig = this.endpoint;
        if (endpointConfig == null) {
            return false;
        }
        return Utils.O(endpointConfig.getMock(), false);
    }

    @Override // com.tplinkra.iotclient.CloudClient
    public void setEnableBasicAuthentication(boolean z11) {
        this.enableBasicAuthentication = Boolean.valueOf(z11);
    }

    public void setSkipAuthorization(Boolean bool) {
        this.skipAuthorization = bool;
    }

    @Override // com.tplinkra.iot.Base
    public void shutdown() {
        ExecutorFactory.j(EXECUTOR_KEY);
    }

    public boolean skipModuleInRequest() {
        return false;
    }

    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler, ExecutorService executorService) {
        iOTRequest.setResponseHandler(responseHandler);
        executorService.submit(new IOTCloudCommand(this, iOTRequest));
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        return Invoker.i().b(this).a().m(iOTRequest).l();
    }
}
