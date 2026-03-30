package com.tplink.iot.adapter.quicksetup;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceCategoryBean implements Serializable {
    private String categoryName;
    private String device;
    private boolean isCategory;
    private boolean isEnable;

    public DeviceCategoryBean(String str) {
        this.isEnable = true;
        this.device = str;
    }

    public String getCategoryName() {
        return this.categoryName;
    }

    public String getDevice() {
        return this.device;
    }

    public boolean isCategory() {
        return this.isCategory;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setCategory(boolean z11) {
        this.isCategory = z11;
    }

    public void setCategoryName(String str) {
        this.categoryName = str;
    }

    public void setDevice(String str) {
        this.device = str;
    }

    public void setEnable(boolean z11) {
        this.isEnable = z11;
    }

    public DeviceCategoryBean(String str, boolean z11) {
        this.device = str;
        this.isEnable = z11;
    }

    public DeviceCategoryBean(boolean z11, String str) {
        this.isEnable = true;
        this.isCategory = z11;
        this.categoryName = str;
    }
}
