package com.tplink.hellotp.data.cvr.cvrstatus;

import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CVRStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0013\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\"\u0010\u0012\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/hellotp/data/cvr/cvrstatus/CVRStatus;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "deviceId", "b", "Z", "()Z", "setEnabled", "(Z)V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "c", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "d", "()Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "setSdCardStatus", "(Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;)V", "sdCardStatus", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "()Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "sdCardDetectStatus", "<init>", "(Ljava/lang/String;ZLcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CVRStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deviceId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean enabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private SDCardStatus sdCardStatus;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final SDCardDetectStatus sdCardDetectStatus;

    public CVRStatus(String deviceId, boolean z11, SDCardStatus sdCardStatus, SDCardDetectStatus sdCardDetectStatus) {
        j.h(deviceId, "deviceId");
        j.h(sdCardStatus, "sdCardStatus");
        j.h(sdCardDetectStatus, "sdCardDetectStatus");
        this.deviceId = deviceId;
        this.enabled = z11;
        this.sdCardStatus = sdCardStatus;
        this.sdCardDetectStatus = sdCardDetectStatus;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SDCardDetectStatus getSdCardDetectStatus() {
        return this.sdCardDetectStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SDCardStatus getSdCardStatus() {
        return this.sdCardStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CVRStatus)) {
            return false;
        }
        CVRStatus cVRStatus = (CVRStatus) other;
        return j.c(this.deviceId, cVRStatus.deviceId) && this.enabled == cVRStatus.enabled && this.sdCardStatus == cVRStatus.sdCardStatus && this.sdCardDetectStatus == cVRStatus.sdCardDetectStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = this.deviceId.hashCode() * 31;
        boolean z11 = this.enabled;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((((iHashCode + r12) * 31) + this.sdCardStatus.hashCode()) * 31) + this.sdCardDetectStatus.hashCode();
    }

    public String toString() {
        return "CVRStatus(deviceId=" + this.deviceId + ", enabled=" + this.enabled + ", sdCardStatus=" + this.sdCardStatus + ", sdCardDetectStatus=" + this.sdCardDetectStatus + ')';
    }
}
