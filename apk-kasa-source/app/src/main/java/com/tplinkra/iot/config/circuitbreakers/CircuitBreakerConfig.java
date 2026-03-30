package com.tplinkra.iot.config.circuitbreakers;

import java.util.Set;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class CircuitBreakerConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f72825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f72826b;

    @Element(name = "EventCountCircuitBreaker", required = false)
    private EventCountCircuitBreakerConfig eventCountCircuitBreaker;

    @Element(name = "HttpStatusCodes", required = false)
    private String httpStatusCodes;

    @Element(name = "IotErrorCodes", required = false)
    private String iotErrorCodes;

    public boolean a(String str) {
        Set<String> set = this.f72826b;
        if (set == null || set.size() == 0) {
            return false;
        }
        return this.f72826b.contains(str);
    }

    public boolean b(String str) {
        Set<String> set = this.f72825a;
        if (set == null || set.size() == 0) {
            return false;
        }
        return this.f72825a.contains(str);
    }

    public EventCountCircuitBreakerConfig getEventCountCircuitBreaker() {
        return this.eventCountCircuitBreaker;
    }

    public String getHttpStatusCodes() {
        return this.httpStatusCodes;
    }

    public String getIotErrorCodes() {
        return this.iotErrorCodes;
    }

    public void setEventCountCircuitBreaker(EventCountCircuitBreakerConfig eventCountCircuitBreakerConfig) {
        this.eventCountCircuitBreaker = eventCountCircuitBreakerConfig;
    }

    public void setHttpStatusCodes(String str) {
        this.httpStatusCodes = str;
    }

    public void setIotErrorCodes(String str) {
        this.iotErrorCodes = str;
    }
}
