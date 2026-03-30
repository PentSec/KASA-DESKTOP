package com.tplink.iot.model.smart;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTemplateTitleBean extends SmartTemplateBaseBean {
    String title;

    public SmartTemplateTitleBean(String str) {
        setType(0);
        setTitle(str);
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
