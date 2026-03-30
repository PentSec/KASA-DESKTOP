package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;

/* JADX INFO: compiled from: TempHumidityAlertMainSwitchBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TempHumidityAlertMainSwitchBean;", "", PreviewAudio.AUDIO_ENABLE, "", "(Z)V", AbstractCamera.getEnable, "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TempHumidityAlertMainSwitchBean {
    private final boolean enable;

    public TempHumidityAlertMainSwitchBean(boolean z11) {
        this.enable = z11;
    }

    public static /* synthetic */ TempHumidityAlertMainSwitchBean copy$default(TempHumidityAlertMainSwitchBean tempHumidityAlertMainSwitchBean, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = tempHumidityAlertMainSwitchBean.enable;
        }
        return tempHumidityAlertMainSwitchBean.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final TempHumidityAlertMainSwitchBean copy(boolean enable) {
        return new TempHumidityAlertMainSwitchBean(enable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TempHumidityAlertMainSwitchBean) && this.enable == ((TempHumidityAlertMainSwitchBean) other).enable;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        boolean z11 = this.enable;
        if (z11) {
            return 1;
        }
        return z11 ? 1 : 0;
    }

    public String toString() {
        return "TempHumidityAlertMainSwitchBean(enable=" + this.enable + ')';
    }
}
