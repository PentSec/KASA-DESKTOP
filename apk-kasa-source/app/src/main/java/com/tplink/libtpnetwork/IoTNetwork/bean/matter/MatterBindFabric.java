package com.tplink.libtpnetwork.IoTNetwork.bean.matter;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: MatterModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterBindFabric;", "", "vendorId", "", "fabricId", "", "fabricIndex", Constants.ScionAnalytics.PARAM_LABEL, "(ILjava/lang/String;ILjava/lang/String;)V", "getFabricId", "()Ljava/lang/String;", "getFabricIndex", "()I", "getLabel", "getVendorId", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MatterBindFabric {

    @c("fabric_id")
    private final String fabricId;

    @c("fabric_index")
    private final int fabricIndex;
    private final String label;

    @c("vendor_id")
    private final int vendorId;

    public MatterBindFabric(int i11, String str, int i12, String str2) {
        this.vendorId = i11;
        this.fabricId = str;
        this.fabricIndex = i12;
        this.label = str2;
    }

    public final String getFabricId() {
        return this.fabricId;
    }

    public final int getFabricIndex() {
        return this.fabricIndex;
    }

    public final String getLabel() {
        return this.label;
    }

    public final int getVendorId() {
        return this.vendorId;
    }
}
