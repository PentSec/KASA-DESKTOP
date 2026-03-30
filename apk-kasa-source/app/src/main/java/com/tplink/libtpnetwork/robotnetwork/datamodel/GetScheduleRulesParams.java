package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetScheduleRulesParams;", "", "startIndex", "", "(I)V", "getStartIndex", "()I", "setStartIndex", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GetScheduleRulesParams {

    @c("start_index")
    private int startIndex;

    public GetScheduleRulesParams() {
        this(0, 1, null);
    }

    public static /* synthetic */ GetScheduleRulesParams copy$default(GetScheduleRulesParams getScheduleRulesParams, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = getScheduleRulesParams.startIndex;
        }
        return getScheduleRulesParams.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    public final GetScheduleRulesParams copy(int startIndex) {
        return new GetScheduleRulesParams(startIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetScheduleRulesParams) && this.startIndex == ((GetScheduleRulesParams) other).startIndex;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.startIndex);
    }

    public final void setStartIndex(int i11) {
        this.startIndex = i11;
    }

    public String toString() {
        return "GetScheduleRulesParams(startIndex=" + this.startIndex + ')';
    }

    public GetScheduleRulesParams(int i11) {
        this.startIndex = i11;
    }

    public /* synthetic */ GetScheduleRulesParams(int i11, int i12, f fVar) {
        this((i12 & 1) != 0 ? 0 : i11);
    }
}
