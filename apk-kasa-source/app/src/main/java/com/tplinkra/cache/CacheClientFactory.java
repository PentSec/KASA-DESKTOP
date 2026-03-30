package com.tplinkra.cache;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.CacheConfig;
import com.tplinkra.iot.config.CacheProviderConfig;
import com.tplinkra.iot.config.CacheProvidersConfig;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.util.IOTUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class CacheClientFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72130a = SDKLogger.v(CacheClientFactory.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, CacheProvider> f72131b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f72132c = false;

    public static class CacheClients {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, CacheClient> f72133a;

        public CacheClients(Map<String, CacheClient> map) {
            this.f72133a = map;
        }

        public CacheClient getMemcached() {
            for (String str : this.f72133a.keySet()) {
                str.hashCode();
                if (str.equals("memcached-local") || str.equals("memcached-aws")) {
                    return this.f72133a.get(str);
                }
                if (str.startsWith("memcached-")) {
                    return this.f72133a.get(str);
                }
            }
            throw new GeneralException("Memcached Cache Client not found");
        }

        public CacheClient getRedis() {
            for (String str : this.f72133a.keySet()) {
                str.hashCode();
                if (str.equals("redis-local") || str.equals("redis-aws")) {
                    return this.f72133a.get(str);
                }
                if (str.startsWith("redis-")) {
                    return this.f72133a.get(str);
                }
            }
            throw new GeneralException("Redis Cache Client not found");
        }
    }

    public static CacheClients a(CacheConfig cacheConfig) {
        if (!f72132c) {
            b();
        }
        IOTUtils.b(cacheConfig, "CacheConfig");
        IOTUtils.b(cacheConfig.getNamespace(), "CacheConfig.Namespace");
        IOTUtils.b(cacheConfig.getProviders(), "CacheConfig.Providers");
        Set<String> setA = cacheConfig.a();
        IOTUtils.b(setA, "Unable to parse CacheConfig.Providers");
        HashMap map = new HashMap();
        for (String str : setA) {
            c(str);
            CacheProvider cacheProvider = f72131b.get(str);
            if (cacheProvider == null) {
                throw new GeneralException("CacheProvider not registered for ProviderKey: " + str);
            }
            map.put(str, CacheClient.c().b(cacheConfig).c(cacheProvider.getService()).a());
        }
        return new CacheClients(map);
    }

    public static void b() {
        CacheProvidersConfig cacheProviders = Configuration.getConfig().getCacheProviders();
        IOTUtils.b(cacheProviders, "SDKConfig.CacheProviders");
        IOTUtils.b(cacheProviders.getCacheProviders(), "SDKConfig.CacheProviders.CacheProvider");
        try {
            for (CacheProviderConfig cacheProviderConfig : cacheProviders.getCacheProviders()) {
                c(cacheProviderConfig.getKey());
                IOTUtils.b(cacheProviderConfig.getImplementation(), "SDKConfig.CacheProviders.CacheProvider[" + cacheProviderConfig.getKey() + "].Implementation");
                f72131b.put(cacheProviderConfig.getKey(), (CacheProvider) Class.forName(cacheProviderConfig.getImplementation()).getConstructor(CacheProviderConfig.class).newInstance(cacheProviderConfig));
            }
            f72132c = true;
        } catch (Exception e11) {
            throw new GeneralException("Failed to initialize CacheClientFactory: " + Utils.A(e11), e11);
        }
    }

    private static void c(String str) {
        IOTUtils.b(str, "key");
        str.hashCode();
        switch (str) {
            case "memcached-local":
            case "memcached-aws":
            case "redis-local":
            case "redis-aws":
                return;
            default:
                if (str.startsWith("redis-") || str.startsWith("memcached-")) {
                    return;
                }
                throw new GeneralException("ProviderKey: " + str + " Not Supported");
        }
    }
}
