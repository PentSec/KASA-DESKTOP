package com.tplink.libtpnetwork.IoTNetwork.bean.sub.params;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoubleClickInfoBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001b\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "", PreviewAudio.AUDIO_ENABLE, "", "interval", "", "(ZLjava/lang/Integer;)V", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "(Z)V", "getInterval", "()Ljava/lang/Integer;", "setInterval", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/params/DoubleClickInfoBean;", "equals", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DoubleClickInfoBean {
    public static final int DEFAULT_INTERVAL = 500;
    private boolean enable;
    private Integer interval;

    public DoubleClickInfoBean(boolean z11) {
        this(z11, null, 2, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DoubleClickInfoBean copy$default(DoubleClickInfoBean doubleClickInfoBean, boolean z11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = doubleClickInfoBean.enable;
        }
        if ((i11 & 2) != 0) {
            num = doubleClickInfoBean.interval;
        }
        return doubleClickInfoBean.copy(z11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getInterval() {
        return this.interval;
    }

    public final DoubleClickInfoBean copy(boolean enable, Integer interval) {
        return new DoubleClickInfoBean(enable, interval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoubleClickInfoBean)) {
            return false;
        }
        DoubleClickInfoBean doubleClickInfoBean = (DoubleClickInfoBean) other;
        return this.enable == doubleClickInfoBean.enable && j.c(this.interval, doubleClickInfoBean.interval);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Integer getInterval() {
        return this.interval;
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
        Integer num = this.interval;
        return i11 + (num == null ? 0 : num.hashCode());
    }

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public final void setInterval(Integer num) {
        this.interval = num;
    }

    public String toString() {
        return "DoubleClickInfoBean(enable=" + this.enable + ", interval=" + this.interval + ')';
    }

    public DoubleClickInfoBean(boolean z11, Integer num) {
        this.enable = z11;
        this.interval = num;
    }

    public /* synthetic */ DoubleClickInfoBean(boolean z11, Integer num, int i11, f fVar) {
        this(z11, (i11 & 2) != 0 ? null : num);
    }
}
