package com.tplink.iot.model.smart;

import com.tplink.iot.cloud.bean.smart.common.SmartTemplate;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTemplateEntityBean extends SmartTemplateBaseBean {
    private SmartTemplate mEntity;

    public SmartTemplateEntityBean(SmartTemplate smartTemplate) {
        setType(1);
        setEntity(smartTemplate);
    }

    public SmartTemplate getEntity() {
        return this.mEntity;
    }

    public void setEntity(SmartTemplate smartTemplate) {
        this.mEntity = smartTemplate;
    }
}
