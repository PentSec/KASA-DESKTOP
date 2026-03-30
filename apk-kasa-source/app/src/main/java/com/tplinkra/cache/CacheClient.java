package com.tplinkra.cache;

import com.tplinkra.cache.impl.DeleteRequest;
import com.tplinkra.cache.impl.DeleteResponse;
import com.tplinkra.cache.impl.SetRequest;
import com.tplinkra.cache.impl.SetResponse;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.CacheConfig;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CacheClient {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SDKLogger f72125c = SDKLogger.v(CacheClient.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CacheConfig f72126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractCache f72127b;

    public static final class CacheClientBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CacheConfig f72128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private AbstractCache f72129b;

        public CacheClient a() {
            IOTUtils.b(this.f72128a, "cacheConfig");
            IOTUtils.b(this.f72128a.getNamespace(), "cacheConfig.namespace");
            CacheClient cacheClient = new CacheClient();
            cacheClient.f72126a = this.f72128a;
            cacheClient.f72127b = this.f72129b;
            return cacheClient;
        }

        public CacheClientBuilder b(CacheConfig cacheConfig) {
            this.f72128a = cacheConfig;
            return this;
        }

        public CacheClientBuilder c(AbstractCache abstractCache) {
            this.f72129b = abstractCache;
            return this;
        }

        private CacheClientBuilder() {
        }
    }

    public static CacheClientBuilder c() {
        return new CacheClientBuilder();
    }

    private String f(String str) {
        return this.f72126a.getNamespace() + "." + str;
    }

    public IOTResponse<DeleteResponse> d(IOTRequest iOTRequest, String str, String str2) {
        DeleteRequest deleteRequest = new DeleteRequest();
        deleteRequest.setKey(f(str));
        deleteRequest.setValue(str2);
        IOTResponse<DeleteResponse> iOTResponseD = this.f72127b.d(iOTRequest.clone(deleteRequest));
        IOTUtils.a(iOTResponseD);
        return iOTResponseD;
    }

    public IOTResponse<SetResponse> e(IOTRequest iOTRequest, String str, String str2, Integer num, boolean z11, boolean z12) {
        SetRequest setRequest = new SetRequest();
        setRequest.setKey(f(str));
        setRequest.setValue(str2);
        setRequest.setExpirationSec(num);
        setRequest.setSetIfExist(z11);
        setRequest.setSetIfNotExist(z12);
        IOTResponse<SetResponse> iOTResponseG = this.f72127b.g(iOTRequest.clone(setRequest));
        IOTUtils.a(iOTResponseG);
        return iOTResponseG;
    }

    public AbstractCache getService() {
        return this.f72127b;
    }
}
