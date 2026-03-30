package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.FeatureQueryResult;
import com.tplinkra.iot.common.Response;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HasFeatureResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<FeatureQueryResult> f72073a;

    public List<FeatureQueryResult> getResults() {
        return this.f72073a;
    }

    public void setResults(List<FeatureQueryResult> list) {
        this.f72073a = list;
    }
}
