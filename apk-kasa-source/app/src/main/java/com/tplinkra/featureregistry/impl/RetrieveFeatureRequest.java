package com.tplinkra.featureregistry.impl;

import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveFeatureRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72685id;
    private List<String> ids;

    public String getId() {
        return this.f72685id;
    }

    public List<String> getIds() {
        return this.ids;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveFeature";
    }

    public void setId(String str) {
        this.f72685id = str;
    }

    public void setIds(List<String> list) {
        this.ids = list;
    }
}
