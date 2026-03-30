package com.tplinkra.tplink.appserver.internal;

/* JADX INFO: loaded from: classes7.dex */
public enum UnsubscribeMsgParams {
    BRAND_PROMOTION("brandPromotion"),
    MARKET_PROMOTION("marketPromotion"),
    ANNOUNCEMENT("announcement"),
    USER_RESEARCH("userResearch"),
    OTHER("other");

    private String value;

    UnsubscribeMsgParams(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
