package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

/* JADX INFO: loaded from: classes6.dex */
public class DiscoverEntranceResult {
    private String discoveryUrl;
    private boolean entranceEnable;
    private boolean hasNewMessage;
    private long lastShowTime;
    private int newMessageCount;
    private Boolean testUser;

    public String getDiscoveryUrl() {
        return this.discoveryUrl;
    }

    public long getLastShowTime() {
        return this.lastShowTime;
    }

    public int getNewMessageCount() {
        return this.newMessageCount;
    }

    public Boolean getTestUser() {
        return this.testUser;
    }

    public boolean isEntranceEnable() {
        return this.entranceEnable;
    }

    public boolean isHasNewMessage() {
        return this.hasNewMessage;
    }

    public void setDiscoveryUrl(String str) {
        this.discoveryUrl = str;
    }

    public void setEntranceEnable(boolean z11) {
        this.entranceEnable = z11;
    }

    public void setHasNewMessage(boolean z11) {
        this.hasNewMessage = z11;
    }

    public void setLastShowTime(long j11) {
        this.lastShowTime = j11;
    }

    public void setNewMessageCount(int i11) {
        this.newMessageCount = i11;
    }

    public void setTestUser(Boolean bool) {
        this.testUser = bool;
    }
}
