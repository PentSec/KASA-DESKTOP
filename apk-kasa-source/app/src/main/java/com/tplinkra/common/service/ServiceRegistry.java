package com.tplinkra.common.service;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.ConsoleLogger;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.threadpools.ExecutorFactoryStats;
import com.tplinkra.iot.ErrorConstants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class ServiceRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ConsoleLogger f72449a = ConsoleLogger.c("ServiceRegistry");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<WeightedService> f72450b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static List<WeightedService> f72451c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, Service> f72452d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicInteger f72453e = new AtomicInteger(0);

    public static final class AtEndServiceSorter implements Comparator<WeightedService> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeightedService weightedService, WeightedService weightedService2) {
            return weightedService.a() - weightedService2.a();
        }
    }

    public static final class AtStartServiceSorter implements Comparator<WeightedService> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeightedService weightedService, WeightedService weightedService2) {
            return weightedService2.a() - weightedService.a();
        }
    }

    private static String a(Service service) {
        return service.getClass().getCanonicalName() + SSLClient.COLON + service.hashCode();
    }

    public static void b(Service service) {
        String strA = a(service);
        f72449a.f("Registering service: " + strA);
        if (f72452d.get(strA) != null) {
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_INITIALIZATION_FAILED), "Service already registered.");
        }
        f72452d.put(strA, service);
    }

    public static ExecutorFactoryStats getThreadPoolStats() {
        return ExecutorFactory.getStats();
    }
}
