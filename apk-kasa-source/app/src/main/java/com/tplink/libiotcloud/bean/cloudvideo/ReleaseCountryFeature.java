package com.tplink.libiotcloud.bean.cloudvideo;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ReleaseCountryFeature {
    private List<String> countryCodeList;
    private String featureName;

    public List<String> getCountryCodeList() {
        return this.countryCodeList;
    }

    public String getFeatureName() {
        return this.featureName;
    }

    public void setCountryCodeList(List<String> list) {
        this.countryCodeList = list;
    }

    public void setFeatureName(String str) {
        this.featureName = str;
    }
}
