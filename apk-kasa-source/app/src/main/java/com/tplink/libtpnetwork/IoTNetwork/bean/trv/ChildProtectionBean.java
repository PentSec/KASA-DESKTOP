package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChildProtectionBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ChildProtectionBean;", "", PreviewAudio.AUDIO_ENABLE, "", "(Z)V", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildProtectionBean {
    private boolean enable;

    public ChildProtectionBean(boolean z11) {
        this.enable = z11;
    }

    public static /* synthetic */ ChildProtectionBean copy$default(ChildProtectionBean childProtectionBean, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = childProtectionBean.enable;
        }
        return childProtectionBean.copy(z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    public final ChildProtectionBean copy(boolean enable) {
        return new ChildProtectionBean(enable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ChildProtectionBean) && this.enable == ((ChildProtectionBean) other).enable;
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

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public String toString() {
        return "ChildProtectionBean(enable=" + this.enable + ')';
    }
}
