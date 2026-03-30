package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ShutdownInfoBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\fJH\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010(\u001a\u0004\u0018\u00010)J\t\u0010*\u001a\u00020\bHÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006,"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "", PreviewAudio.AUDIO_ENABLE, "", RtspHeaders.Values.MODE, "", "anti_clogging_enable", "anti_clogging_day", "", "anti_clogging_min", "(ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getAnti_clogging_day", "()Ljava/lang/Integer;", "setAnti_clogging_day", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getAnti_clogging_enable", "()Ljava/lang/Boolean;", "setAnti_clogging_enable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAnti_clogging_min", "setAnti_clogging_min", AbstractCamera.getEnable, "()Z", AbstractCamera.setEnable, "(Z)V", AbstractSmartPlug.getMode, "()Ljava/lang/String;", AbstractSmartPlug.setMode, "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "equals", "other", "getEnumMode", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ShutdownInfoBean {
    private Integer anti_clogging_day;
    private Boolean anti_clogging_enable;
    private Integer anti_clogging_min;
    private boolean enable;
    private String mode;

    public ShutdownInfoBean(boolean z11, String str, Boolean bool, Integer num, Integer num2) {
        this.enable = z11;
        this.mode = str;
        this.anti_clogging_enable = bool;
        this.anti_clogging_day = num;
        this.anti_clogging_min = num2;
    }

    public static /* synthetic */ ShutdownInfoBean copy$default(ShutdownInfoBean shutdownInfoBean, boolean z11, String str, Boolean bool, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = shutdownInfoBean.enable;
        }
        if ((i11 & 2) != 0) {
            str = shutdownInfoBean.mode;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            bool = shutdownInfoBean.anti_clogging_enable;
        }
        Boolean bool2 = bool;
        if ((i11 & 8) != 0) {
            num = shutdownInfoBean.anti_clogging_day;
        }
        Integer num3 = num;
        if ((i11 & 16) != 0) {
            num2 = shutdownInfoBean.anti_clogging_min;
        }
        return shutdownInfoBean.copy(z11, str2, bool2, num3, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAnti_clogging_enable() {
        return this.anti_clogging_enable;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getAnti_clogging_day() {
        return this.anti_clogging_day;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAnti_clogging_min() {
        return this.anti_clogging_min;
    }

    public final ShutdownInfoBean copy(boolean enable, String mode, Boolean anti_clogging_enable, Integer anti_clogging_day, Integer anti_clogging_min) {
        return new ShutdownInfoBean(enable, mode, anti_clogging_enable, anti_clogging_day, anti_clogging_min);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShutdownInfoBean)) {
            return false;
        }
        ShutdownInfoBean shutdownInfoBean = (ShutdownInfoBean) other;
        return this.enable == shutdownInfoBean.enable && j.c(this.mode, shutdownInfoBean.mode) && j.c(this.anti_clogging_enable, shutdownInfoBean.anti_clogging_enable) && j.c(this.anti_clogging_day, shutdownInfoBean.anti_clogging_day) && j.c(this.anti_clogging_min, shutdownInfoBean.anti_clogging_min);
    }

    public final Integer getAnti_clogging_day() {
        return this.anti_clogging_day;
    }

    public final Boolean getAnti_clogging_enable() {
        return this.anti_clogging_enable;
    }

    public final Integer getAnti_clogging_min() {
        return this.anti_clogging_min;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final EnumShutdownMode getEnumMode() {
        for (EnumShutdownMode enumShutdownMode : EnumShutdownMode.values()) {
            if (j.c(enumShutdownMode.getValue(), this.mode)) {
                return enumShutdownMode;
            }
        }
        return null;
    }

    public final String getMode() {
        return this.mode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z11 = this.enable;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        String str = this.mode;
        int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.anti_clogging_enable;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.anti_clogging_day;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.anti_clogging_min;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setAnti_clogging_day(Integer num) {
        this.anti_clogging_day = num;
    }

    public final void setAnti_clogging_enable(Boolean bool) {
        this.anti_clogging_enable = bool;
    }

    public final void setAnti_clogging_min(Integer num) {
        this.anti_clogging_min = num;
    }

    public final void setEnable(boolean z11) {
        this.enable = z11;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public String toString() {
        return "ShutdownInfoBean(enable=" + this.enable + ", mode=" + this.mode + ", anti_clogging_enable=" + this.anti_clogging_enable + ", anti_clogging_day=" + this.anti_clogging_day + ", anti_clogging_min=" + this.anti_clogging_min + ')';
    }
}
