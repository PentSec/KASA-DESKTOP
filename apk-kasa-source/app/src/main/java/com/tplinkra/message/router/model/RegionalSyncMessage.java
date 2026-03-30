package com.tplinkra.message.router.model;

import com.tplinkra.message.router.model.SyncMessage;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RegionalSyncMessage extends SyncMessage {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<String> f73304d;

    public static class RegionalSyncMessageBuilder extends SyncMessage.SyncMessageBuilder {
    }

    public List<String> getTargetRegions() {
        return this.f73304d;
    }

    public void setTargetRegions(List<String> list) {
        this.f73304d = list;
    }
}
