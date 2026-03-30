package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ResetParams;", "", "resetLevel", "", "(Ljava/lang/String;)V", "getResetLevel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ResetParams {
    public static final String ON_BOARDING = "onboarding";
    public static final String SYSTEM = "system";
    public static final String WIFI = "wifi";

    @c("reset_level")
    private final String resetLevel;

    public ResetParams(String resetLevel) {
        j.h(resetLevel, "resetLevel");
        this.resetLevel = resetLevel;
    }

    public static /* synthetic */ ResetParams copy$default(ResetParams resetParams, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = resetParams.resetLevel;
        }
        return resetParams.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getResetLevel() {
        return this.resetLevel;
    }

    public final ResetParams copy(String resetLevel) {
        j.h(resetLevel, "resetLevel");
        return new ResetParams(resetLevel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResetParams) && j.c(this.resetLevel, ((ResetParams) other).resetLevel);
    }

    public final String getResetLevel() {
        return this.resetLevel;
    }

    public int hashCode() {
        return this.resetLevel.hashCode();
    }

    public String toString() {
        return "ResetParams(resetLevel=" + this.resetLevel + ')';
    }
}
