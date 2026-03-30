package com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: AutoOffModels.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffConfig;", "", PreviewAudio.AUDIO_ENABLE, "", "delayMin", "", "(ZI)V", "getDelayMin", "()I", "setDelayMin", "(I)V", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "(Z)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AutoOffConfig {
    public static final int DEFAULT_DELAY_MIN = 120;

    @c("delay_min")
    private int delayMin;
    private boolean enable;

    public AutoOffConfig(boolean z11, int i11) {
        this.enable = z11;
        this.delayMin = i11;
    }

    public static /* synthetic */ AutoOffConfig copy$default(AutoOffConfig autoOffConfig, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = autoOffConfig.enable;
        }
        if ((i12 & 2) != 0) {
            i11 = autoOffConfig.delayMin;
        }
        return autoOffConfig.copy(z11, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDelayMin() {
        return this.delayMin;
    }

    public final AutoOffConfig copy(boolean enable, int delayMin) {
        return new AutoOffConfig(enable, delayMin);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoOffConfig)) {
            return false;
        }
        AutoOffConfig autoOffConfig = (AutoOffConfig) other;
        return this.enable == autoOffConfig.enable && this.delayMin == autoOffConfig.delayMin;
    }

    public final int getDelayMin() {
        return this.delayMin;
    }

    public final boolean getEnable() {
        return this.enable;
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
        return (r02 * 31) + Integer.hashCode(this.delayMin);
    }

    public final void setDelayMin(int i11) {
        this.delayMin = i11;
    }

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public String toString() {
        return "AutoOffConfig(enable=" + this.enable + ", delayMin=" + this.delayMin + ')';
    }
}
