package com.tplink.libtapocameranetwork.model;

import io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CloudTerraceMoveInfo;", "", "x", "", "y", "(Ljava/lang/String;Ljava/lang/String;)V", "getX", "()Ljava/lang/String;", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CloudTerraceMoveInfo {

    @z3.c("x_coord")
    private final String x;

    @z3.c("y_coord")
    private final String y;

    public CloudTerraceMoveInfo(String x11, String y11) {
        j.h(x11, "x");
        j.h(y11, "y");
        this.x = x11;
        this.y = y11;
    }

    public static /* synthetic */ CloudTerraceMoveInfo copy$default(CloudTerraceMoveInfo cloudTerraceMoveInfo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = cloudTerraceMoveInfo.x;
        }
        if ((i11 & 2) != 0) {
            str2 = cloudTerraceMoveInfo.y;
        }
        return cloudTerraceMoveInfo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getY() {
        return this.y;
    }

    public final CloudTerraceMoveInfo copy(String x11, String y11) {
        j.h(x11, "x");
        j.h(y11, "y");
        return new CloudTerraceMoveInfo(x11, y11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloudTerraceMoveInfo)) {
            return false;
        }
        CloudTerraceMoveInfo cloudTerraceMoveInfo = (CloudTerraceMoveInfo) other;
        return j.c(this.x, cloudTerraceMoveInfo.x) && j.c(this.y, cloudTerraceMoveInfo.y);
    }

    public final String getX() {
        return this.x;
    }

    public final String getY() {
        return this.y;
    }

    public int hashCode() {
        return (this.x.hashCode() * 31) + this.y.hashCode();
    }

    public String toString() {
        return "CloudTerraceMoveInfo(" + this.x + StringUtil.COMMA + this.y + ')';
    }
}
