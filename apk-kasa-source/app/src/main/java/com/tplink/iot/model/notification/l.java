package com.tplink.iot.model.notification;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import kotlin.Metadata;

/* JADX INFO: compiled from: NotificationMsgKt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/cloud/bean/push/NotificationMsgBean;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class l {
    public static final String a(NotificationMsgBean notificationMsgBean) {
        kotlin.jvm.internal.j.h(notificationMsgBean, "<this>");
        return notificationMsgBean.getMsgId() + '_' + notificationMsgBean.getMsgType();
    }
}
