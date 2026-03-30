package com.tplinkra.tplink.appserver.internal;

import com.tplinkra.tplink.appserver.impl.AppServerRequest;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UnSubscribeNotificationRequest extends AppServerRequest {
    private List<String> msgTypes;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "unsubscribeNotification";
    }

    public List<String> getMsgTypes() {
        return this.msgTypes;
    }

    public void setMsgTypes(List<String> list) {
        this.msgTypes = list;
    }
}
