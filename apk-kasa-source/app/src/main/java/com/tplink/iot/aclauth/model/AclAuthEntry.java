package com.tplink.iot.aclauth.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: AclAuthModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/aclauth/model/AclAuthEntry;", "", "(Ljava/lang/String;I)V", "isFirstTime", "", "FIRST_TIME", "NORMAL", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AclAuthEntry {
    FIRST_TIME,
    NORMAL;

    public final boolean isFirstTime() {
        return this == FIRST_TIME;
    }
}
