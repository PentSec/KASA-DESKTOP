package com.tplink.libcloud.bean;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NotificationMsgCacheBean {
    private List<NotificationMsgBean> list = new ArrayList();
    private String locale;

    public void clearList() {
        this.list.clear();
    }

    public List<NotificationMsgBean> getList() {
        return this.list;
    }

    public String getLocale() {
        return this.locale;
    }

    public void setList(List<NotificationMsgBean> list) {
        clearList();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.list.addAll(list);
    }

    public void setLocale(String str) {
        this.locale = str;
    }
}
