package com.tplinkra.message.router.model;

/* JADX INFO: loaded from: classes7.dex */
public class SyncMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f73313c;

    public static class SyncMessageBuilder {
        protected SyncMessageBuilder() {
        }
    }

    public String getHttpMethod() {
        return this.f73311a;
    }

    public Object getPayload() {
        return this.f73313c;
    }

    public String getUrl() {
        return this.f73312b;
    }

    public void setHttpMethod(String str) {
        this.f73311a = str;
    }

    public void setPayload(Object obj) {
        this.f73313c = obj;
    }

    public void setUrl(String str) {
        this.f73312b = str;
    }
}
