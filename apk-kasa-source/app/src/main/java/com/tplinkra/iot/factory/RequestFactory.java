package com.tplinkra.iot.factory;

import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.iot.AbstractRequestFactory;
import com.tplinkra.iot.RequestBuilder;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class RequestFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConsoleLogger f72924a = ConsoleLogger.c("RequestFactory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, RequestBuilder.RequestFactory> f72925b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static DeviceFactoryProvider f72926c;

    public static RequestBuilder.RequestFactory a(String str) {
        return f72925b.get(str);
    }

    public static Class<? extends Request> b(String str, String str2) {
        if (a(str) == null) {
            return null;
        }
        return a(str).getRequestClass(str2);
    }

    public static Class<? extends Response> c(String str, String str2) {
        RequestBuilder.RequestFactory requestFactoryA = a(str);
        if (requestFactoryA == null) {
            return null;
        }
        return requestFactoryA.getResponseClass(str2);
    }

    public static void d(RequestBuilder.RequestFactory requestFactory) {
        e(requestFactory.getModule(), requestFactory);
    }

    public static void e(String str, RequestBuilder.RequestFactory requestFactory) {
        Map<String, RequestBuilder.RequestFactory> map = f72925b;
        RequestBuilder.RequestFactory requestFactory2 = map.get(str);
        if (requestFactory2 == null) {
            f72924a.f("Registering RequestFactory: Module: " + str + ", Class: " + requestFactory.getClass().getCanonicalName());
            map.put(str, requestFactory);
            return;
        }
        f72924a.f("Extending Existing RequestFactory: Module: " + requestFactory2.getModule() + ", Class: " + requestFactory2.getClass().getCanonicalName() + " using: " + requestFactory.getClass().getCanonicalName());
        if ((requestFactory2 instanceof AbstractRequestFactory) && (requestFactory instanceof AbstractRequestFactory)) {
            ((AbstractRequestFactory) requestFactory2).extend((AbstractRequestFactory) requestFactory);
        }
    }

    public static DeviceFactoryProvider getDeviceFactoryProvider() {
        return f72926c;
    }

    public static void setDeviceFactoryProvider(DeviceFactoryProvider deviceFactoryProvider) {
        if (f72926c != null) {
            return;
        }
        f72926c = deviceFactoryProvider;
    }
}
