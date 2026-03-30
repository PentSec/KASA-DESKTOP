package com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: AutoOffModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffStatusV2;", "", "autoOffStatus", "", "autoOffRemainTime", "", "(Ljava/lang/String;I)V", "getAutoOffRemainTime", "()I", "setAutoOffRemainTime", "(I)V", "getAutoOffStatus", "()Ljava/lang/String;", "setAutoOffStatus", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AutoOffStatusV2 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @c("auto_off_remain_time")
    private int autoOffRemainTime;

    @c("auto_off_status")
    private String autoOffStatus;

    /* JADX INFO: compiled from: AutoOffModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffStatusV2$Companion;", "", "()V", "isOn", "", "status", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean isOn(String status) {
            return j.c(status, "on");
        }

        private Companion() {
        }
    }

    public AutoOffStatusV2(String str, int i11) {
        this.autoOffStatus = str;
        this.autoOffRemainTime = i11;
    }

    public static /* synthetic */ AutoOffStatusV2 copy$default(AutoOffStatusV2 autoOffStatusV2, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = autoOffStatusV2.autoOffStatus;
        }
        if ((i12 & 2) != 0) {
            i11 = autoOffStatusV2.autoOffRemainTime;
        }
        return autoOffStatusV2.copy(str, i11);
    }

    public static final boolean isOn(String str) {
        return INSTANCE.isOn(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAutoOffStatus() {
        return this.autoOffStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAutoOffRemainTime() {
        return this.autoOffRemainTime;
    }

    public final AutoOffStatusV2 copy(String autoOffStatus, int autoOffRemainTime) {
        return new AutoOffStatusV2(autoOffStatus, autoOffRemainTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoOffStatusV2)) {
            return false;
        }
        AutoOffStatusV2 autoOffStatusV2 = (AutoOffStatusV2) other;
        return j.c(this.autoOffStatus, autoOffStatusV2.autoOffStatus) && this.autoOffRemainTime == autoOffStatusV2.autoOffRemainTime;
    }

    public final int getAutoOffRemainTime() {
        return this.autoOffRemainTime;
    }

    public final String getAutoOffStatus() {
        return this.autoOffStatus;
    }

    public int hashCode() {
        String str = this.autoOffStatus;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.autoOffRemainTime);
    }

    public final void setAutoOffRemainTime(int i11) {
        this.autoOffRemainTime = i11;
    }

    public final void setAutoOffStatus(String str) {
        this.autoOffStatus = str;
    }

    public String toString() {
        return "AutoOffStatusV2(autoOffStatus=" + this.autoOffStatus + ", autoOffRemainTime=" + this.autoOffRemainTime + ')';
    }
}
