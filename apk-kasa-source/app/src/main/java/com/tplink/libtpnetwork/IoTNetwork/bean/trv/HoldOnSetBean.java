package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: HoldOnBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnSetBean;", "", PreviewAudio.AUDIO_ENABLE, "", "holdOnTime", "", "(ZLjava/lang/Integer;)V", AbstractCamera.getEnable, "()Z", "getHoldOnTime", "()Ljava/lang/Integer;", "setHoldOnTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/HoldOnSetBean;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HoldOnSetBean {

    @c(PreviewAudio.AUDIO_ENABLE)
    private final boolean enable;

    @c("hold_on_time")
    private Integer holdOnTime;

    public HoldOnSetBean(boolean z11, Integer num) {
        this.enable = z11;
        this.holdOnTime = num;
    }

    public static /* synthetic */ HoldOnSetBean copy$default(HoldOnSetBean holdOnSetBean, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = holdOnSetBean.enable;
        }
        if ((i11 & 2) != 0) {
            num = holdOnSetBean.holdOnTime;
        }
        return holdOnSetBean.copy(z11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHoldOnTime() {
        return this.holdOnTime;
    }

    public final HoldOnSetBean copy(boolean enable, Integer holdOnTime) {
        return new HoldOnSetBean(enable, holdOnTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HoldOnSetBean)) {
            return false;
        }
        HoldOnSetBean holdOnSetBean = (HoldOnSetBean) other;
        return this.enable == holdOnSetBean.enable && j.c(this.holdOnTime, holdOnSetBean.holdOnTime);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Integer getHoldOnTime() {
        return this.holdOnTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.enable;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        Integer num = this.holdOnTime;
        return i11 + (num == null ? 0 : num.hashCode());
    }

    public final void setHoldOnTime(Integer num) {
        this.holdOnTime = num;
    }

    public String toString() {
        return "HoldOnSetBean(enable=" + this.enable + ", holdOnTime=" + this.holdOnTime + ')';
    }

    public /* synthetic */ HoldOnSetBean(boolean z11, Integer num, int i11, f fVar) {
        this(z11, (i11 & 2) != 0 ? null : num);
    }
}
