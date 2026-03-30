package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEvent {
    private String description;
    private int expiresIn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24861id;
    private List<ThingProperty> uploadParams;

    public String getDescription() {
        return this.description;
    }

    public int getExpiresIn() {
        return this.expiresIn;
    }

    public String getId() {
        return this.f24861id;
    }

    public List<ThingProperty> getUploadParams() {
        return this.uploadParams;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setExpiresIn(int i11) {
        this.expiresIn = i11;
    }

    public void setId(String str) {
        this.f24861id = str;
    }

    public void setUploadParams(List<ThingProperty> list) {
        this.uploadParams = list;
    }
}
