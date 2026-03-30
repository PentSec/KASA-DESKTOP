package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\bHÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ConnectAndStatus;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "connectResult", "Lcom/tplink/libtapocameranetwork/model/ConnectResult;", "connectStatus", "Lcom/tplink/libtapocameranetwork/model/ConnectStatus;", "(Lcom/tplink/libtapocameranetwork/model/ConnectResult;Lcom/tplink/libtapocameranetwork/model/ConnectStatus;)V", "getConnectResult", "()Lcom/tplink/libtapocameranetwork/model/ConnectResult;", AbstractCamera.getConnectStatus, "()Lcom/tplink/libtapocameranetwork/model/ConnectStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConnectAndStatus {
    private final ConnectResult connectResult;
    private final ConnectStatus connectStatus;

    public ConnectAndStatus(ConnectResult connectResult, ConnectStatus connectStatus) {
        this.connectResult = connectResult;
        this.connectStatus = connectStatus;
    }

    public static /* synthetic */ ConnectAndStatus copy$default(ConnectAndStatus connectAndStatus, ConnectResult connectResult, ConnectStatus connectStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            connectResult = connectAndStatus.connectResult;
        }
        if ((i11 & 2) != 0) {
            connectStatus = connectAndStatus.connectStatus;
        }
        return connectAndStatus.copy(connectResult, connectStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConnectResult getConnectResult() {
        return this.connectResult;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConnectStatus getConnectStatus() {
        return this.connectStatus;
    }

    public final ConnectAndStatus copy(ConnectResult connectResult, ConnectStatus connectStatus) {
        return new ConnectAndStatus(connectResult, connectStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectAndStatus)) {
            return false;
        }
        ConnectAndStatus connectAndStatus = (ConnectAndStatus) other;
        return j.c(this.connectResult, connectAndStatus.connectResult) && j.c(this.connectStatus, connectAndStatus.connectStatus);
    }

    public final ConnectResult getConnectResult() {
        return this.connectResult;
    }

    public final ConnectStatus getConnectStatus() {
        return this.connectStatus;
    }

    public int hashCode() {
        ConnectResult connectResult = this.connectResult;
        int iHashCode = (connectResult == null ? 0 : connectResult.hashCode()) * 31;
        ConnectStatus connectStatus = this.connectStatus;
        return iHashCode + (connectStatus != null ? connectStatus.hashCode() : 0);
    }

    public String toString() {
        return "ConnectAndStatus(connectResult=" + this.connectResult + ", connectStatus=" + this.connectStatus + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConnectAndStatus(Wrappers wrappers) {
        this((ConnectResult) Model.typeCast(wrappers, ConnectResult.class), (ConnectStatus) Model.typeCast(wrappers, ConnectStatus.class));
        j.h(wrappers, "wrappers");
    }
}
