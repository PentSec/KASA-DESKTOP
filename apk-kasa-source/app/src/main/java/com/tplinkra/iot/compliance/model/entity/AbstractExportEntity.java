package com.tplinkra.iot.compliance.model.entity;

import com.tplinkra.common.json.JsonUtils;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractExportEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72796b = Long.valueOf(System.currentTimeMillis());

    public AbstractExportEntity(String str) {
        this.f72795a = str;
    }

    public String a() {
        return JsonUtils.o(this);
    }

    public String getName() {
        return this.f72795a;
    }

    public Long getTimestamp() {
        return this.f72796b;
    }

    public void setName(String str) {
        this.f72795a = str;
    }

    public void setTimestamp(Long l11) {
        this.f72796b = l11;
    }
}
