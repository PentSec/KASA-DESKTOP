package com.tplink.hellotp.features.cloudlocalesetting.model;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class CloudLocaleList {

    @c("supported_locale_list")
    private List<CloudLocaleModel> supportedLocaleList;

    @c(LocalDBAbstractLightingEffect.VERSION)
    private int version;

    public List<CloudLocaleModel> getSupportedLocaleList() {
        return this.supportedLocaleList;
    }

    public int getVersion() {
        return this.version;
    }

    public void setSupportedLocaleList(List<CloudLocaleModel> list) {
        this.supportedLocaleList = list;
    }

    public void setVersion(int i11) {
        this.version = i11;
    }
}
