package com.tplink.iot.model.smart;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTemplateBaseBean implements Serializable {
    public static final int TYPE_TEMPLATE = 1;
    public static final int TYPE_TEMPLATE_KASA_SCENE = 2;
    public static final int TYPE_TEMPLATE_KASA_SMART_ACTION = 3;
    public static final int TYPE_TITLE = 0;
    private int type;

    public int getType() {
        return this.type;
    }

    public boolean isTitle() {
        return this.type == 0;
    }

    public void setType(int i11) {
        this.type = i11;
    }
}
