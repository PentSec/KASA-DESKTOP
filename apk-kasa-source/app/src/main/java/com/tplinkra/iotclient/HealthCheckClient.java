package com.tplinkra.iotclient;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public class HealthCheckClient extends AbstractIOTCloudClient {
    private static final String EXECUTOR_KEY = "iotcloud.health-check-client";
    private static final SDKLogger logger = SDKLogger.v(HealthCheckClient.class);

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f72992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f72993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ResponseHandler f72994c;

        a(IOTRequest iOTRequest, String str, ResponseHandler responseHandler) {
            this.f72992a = iOTRequest;
            this.f72993b = str;
            this.f72994c = responseHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                IOTRequest iOTRequest = this.f72992a;
                IOTResponse iOTResponseA = IotCloudUtils.a(iOTRequest, iOTRequest.getRequestId(), this.f72993b);
                ResponseHandler responseHandler = this.f72994c;
                if (responseHandler != null) {
                    responseHandler.handle(iOTResponseA);
                }
            } catch (Exception e11) {
                HealthCheckClient.logger.n(e11.getMessage(), e11);
            }
        }
    }

    public HealthCheckClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "healthCheck";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/healthcheck";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        ExecutorFactory.f(EXECUTOR_KEY).submit(new a(iOTRequest, new InvocationUrlBuilder().g(getEndpointUrl()).c(), responseHandler));
    }
}
