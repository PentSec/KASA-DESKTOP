package com.tplinkra.message.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.message.router.model.RegionalSyncMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SyncRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<RegionalSyncMessage> f73302a;

    public List<RegionalSyncMessage> getMessages() {
        return this.f73302a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "sync";
    }

    public void setMessages(List<RegionalSyncMessage> list) {
        this.f73302a = list;
    }
}
