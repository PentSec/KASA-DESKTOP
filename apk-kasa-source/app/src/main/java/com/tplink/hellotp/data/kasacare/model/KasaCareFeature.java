package com.tplink.hellotp.data.kasacare.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeature {

    @Nullable
    private String desc;

    @Nullable
    private String descLocKey;
    private String key;

    @Nullable
    private String locKey;
    private String title;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.key.equals(((KasaCareFeature) obj).key);
    }

    @Nullable
    public String getDesc() {
        return this.desc;
    }

    @Nullable
    public String getDescLocKey() {
        return this.descLocKey;
    }

    public String getKey() {
        return this.key;
    }

    @Nullable
    public String getLocKey() {
        return this.locKey;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.key.hashCode();
    }

    public void setDesc(@Nullable String str) {
        this.desc = str;
    }

    public void setDescLocKey(@Nullable String str) {
        this.descLocKey = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setLocKey(@Nullable String str) {
        this.locKey = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
