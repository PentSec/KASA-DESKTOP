package com.tplinkra.cache;

import com.tplinkra.cache.impl.DeleteRequest;
import com.tplinkra.cache.impl.DeleteResponse;
import com.tplinkra.cache.impl.GetRequest;
import com.tplinkra.cache.impl.GetResponse;
import com.tplinkra.cache.impl.PutRequest;
import com.tplinkra.cache.impl.PutResponse;
import com.tplinkra.cache.impl.SetRequest;
import com.tplinkra.cache.impl.SetResponse;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractCache extends Base implements Cache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected CacheProvider f72123a;

    public IOTResponse<DeleteResponse> d(IOTRequest<DeleteRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetResponse> e(IOTRequest<GetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PutResponse> f(IOTRequest<PutRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetResponse> g(IOTRequest<SetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.cache.Cache
    public CacheProvider getCacheProvider() {
        return this.f72123a;
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "cache-redis";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "delete":
                return d(iOTRequest);
            case "get":
                return e(iOTRequest);
            case "put":
                return f(iOTRequest);
            case "set":
                return g(iOTRequest);
            default:
                return null;
        }
    }
}
