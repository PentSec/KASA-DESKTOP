package com.tplinkra.iot;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.RequestBuilder;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractRequestFactory implements RequestBuilder.RequestFactory {
    private String module;
    protected Map<String, Class<? extends Request>> requestClzMap = new HashMap();
    protected Map<String, Class<? extends Response>> responseClzMap = new HashMap();

    public AbstractRequestFactory(String str) {
        this.module = str;
        initialize();
    }

    @Override // com.tplinkra.iot.RequestBuilder.RequestFactory
    public Request build(Map<String, String[]> map, String str) {
        String strA0 = Utils.a0(map, FirebaseAnalytics.Param.METHOD);
        j jVarS0 = Utils.s0(str);
        if (Utils.h0(strA0)) {
            strA0 = Utils.W(jVarS0, FirebaseAnalytics.Param.METHOD);
        }
        if (Utils.h0(strA0)) {
            throw new InvalidRequestException("Mandatory parameter missing: method");
        }
        j jVarP0 = (jVarS0 == null || !jVarS0.v("data")) ? Utils.p0(map) : jVarS0.u("data");
        if (getRequestClass(strA0) != null) {
            return parseRequest(strA0, jVarS0, jVarP0);
        }
        throw new InvalidRequestException(getModule() + " does not support method: " + strA0);
    }

    @Override // com.tplinkra.iot.RequestBuilder.RequestFactory
    public Response buildResponse(String str, String str2, String str3) {
        j jVarS0 = Utils.s0(str3);
        if (Utils.h0(str2)) {
            str2 = Utils.W(jVarS0, FirebaseAnalytics.Param.METHOD);
        }
        if (Utils.h0(str2)) {
            throw new InvalidRequestException("Mandatory parameter missing: method");
        }
        j jVarU = (jVarS0 == null || !jVarS0.v("data")) ? null : jVarS0.u("data");
        if (jVarU == null) {
            return null;
        }
        if (getResponseClass(str2) != null) {
            return parseResponse(str, str2, jVarS0, jVarU);
        }
        throw new InvalidRequestException(getModule() + " does not support method: " + str2);
    }

    public void extend(AbstractRequestFactory abstractRequestFactory) {
        if (abstractRequestFactory == null) {
            return;
        }
        Map<String, Class<? extends Request>> map = abstractRequestFactory.requestClzMap;
        if (map != null && map.size() > 0) {
            for (String str : abstractRequestFactory.requestClzMap.keySet()) {
                this.requestClzMap.put(str, abstractRequestFactory.requestClzMap.get(str));
            }
        }
        Map<String, Class<? extends Response>> map2 = abstractRequestFactory.responseClzMap;
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        for (String str2 : abstractRequestFactory.responseClzMap.keySet()) {
            this.responseClzMap.put(str2, abstractRequestFactory.responseClzMap.get(str2));
        }
    }

    @Override // com.tplinkra.iot.RequestBuilder.RequestFactory
    public String getModule() {
        return this.module;
    }

    @Override // com.tplinkra.iot.RequestBuilder.RequestFactory
    public Class<? extends Request> getRequestClass(String str) {
        return this.requestClzMap.get(str);
    }

    @Override // com.tplinkra.iot.RequestBuilder.RequestFactory
    public Class<? extends Response> getResponseClass(String str) {
        return this.responseClzMap.get(str);
    }

    protected abstract void initialize();

    protected Request parseRequest(String str, j jVar, j jVar2) {
        return (Request) Utils.B(jVar2, getRequestClass(str));
    }

    protected Response parseResponse(String str, String str2, j jVar, j jVar2) {
        return (Response) Utils.B(jVar2, getRequestClass(str2));
    }

    public void setModule(String str) {
        this.module = str;
    }
}
