package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeaturesOption;
import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RemoveAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<AccountFeaturesOption> f72074a;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "removeAccountFeatures";
    }

    public List<AccountFeaturesOption> getOptions() {
        return this.f72074a;
    }

    public void setOptions(List<AccountFeaturesOption> list) {
        this.f72074a = list;
    }
}
