package com.tplink.libtpnetwork.IoTNetwork.bean.common.params;

import g80.t;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class SyncEnvParams {
    private String lang;

    public SyncEnvParams() {
    }

    public String getLang() {
        return this.lang;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public SyncEnvParams(Locale locale) {
        this.lang = t.e(locale);
    }
}
