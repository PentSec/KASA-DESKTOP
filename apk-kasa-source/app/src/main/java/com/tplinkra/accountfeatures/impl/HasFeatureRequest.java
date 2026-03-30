package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.FeatureQueryOption;
import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HasFeatureRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<FeatureQueryOption> f72072a;

    public static final class HasFeatureRequestBuilder {
        private HasFeatureRequestBuilder() {
        }
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "hasFeature";
    }

    public List<FeatureQueryOption> getOptions() {
        return this.f72072a;
    }

    public void setOptions(List<FeatureQueryOption> list) {
        this.f72072a = list;
    }
}
