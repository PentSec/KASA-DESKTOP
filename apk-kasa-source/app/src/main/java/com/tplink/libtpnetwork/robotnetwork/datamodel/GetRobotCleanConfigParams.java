package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetRobotCleanConfigParams;", "", "type", "", "(Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GetRobotCleanConfigParams {

    @c("type")
    private String type;

    public GetRobotCleanConfigParams() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GetRobotCleanConfigParams copy$default(GetRobotCleanConfigParams getRobotCleanConfigParams, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = getRobotCleanConfigParams.type;
        }
        return getRobotCleanConfigParams.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final GetRobotCleanConfigParams copy(String type) {
        j.h(type, "type");
        return new GetRobotCleanConfigParams(type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GetRobotCleanConfigParams) && j.c(this.type, ((GetRobotCleanConfigParams) other).type);
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode();
    }

    public final void setType(String str) {
        j.h(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "GetRobotCleanConfigParams(type=" + this.type + ')';
    }

    public GetRobotCleanConfigParams(String type) {
        j.h(type, "type");
        this.type = type;
    }

    public /* synthetic */ GetRobotCleanConfigParams(String str, int i11, f fVar) {
        this((i11 & 1) != 0 ? RobotCleanConfigParams.TYPE_RUNNING : str);
    }
}
