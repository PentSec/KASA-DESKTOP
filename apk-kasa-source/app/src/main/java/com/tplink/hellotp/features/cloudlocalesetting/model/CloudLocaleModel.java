package com.tplink.hellotp.features.cloudlocalesetting.model;

import androidx.annotation.Nullable;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class CloudLocaleModel {

    @c("display_name")
    private String displayName;

    @c("language_default")
    private String languageDefault;

    @c("locale_id")
    private String localeId;

    public String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public String getLanguageDefault() {
        return this.languageDefault;
    }

    public String getLocaleId() {
        return this.localeId;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setLanguageDefault(String str) {
        this.languageDefault = str;
    }

    public void setLocaleId(String str) {
        this.localeId = str;
    }
}
