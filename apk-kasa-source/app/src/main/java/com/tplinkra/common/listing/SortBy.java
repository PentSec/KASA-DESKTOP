package com.tplinkra.common.listing;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;

/* JADX INFO: loaded from: classes7.dex */
public class SortBy {
    private String key;
    private String value;

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isAscending() {
        return NotificationMsgParam.MessageQueryDirection.ASC.equalsIgnoreCase(this.value);
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
