package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class GoogleConfig extends AbstractSecurityConfig {

    @Element(name = "ApiKey", required = false)
    private String apiKey;

    @Element(name = "AppIntegrationClient", required = false)
    private IntegrationClient appIntegrationClient;

    @Element(name = "EventsIntegrationClient", required = false)
    private IntegrationClient eventsIntegrationClient;

    @Element(name = "Analytics", required = false)
    private GoogleAnalyticsConfig googleAnalytics;

    @Element(name = "EventListener", required = false)
    private EventBusSubscriberConfig subscriberConfig;

    @Element(name = "WeaveIntegrationClient", required = false)
    private IntegrationClient weaveIntegrationClient;

    public String getApiKey() {
        return this.apiKey;
    }

    public IntegrationClient getAppIntegrationClient() {
        return this.appIntegrationClient;
    }

    public IntegrationClient getEventsIntegrationClient() {
        return this.eventsIntegrationClient;
    }

    public GoogleAnalyticsConfig getGoogleAnalytics() {
        return this.googleAnalytics;
    }

    public EventBusSubscriberConfig getSubscriberConfig() {
        return this.subscriberConfig;
    }

    public IntegrationClient getWeaveIntegrationClient() {
        return this.weaveIntegrationClient;
    }

    public void setApiKey(String str) {
        this.apiKey = str;
    }

    public void setAppIntegrationClient(IntegrationClient integrationClient) {
        this.appIntegrationClient = integrationClient;
    }

    public void setEventsIntegrationClient(IntegrationClient integrationClient) {
        this.eventsIntegrationClient = integrationClient;
    }

    public void setGoogleAnalytics(GoogleAnalyticsConfig googleAnalyticsConfig) {
        this.googleAnalytics = googleAnalyticsConfig;
    }

    public void setSubscriberConfig(EventBusSubscriberConfig eventBusSubscriberConfig) {
        this.subscriberConfig = eventBusSubscriberConfig;
    }

    public void setWeaveIntegrationClient(IntegrationClient integrationClient) {
        this.weaveIntegrationClient = integrationClient;
    }
}
