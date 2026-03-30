package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: MatterModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "", "expiredTime", "", "(I)V", "getExpiredTime", "()I", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterStartCommissionResult {

    @c("expired_time")
    private final int expiredTime;

    public MatterStartCommissionResult(int i11) {
        this.expiredTime = i11;
    }

    public final int getExpiredTime() {
        return this.expiredTime;
    }
}
