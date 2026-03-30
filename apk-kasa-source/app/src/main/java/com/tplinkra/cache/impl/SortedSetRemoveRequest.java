package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class SortedSetRemoveRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Collection<String> f72168b;

    public String getKey() {
        return this.f72167a;
    }

    public Collection<String> getMembers() {
        return this.f72168b;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "sortedSetRemove";
    }

    public void setKey(String str) {
        this.f72167a = str;
    }

    public void setMembers(Collection<String> collection) {
        this.f72168b = collection;
    }
}
