package com.tplinkra.tplink.appserver.impl;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SubscribeMsgRequest extends AppServerRequest {
    private List<String> subscribeMsgType;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "subscribeMsg";
    }

    public List<String> getSubscribeMsgType() {
        return this.subscribeMsgType;
    }

    public void setSubscribeMsgType(List<String> list) {
        this.subscribeMsgType = list;
    }
}
