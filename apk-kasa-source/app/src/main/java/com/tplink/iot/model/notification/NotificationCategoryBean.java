package com.tplink.iot.model.notification;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplinkra.iot.devices.router.AbstractRouter;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.tplink.iot.model.notification.e, reason: from toString */
/* JADX INFO: compiled from: NotificationCategoryBean.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\f\b\u0086\b\u0018\u0000 42\u00020\u0001:\u0001\tB]\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0004\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010/\u001a\u00020)\u0012\b\b\u0002\u00101\u001a\u00020\u0002¢\u0006\u0004\b2\u00103J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR,\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u001a\u0010\u000eR\"\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\"\u0010$\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!\"\u0004\b\"\u0010#R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b%\u0010!R$\u0010(\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0019\u0010!\"\u0004\b'\u0010#R\"\u0010/\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.R\"\u00101\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010 \u001a\u0004\b\t\u0010!\"\u0004\b0\u0010#¨\u00065"}, d2 = {"Lcom/tplink/iot/model/notification/e;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "I", "d", "()I", "setMsgCategory", "(I)V", "msgCategory", "", "Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "setMsgList", "(Ljava/util/List;)V", "msgList", "c", "setImageResourceId", "imageResourceId", "g", "i", "notReadCnt", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "setMsgContent", "(Ljava/lang/String;)V", "msgContent", "getAlias", "alias", "setImgUrl", "imgUrl", "", "h", "J", "()J", AbstractRouter.setTime, "(J)V", "time", "setDeviceIdMD5", "deviceIdMD5", "<init>", "(ILjava/util/List;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "j", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class NotificationCategoryBean {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private int msgCategory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<NotificationMsgBean> msgList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int imageResourceId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private int notReadCnt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private String msgContent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String alias;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private String imgUrl;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private long time;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private String deviceIdMD5;

    public NotificationCategoryBean(int i11, List<NotificationMsgBean> list, int i12, int i13, String msgContent, String alias, String str, long j11, String deviceIdMD5) {
        kotlin.jvm.internal.j.h(msgContent, "msgContent");
        kotlin.jvm.internal.j.h(alias, "alias");
        kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
        this.msgCategory = i11;
        this.msgList = list;
        this.imageResourceId = i12;
        this.notReadCnt = i13;
        this.msgContent = msgContent;
        this.alias = alias;
        this.imgUrl = str;
        this.time = j11;
        this.deviceIdMD5 = deviceIdMD5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getImageResourceId() {
        return this.imageResourceId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImgUrl() {
        return this.imgUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMsgCategory() {
        return this.msgCategory;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMsgContent() {
        return this.msgContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationCategoryBean)) {
            return false;
        }
        NotificationCategoryBean notificationCategoryBean = (NotificationCategoryBean) other;
        return this.msgCategory == notificationCategoryBean.msgCategory && kotlin.jvm.internal.j.c(this.msgList, notificationCategoryBean.msgList) && this.imageResourceId == notificationCategoryBean.imageResourceId && this.notReadCnt == notificationCategoryBean.notReadCnt && kotlin.jvm.internal.j.c(this.msgContent, notificationCategoryBean.msgContent) && kotlin.jvm.internal.j.c(this.alias, notificationCategoryBean.alias) && kotlin.jvm.internal.j.c(this.imgUrl, notificationCategoryBean.imgUrl) && this.time == notificationCategoryBean.time && kotlin.jvm.internal.j.c(this.deviceIdMD5, notificationCategoryBean.deviceIdMD5);
    }

    public final List<NotificationMsgBean> f() {
        return this.msgList;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getNotReadCnt() {
        return this.notReadCnt;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.msgCategory) * 31;
        List<NotificationMsgBean> list = this.msgList;
        int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.imageResourceId)) * 31) + Integer.hashCode(this.notReadCnt)) * 31) + this.msgContent.hashCode()) * 31) + this.alias.hashCode()) * 31;
        String str = this.imgUrl;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.time)) * 31) + this.deviceIdMD5.hashCode();
    }

    public final void i(int i11) {
        this.notReadCnt = i11;
    }

    public String toString() {
        return "NotificationCategoryBean(msgCategory=" + this.msgCategory + ", msgList=" + this.msgList + ", imageResourceId=" + this.imageResourceId + ", notReadCnt=" + this.notReadCnt + ", msgContent=" + this.msgContent + ", alias=" + this.alias + ", imgUrl=" + this.imgUrl + ", time=" + this.time + ", deviceIdMD5=" + this.deviceIdMD5 + ')';
    }
}
