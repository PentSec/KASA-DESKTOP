package com.tplinkra.accountfeatures.impl;

import com.tplinkra.accountfeatures.model.AccountFeaturesOption;
import com.tplinkra.iot.common.Request;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AddAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<AccountFeaturesOption> f72064a;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "addAccountFeatures";
    }

    public List<AccountFeaturesOption> getOptions() {
        return this.f72064a;
    }

    public void setOptions(List<AccountFeaturesOption> list) {
        this.f72064a = list;
    }
}
