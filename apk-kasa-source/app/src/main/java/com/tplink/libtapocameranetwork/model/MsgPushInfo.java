package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MsgPushInfo;", "", "notificationEnabled", "", "richNotificationEnabled", "(Ljava/lang/String;Ljava/lang/String;)V", "getNotificationEnabled", "()Ljava/lang/String;", "getRichNotificationEnabled", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MsgPushInfo {

    @z3.c("notification_enabled")
    private final String notificationEnabled;

    @z3.c("rich_notification_enabled")
    private final String richNotificationEnabled;

    public MsgPushInfo(String notificationEnabled, String richNotificationEnabled) {
        j.h(notificationEnabled, "notificationEnabled");
        j.h(richNotificationEnabled, "richNotificationEnabled");
        this.notificationEnabled = notificationEnabled;
        this.richNotificationEnabled = richNotificationEnabled;
    }

    public static /* synthetic */ MsgPushInfo copy$default(MsgPushInfo msgPushInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = msgPushInfo.notificationEnabled;
        }
        if ((i11 & 2) != 0) {
            str2 = msgPushInfo.richNotificationEnabled;
        }
        return msgPushInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNotificationEnabled() {
        return this.notificationEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRichNotificationEnabled() {
        return this.richNotificationEnabled;
    }

    public final MsgPushInfo copy(String notificationEnabled, String richNotificationEnabled) {
        j.h(notificationEnabled, "notificationEnabled");
        j.h(richNotificationEnabled, "richNotificationEnabled");
        return new MsgPushInfo(notificationEnabled, richNotificationEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MsgPushInfo)) {
            return false;
        }
        MsgPushInfo msgPushInfo = (MsgPushInfo) other;
        return j.c(this.notificationEnabled, msgPushInfo.notificationEnabled) && j.c(this.richNotificationEnabled, msgPushInfo.richNotificationEnabled);
    }

    public final String getNotificationEnabled() {
        return this.notificationEnabled;
    }

    public final String getRichNotificationEnabled() {
        return this.richNotificationEnabled;
    }

    public int hashCode() {
        return (this.notificationEnabled.hashCode() * 31) + this.richNotificationEnabled.hashCode();
    }

    public String toString() {
        return "MsgPushInfo(notificationEnabled=" + this.notificationEnabled + ", richNotificationEnabled=" + this.richNotificationEnabled + ')';
    }
}
