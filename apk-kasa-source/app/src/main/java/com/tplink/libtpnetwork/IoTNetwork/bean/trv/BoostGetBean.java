package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: BoostBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoostGetBean;", "", PreviewAudio.AUDIO_ENABLE, "", "boostTime", "", "boostEndTime", "", "(ZIJ)V", "getBoostEndTime", "()J", "getBoostTime", "()I", AbstractCamera.getEnable, "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BoostGetBean {

    @c("boost_remain_time")
    private final long boostEndTime;

    @c("boost_time")
    private final int boostTime;

    @c(PreviewAudio.AUDIO_ENABLE)
    private final boolean enable;

    public BoostGetBean(boolean z11, int i11, long j11) {
        this.enable = z11;
        this.boostTime = i11;
        this.boostEndTime = j11;
    }

    public static /* synthetic */ BoostGetBean copy$default(BoostGetBean boostGetBean, boolean z11, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = boostGetBean.enable;
        }
        if ((i12 & 2) != 0) {
            i11 = boostGetBean.boostTime;
        }
        if ((i12 & 4) != 0) {
            j11 = boostGetBean.boostEndTime;
        }
        return boostGetBean.copy(z11, i11, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBoostTime() {
        return this.boostTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getBoostEndTime() {
        return this.boostEndTime;
    }

    public final BoostGetBean copy(boolean enable, int boostTime, long boostEndTime) {
        return new BoostGetBean(enable, boostTime, boostEndTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoostGetBean)) {
            return false;
        }
        BoostGetBean boostGetBean = (BoostGetBean) other;
        return this.enable == boostGetBean.enable && this.boostTime == boostGetBean.boostTime && this.boostEndTime == boostGetBean.boostEndTime;
    }

    public final long getBoostEndTime() {
        return this.boostEndTime;
    }

    public final int getBoostTime() {
        return this.boostTime;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z11 = this.enable;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (((r02 * 31) + Integer.hashCode(this.boostTime)) * 31) + Long.hashCode(this.boostEndTime);
    }

    public String toString() {
        return "BoostGetBean(enable=" + this.enable + ", boostTime=" + this.boostTime + ", boostEndTime=" + this.boostEndTime + ')';
    }
}
