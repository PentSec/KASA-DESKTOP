package com.tplink.libtapocameranetwork.model.camerahub;

import com.tplink.libtapocameranetwork.model.OptionSwitch;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "", "status", "", "timeLeft", "", "(Ljava/lang/String;I)V", "isSirenOn", "", "()Z", "getStatus", "()Ljava/lang/String;", "getTimeLeft", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenStatusResult {
    private final String status;

    @c("time_left")
    private final int timeLeft;

    public SirenStatusResult(String status, int i11) {
        j.h(status, "status");
        this.status = status;
        this.timeLeft = i11;
    }

    public static /* synthetic */ SirenStatusResult copy$default(SirenStatusResult sirenStatusResult, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = sirenStatusResult.status;
        }
        if ((i12 & 2) != 0) {
            i11 = sirenStatusResult.timeLeft;
        }
        return sirenStatusResult.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTimeLeft() {
        return this.timeLeft;
    }

    public final SirenStatusResult copy(String status, int timeLeft) {
        j.h(status, "status");
        return new SirenStatusResult(status, timeLeft);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SirenStatusResult)) {
            return false;
        }
        SirenStatusResult sirenStatusResult = (SirenStatusResult) other;
        return j.c(this.status, sirenStatusResult.status) && this.timeLeft == sirenStatusResult.timeLeft;
    }

    public final String getStatus() {
        return this.status;
    }

    public final int getTimeLeft() {
        return this.timeLeft;
    }

    public int hashCode() {
        return (this.status.hashCode() * 31) + Integer.hashCode(this.timeLeft);
    }

    public final boolean isSirenOn() {
        return OptionSwitch.INSTANCE.isOn(this.status);
    }

    public String toString() {
        return "SirenStatusResult(status=" + this.status + ", timeLeft=" + this.timeLeft + ')';
    }
}
