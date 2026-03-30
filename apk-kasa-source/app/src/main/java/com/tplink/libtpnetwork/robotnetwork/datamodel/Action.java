package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/Action;", "", "suctionLevel", "", RobotCleanConfig.CISTERN, "cleanNumber", "workMode", RobotCleanConfig.SUCTION, "cleanAttr", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;", "(IIIIILcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;)V", "getCistern", "()I", "setCistern", "(I)V", "getCleanAttr", "()Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;", "setCleanAttr", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;)V", "getCleanNumber", "setCleanNumber", "getSuction", "setSuction", "getSuctionLevel", "setSuctionLevel", "getWorkMode", "setWorkMode", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class Action {
    private int cistern;
    private SmartActionCleanAttr cleanAttr;
    private int cleanNumber;
    private int suction;
    private int suctionLevel;
    private int workMode;

    public Action() {
        this(0, 0, 0, 0, 0, null, 63, null);
    }

    public final int getCistern() {
        return this.cistern;
    }

    public final SmartActionCleanAttr getCleanAttr() {
        return this.cleanAttr;
    }

    public final int getCleanNumber() {
        return this.cleanNumber;
    }

    public final int getSuction() {
        return this.suction;
    }

    public final int getSuctionLevel() {
        return this.suctionLevel;
    }

    public final int getWorkMode() {
        return this.workMode;
    }

    public final void setCistern(int i11) {
        this.cistern = i11;
    }

    public final void setCleanAttr(SmartActionCleanAttr smartActionCleanAttr) {
        this.cleanAttr = smartActionCleanAttr;
    }

    public final void setCleanNumber(int i11) {
        this.cleanNumber = i11;
    }

    public final void setSuction(int i11) {
        this.suction = i11;
    }

    public final void setSuctionLevel(int i11) {
        this.suctionLevel = i11;
    }

    public final void setWorkMode(int i11) {
        this.workMode = i11;
    }

    public Action(int i11, int i12, int i13, int i14, int i15, SmartActionCleanAttr smartActionCleanAttr) {
        this.suctionLevel = i11;
        this.cistern = i12;
        this.cleanNumber = i13;
        this.workMode = i14;
        this.suction = i15;
        this.cleanAttr = smartActionCleanAttr;
    }

    public /* synthetic */ Action(int i11, int i12, int i13, int i14, int i15, SmartActionCleanAttr smartActionCleanAttr, int i16, f fVar) {
        this((i16 & 1) != 0 ? 1 : i11, (i16 & 2) != 0 ? 1 : i12, (i16 & 4) != 0 ? 1 : i13, (i16 & 8) != 0 ? 1 : i14, (i16 & 16) == 0 ? i15 : 1, (i16 & 32) != 0 ? null : smartActionCleanAttr);
    }
}
