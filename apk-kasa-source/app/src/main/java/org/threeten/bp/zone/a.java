package org.threeten.bp.zone;

import java.util.HashSet;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import vk0.d;

/* JADX INFO: compiled from: ZoneRulesProvider.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CopyOnWriteArrayList<a> f86064a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<String, a> f86065b = new ConcurrentHashMap(512, 0.75f, 2);

    static {
        Iterator it = ServiceLoader.load(a.class, a.class.getClassLoader()).iterator();
        while (it.hasNext()) {
            try {
                f((a) it.next());
            } catch (ServiceConfigurationError e11) {
                if (!(e11.getCause() instanceof SecurityException)) {
                    throw e11;
                }
            }
        }
    }

    protected a() {
    }

    public static Set<String> a() {
        return new HashSet(f86065b.keySet());
    }

    private static a b(String str) {
        ConcurrentMap<String, a> concurrentMap = f86065b;
        a aVar = concurrentMap.get(str);
        if (aVar != null) {
            return aVar;
        }
        if (concurrentMap.isEmpty()) {
            throw new ZoneRulesException("No time-zone data files registered");
        }
        throw new ZoneRulesException("Unknown time-zone ID: " + str);
    }

    public static ZoneRules c(String str, boolean z11) {
        d.h(str, "zoneId");
        return b(str).d(str, z11);
    }

    private static void f(a aVar) {
        for (String str : aVar.e()) {
            d.h(str, "zoneId");
            if (f86065b.putIfAbsent(str, aVar) != null) {
                throw new ZoneRulesException("Unable to register zone as one already registered with that ID: " + str + ", currently loading from provider: " + aVar);
            }
        }
    }

    protected abstract ZoneRules d(String str, boolean z11);

    protected abstract Set<String> e();
}
