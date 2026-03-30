package com.tplinkra.iotclient;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotdomain.KasaCloudDomainLogUtils;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes7.dex */
public class Invoker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AbstractIOTCloudClient f73013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTRequest f73014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InvocationUrlBuilder f73015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IotHttpClient f73016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f73017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f73018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f73019g;

    public static final class InvokerBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AbstractIOTCloudClient f73020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IOTRequest f73021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private InvocationUrlBuilder f73022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private IotHttpClient f73023d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f73024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f73025f;

        public Invoker a() {
            if (this.f73022c == null) {
                this.f73022c = new InvocationUrlBuilder();
            }
            if (this.f73023d == null) {
                IotHttpClient iotHttpClient = new IotHttpClient();
                this.f73023d = iotHttpClient;
                iotHttpClient.b(this.f73020a);
            }
            Invoker invoker = new Invoker();
            invoker.f73015c = this.f73022c;
            invoker.f73016d = this.f73023d;
            invoker.f73013a = this.f73020a;
            invoker.f73017e = this.f73024e;
            invoker.f73014b = this.f73021b;
            invoker.f73018f = this.f73025f;
            return invoker;
        }

        public InvokerBuilder b(AbstractIOTCloudClient abstractIOTCloudClient) {
            this.f73020a = abstractIOTCloudClient;
            return this;
        }

        private InvokerBuilder() {
        }
    }

    private String h() {
        String endpointUrl;
        String strP;
        if (this.f73013a.isMock()) {
            endpointUrl = this.f73013a.getEndpointUrl();
        } else {
            String endpointUrl2 = this.f73013a.getEndpointUrl();
            if (endpointUrl2.endsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
                endpointUrl = endpointUrl2 + this.f73014b.getMethod();
            } else {
                endpointUrl = endpointUrl2 + MqttTopic.TOPIC_LEVEL_SEPARATOR + this.f73014b.getMethod();
            }
        }
        KasaCloudDomainLogUtils.b("  Invoker", "final serviceUrl = " + endpointUrl);
        k();
        String strE = IOTUtils.E(this.f73014b);
        if (this.f73019g) {
            strP = this.f73013a.getDefaultClientId();
        } else {
            strP = IOTUtils.p(this.f73014b);
            if (Utils.h0(strP)) {
                strP = this.f73013a.getDefaultClientId();
            }
        }
        return this.f73015c.g(endpointUrl).d(strP).i(strE).f(this.f73014b.getRequestId()).c();
    }

    public static InvokerBuilder i() {
        return new InvokerBuilder();
    }

    private void j() {
        this.f73016d.p(h());
        this.f73016d.n(RequestFactory.c(this.f73013a.getModule(), this.f73014b.getMethod()));
        this.f73016d.k(this.f73013a.getDefaultReadTimeout());
        n();
        if (Utils.O(this.f73013a.getEnableBasicAuthentication(), false)) {
            g();
        }
    }

    private void n() {
        if (Utils.k0(this.f73014b.getSource())) {
            return;
        }
        String defaultClientId = this.f73013a.getDefaultClientId();
        if (Utils.h0(defaultClientId)) {
            return;
        }
        this.f73014b.setSource(defaultClientId);
    }

    public Invoker g() {
        String defaultClientId = this.f73013a.getDefaultClientId();
        String defaultClientSecret = this.f73013a.getDefaultClientSecret();
        if (!Utils.h0(defaultClientId) && !Utils.h0(defaultClientSecret)) {
            this.f73016d.a(defaultClientId, defaultClientSecret);
            this.f73017e = true;
            this.f73019g = true;
        }
        return this;
    }

    public IOTResponse get() {
        j();
        return this.f73016d.get();
    }

    public Invoker k() {
        IOTRequest iOTRequest = this.f73014b;
        if (iOTRequest == null || this.f73017e) {
            return this;
        }
        this.f73015c.a(IOTUtils.h(iOTRequest));
        this.f73017e = true;
        return this;
    }

    public IOTResponse l() {
        j();
        return this.f73016d.f();
    }

    public Invoker m(IOTRequest iOTRequest) {
        if (!this.f73013a.skipModuleInRequest() && iOTRequest != null && Utils.h0(iOTRequest.getModule())) {
            iOTRequest.setModule(this.f73013a.getModule());
        }
        this.f73014b = iOTRequest;
        this.f73016d.l(iOTRequest);
        return this;
    }

    private Invoker() {
    }
}
