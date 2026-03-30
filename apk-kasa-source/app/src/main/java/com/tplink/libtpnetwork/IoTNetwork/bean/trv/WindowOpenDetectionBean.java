package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: WindowOpenDetectionBean.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0010JD\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0005HÖ\u0001R&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "", PreviewAudio.AUDIO_ENABLE, "", "detectedAction", "", "contactSensorList", "", "delayTime", "", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)V", "getContactSensorList", "()Ljava/util/List;", "setContactSensorList", "(Ljava/util/List;)V", "getDelayTime", "()Ljava/lang/Integer;", "setDelayTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDetectedAction", "()Ljava/lang/String;", "setDetectedAction", "(Ljava/lang/String;)V", AbstractCamera.getEnable, "()Ljava/lang/Boolean;", AbstractCamera.setEnable, "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "equals", "other", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WindowOpenDetectionBean {
    public static final String NOTIFICATION_ONLY = "notification_only";
    public static final String NOTIFICATION_SHUTOFF = "notification_shutoff";
    public static final String SHUTOFF_ONLY = "shutoff_only";

    @c("contact_sensor_list")
    private List<String> contactSensorList;

    @c("delay_time")
    private Integer delayTime;

    @c("detected_action")
    private String detectedAction;
    private Boolean enable;

    public WindowOpenDetectionBean(Boolean bool, String str, List<String> list, Integer num) {
        this.enable = bool;
        this.detectedAction = str;
        this.contactSensorList = list;
        this.delayTime = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WindowOpenDetectionBean copy$default(WindowOpenDetectionBean windowOpenDetectionBean, Boolean bool, String str, List list, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = windowOpenDetectionBean.enable;
        }
        if ((i11 & 2) != 0) {
            str = windowOpenDetectionBean.detectedAction;
        }
        if ((i11 & 4) != 0) {
            list = windowOpenDetectionBean.contactSensorList;
        }
        if ((i11 & 8) != 0) {
            num = windowOpenDetectionBean.delayTime;
        }
        return windowOpenDetectionBean.copy(bool, str, list, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetectedAction() {
        return this.detectedAction;
    }

    public final List<String> component3() {
        return this.contactSensorList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDelayTime() {
        return this.delayTime;
    }

    public final WindowOpenDetectionBean copy(Boolean enable, String detectedAction, List<String> contactSensorList, Integer delayTime) {
        return new WindowOpenDetectionBean(enable, detectedAction, contactSensorList, delayTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WindowOpenDetectionBean)) {
            return false;
        }
        WindowOpenDetectionBean windowOpenDetectionBean = (WindowOpenDetectionBean) other;
        return j.c(this.enable, windowOpenDetectionBean.enable) && j.c(this.detectedAction, windowOpenDetectionBean.detectedAction) && j.c(this.contactSensorList, windowOpenDetectionBean.contactSensorList) && j.c(this.delayTime, windowOpenDetectionBean.delayTime);
    }

    public final List<String> getContactSensorList() {
        return this.contactSensorList;
    }

    public final Integer getDelayTime() {
        return this.delayTime;
    }

    public final String getDetectedAction() {
        return this.detectedAction;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.detectedAction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.contactSensorList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.delayTime;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setContactSensorList(List<String> list) {
        this.contactSensorList = list;
    }

    public final void setDelayTime(Integer num) {
        this.delayTime = num;
    }

    public final void setDetectedAction(String str) {
        this.detectedAction = str;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public String toString() {
        return "WindowOpenDetectionBean(enable=" + this.enable + ", detectedAction=" + this.detectedAction + ", contactSensorList=" + this.contactSensorList + ", delayTime=" + this.delayTime + ')';
    }

    public /* synthetic */ WindowOpenDetectionBean(Boolean bool, String str, List list, Integer num, int i11, f fVar) {
        this(bool, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : list, num);
    }
}
