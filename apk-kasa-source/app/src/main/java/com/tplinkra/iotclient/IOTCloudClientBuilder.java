package com.tplinkra.iotclient;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.config.IOTCloud;
import com.tplinkra.iot.config.providers.EnvironmentConfigProvider;
import com.tplinkra.iot.exceptions.ConfigurationException;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.CloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class IOTCloudClientBuilder<T extends CloudClient> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Class<T> f72998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MessageBroker f72999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EnvironmentConfigProvider f73000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private EndpointConfig f73001f;

    public static final class Builder<T extends CloudClient> {
        private Builder() {
        }
    }

    public IOTCloudClientBuilder<T> a() {
        IOTCloud iotCloud;
        if (this.f73000e == null || "default".equalsIgnoreCase(this.f72997b)) {
            iotCloud = Configuration.getConfig().getIot().getIotCloud();
            if (iotCloud == null) {
                throw new ConfigurationException("SDKConfig > IOT > IOTCloud config is required in sdk-config.xml");
            }
        } else {
            iotCloud = this.f73000e.a(this.f72997b);
            if (iotCloud == null) {
                throw new GeneralException("IOTCloud config not found for environment: " + this.f72997b);
            }
        }
        this.f73001f = iotCloud.b();
        return this;
    }

    public T getCloudClient() {
        T t11 = (T) ClientFactory.d(this.f72997b).get(this.f72996a);
        if (t11 != null) {
            return t11;
        }
        try {
            if (Utils.n0(this.f73001f)) {
                a();
            }
            EndpointConfig endpointConfigA = Configuration.getConfig().getIot().a(this.f72996a);
            if (endpointConfigA != null) {
                this.f73001f.e(endpointConfigA);
            }
            T tNewInstance = this.f72998c.getConstructor(MessageBroker.class, EndpointConfig.class).newInstance(this.f72999d, this.f73001f);
            ClientFactory.f(this.f72997b, tNewInstance);
            return tNewInstance;
        } catch (Exception e11) {
            throw new GeneralException(Utils.A(e11), e11);
        }
    }
}
