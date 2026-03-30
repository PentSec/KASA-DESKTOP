package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingFeature {
    private List<ThingProperty> configParams;
    private String description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24862id;

    @Namespace
    private String namespace;

    public @interface Namespace {
        public static final String ALEXA = "alexa";
        public static final String ALICE = "alice";
        public static final String CLOVA = "clova";
        public static final String GOOGLE = "google";
        public static final String IOT = "iot";
    }

    public List<ThingProperty> getConfigParams() {
        return this.configParams;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f24862id;
    }

    @Namespace
    public String getNamespace() {
        return this.namespace;
    }

    public void setConfigParams(List<ThingProperty> list) {
        this.configParams = list;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(String str) {
        this.f24862id = str;
    }

    public void setNamespace(@Namespace String str) {
        this.namespace = str;
    }
}
