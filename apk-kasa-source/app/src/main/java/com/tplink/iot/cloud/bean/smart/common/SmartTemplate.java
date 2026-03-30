package com.tplink.iot.cloud.bean.smart.common;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTemplate {
    private SmartAction actionSetting;
    private String avatarUrl;
    private List<SmartTemplateMarketing> marketingUrls;
    private String name;
    private String subTitle;
    private String title;
    private String titleDetailImgUrl;
    private String titleImgUrl;
    private SmartTrigger triggerSetting;

    public SmartAction getActionSetting() {
        return this.actionSetting;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public List<SmartTemplateMarketing> getMarketingUrls() {
        return this.marketingUrls;
    }

    public String getName() {
        return this.name;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleDetailImgUrl() {
        return this.titleDetailImgUrl;
    }

    public String getTitleImgUrl() {
        return this.titleImgUrl;
    }

    public SmartTrigger getTriggerSetting() {
        return this.triggerSetting;
    }

    public void setActionSetting(SmartAction smartAction) {
        this.actionSetting = smartAction;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }

    public void setMarketingUrls(List<SmartTemplateMarketing> list) {
        this.marketingUrls = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleDetailImgUrl(String str) {
        this.titleDetailImgUrl = str;
    }

    public void setTitleImgUrl(String str) {
        this.titleImgUrl = str;
    }

    public void setTriggerSetting(SmartTrigger smartTrigger) {
        this.triggerSetting = smartTrigger;
    }
}
