package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import java.util.List;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: MatterModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "", "status", "", "bindFabrics", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "expiredTime", "(ILjava/util/List;I)V", "getBindFabrics", "()Ljava/util/List;", "getExpiredTime", "()I", "getStatus", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterCommissionedStatusResult {

    @c("bind_fabrics")
    private final List<MatterBindFabric> bindFabrics;

    @c("expired_time")
    private final int expiredTime;
    private final int status;

    public MatterCommissionedStatusResult(@MatterCommissionedStatus int i11, List<MatterBindFabric> list, int i12) {
        this.status = i11;
        this.bindFabrics = list;
        this.expiredTime = i12;
    }

    public final List<MatterBindFabric> getBindFabrics() {
        return this.bindFabrics;
    }

    public final int getExpiredTime() {
        return this.expiredTime;
    }

    public final int getStatus() {
        return this.status;
    }
}
