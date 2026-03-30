package com.tplinkra.distributedlock;

import com.tplinkra.cache.CacheClient;
import com.tplinkra.cache.CacheClientFactory;
import com.tplinkra.cache.impl.DeleteResponse;
import com.tplinkra.cache.impl.SetResponse;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.service.Service;
import com.tplinkra.common.service.ServiceRegistry;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.DistributedLockConfig;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.server.DistributedLock;
import com.tplinkra.iot.util.IOTUtils;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes7.dex */
public class CacheBasedDistributedLock implements DistributedLock, Service {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile CacheClient f72657d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SDKLogger f72658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f72660c;

    public static final class CacheBasedDistributedLockBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MessageBroker f72661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DistributedLockConfig f72662b;

        public CacheBasedDistributedLock a() {
            IOTUtils.b(this.f72661a, "messageBroker");
            if (this.f72662b == null) {
                this.f72662b = Configuration.getConfig().getDistributedLock();
            }
            IOTUtils.b(this.f72662b, "SDKConfig.DistributedLock");
            IOTUtils.b(this.f72662b.getDefaultTimeoutInSeconds(), "SDKConfig.DistributedLock.DefaultTimeoutInSeconds");
            IOTUtils.b(this.f72662b.getCache(), "SDKConfig.DistributedLock.Cache");
            IOTUtils.b(this.f72662b.getCache().getNamespace(), "SDKConfig.DistributedLock.Cache.Namespace");
            CacheBasedDistributedLock cacheBasedDistributedLock = new CacheBasedDistributedLock();
            cacheBasedDistributedLock.f72659b = this.f72662b.getCache().getNamespace();
            cacheBasedDistributedLock.f72660c = this.f72662b.getDefaultTimeoutInSeconds();
            if (CacheBasedDistributedLock.f72657d == null) {
                CacheClient unused = CacheBasedDistributedLock.f72657d = CacheClientFactory.a(this.f72662b.getCache()).getRedis();
            }
            return cacheBasedDistributedLock;
        }

        public CacheBasedDistributedLockBuilder b(MessageBroker messageBroker) {
            this.f72661a = messageBroker;
            return this;
        }

        private CacheBasedDistributedLockBuilder() {
        }
    }

    public static CacheBasedDistributedLockBuilder h() {
        return new CacheBasedDistributedLockBuilder();
    }

    @Override // com.tplinkra.iot.server.DistributedLock
    public boolean b(IOTRequest iOTRequest, String str, String str2, Integer num) {
        IOTResponse<SetResponse> iOTResponseE = f72657d.e(iOTRequest, str, str2, num, false, true);
        return iOTResponseE.getStatus() == IOTResponseStatus.SUCCESS && b.d(iOTResponseE.getData().getSucceeded());
    }

    @Override // com.tplinkra.iot.server.DistributedLock
    public boolean c(IOTRequest iOTRequest, String str, String str2) {
        IOTResponse<DeleteResponse> iOTResponseD = f72657d.d(iOTRequest, str, str2);
        return iOTResponseD.getStatus() == IOTResponseStatus.SUCCESS && b.d(iOTResponseD.getData().getSucceeded());
    }

    private CacheBasedDistributedLock() {
        this.f72658a = SDKLogger.v(CacheBasedDistributedLock.class);
        ServiceRegistry.b(this);
    }
}
