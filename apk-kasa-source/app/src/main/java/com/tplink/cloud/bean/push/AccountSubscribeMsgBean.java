package com.tplink.cloud.bean.push;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class AccountSubscribeMsgBean {
    private String msgType;
    private int status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SubscribeMsgState {
        public static final int DEFAULT_SUBSCRIBE = -2;
        public static final int DEFAULT_UNSUBSCRIBE = -1;
        public static final int USER_SUBSCRIBE = 1;
        public static final int USER_UNSUBSCRIBE = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SubscribeMsgType {
        public static final String MARKET_PROMOTION = "marketPromotion";
    }

    public AccountSubscribeMsgBean() {
    }

    public String getMsgType() {
        return this.msgType;
    }

    public int getStatus() {
        return this.status;
    }

    public boolean isSubscribeState() {
        int i11 = this.status;
        return i11 == 1 || i11 == -2;
    }

    public void setMsgType(String str) {
        this.msgType = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public AccountSubscribeMsgBean(String str, int i11) {
        this.msgType = str;
        this.status = i11;
    }
}
