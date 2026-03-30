package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.device.AbstractDevice;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CBU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003Ji\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020BHÖ\u0001R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006D"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmMultiInfo;", "", "deviceInfo", "Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "lastAlarmInfo", "Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;", "upnpInfo", "Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", "upnpStatus", "Lcom/tplink/libtapocameranetwork/model/UpnpStatus;", "upnpCommStatus", "Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;", "pubIp", "Lcom/tplink/libtapocameranetwork/model/PubIp;", "upnpPsk", "Lcom/tplink/libtapocameranetwork/model/UpnpPsk;", "cameraHubSirenStatus", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;Lcom/tplink/libtapocameranetwork/model/UpnpInfo;Lcom/tplink/libtapocameranetwork/model/UpnpStatus;Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;Lcom/tplink/libtapocameranetwork/model/PubIp;Lcom/tplink/libtapocameranetwork/model/UpnpPsk;Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", "getCameraHubSirenStatus", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "setCameraHubSirenStatus", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", AbstractDevice.getDeviceInfo, "()Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "setDeviceInfo", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;)V", "getLastAlarmInfo", "()Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;", "setLastAlarmInfo", "(Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;)V", AbstractCamera.getPubIp, "()Lcom/tplink/libtapocameranetwork/model/PubIp;", "setPubIp", "(Lcom/tplink/libtapocameranetwork/model/PubIp;)V", AbstractCamera.getUpnpCommStatus, "()Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;", AbstractCamera.setUpnpCommStatus, "(Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;)V", AbstractCamera.getUpnpInfo, "()Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", AbstractCamera.setUpnpInfo, "(Lcom/tplink/libtapocameranetwork/model/UpnpInfo;)V", "getUpnpPsk", "()Lcom/tplink/libtapocameranetwork/model/UpnpPsk;", "setUpnpPsk", "(Lcom/tplink/libtapocameranetwork/model/UpnpPsk;)V", AbstractCamera.getUpnpStatus, "()Lcom/tplink/libtapocameranetwork/model/UpnpStatus;", "setUpnpStatus", "(Lcom/tplink/libtapocameranetwork/model/UpnpStatus;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AlarmMultiInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult cameraHubSirenStatus;
    private BasicInfo deviceInfo;
    private LastAlarmInfo lastAlarmInfo;
    private PubIp pubIp;
    private UpnpCommStatus upnpCommStatus;
    private UpnpInfo upnpInfo;
    private UpnpPsk upnpPsk;
    private UpnpStatus upnpStatus;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmMultiInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/AlarmMultiInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<AlarmMultiInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public AlarmMultiInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            AlarmMultiInfo alarmMultiInfo = new AlarmMultiInfo(null, null, null, null, null, null, null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_DEVICE_INFO.getValue())) {
                        alarmMultiInfo.setDeviceInfo((BasicInfo) Model.typeCast(result, Module.DEVICE_INFO, Section.BASIC_INFO));
                    } else if (j.c(method, Method.GET_LAST_ALARM_INFO.getValue())) {
                        alarmMultiInfo.setLastAlarmInfo((LastAlarmInfo) Model.typeCast(result, Module.SYSTEM, Section.LAST_ALARM_INFO));
                    } else if (j.c(method, Method.GET_UPNP_INFO.getValue())) {
                        alarmMultiInfo.setUpnpInfo((UpnpInfo) Model.typeCast(result, Module.UPNPC, Section.UPNPC_INFO));
                    } else if (j.c(method, Method.GET_UPNP_STATUS.getValue())) {
                        alarmMultiInfo.setUpnpStatus(new UpnpStatus(result));
                    } else if (j.c(method, Method.GET_UPNP_COMM_STATUS.getValue())) {
                        alarmMultiInfo.setUpnpCommStatus((UpnpCommStatus) Model.typeCast(result, Module.UPNPC, Section.COMMUNICATE));
                    } else if (j.c(method, Method.GET_PUB_IP.getValue())) {
                        alarmMultiInfo.setPubIp((PubIp) Model.typeCast(result, Module.UPNPC, Section.PUB_IP));
                    } else if (j.c(method, Method.GET_UPNP_PSK.getValue())) {
                        if ((!result.getWrapperList().isEmpty()) && result.getWrapperList().get(0).getData() != null) {
                            alarmMultiInfo.setUpnpPsk((UpnpPsk) xc0.b.b(String.valueOf(result.getWrapperList().get(0).getData()), UpnpPsk.class));
                        }
                    } else if (j.c(method, Method.GET_SIREN_STATUS.getValue())) {
                        alarmMultiInfo.setCameraHubSirenStatus((com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult) Model.typeCastJson(result, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult.class));
                    }
                }
            }
            return alarmMultiInfo;
        }
    }

    public AlarmMultiInfo(BasicInfo basicInfo, LastAlarmInfo lastAlarmInfo, UpnpInfo upnpInfo, UpnpStatus upnpStatus, UpnpCommStatus upnpCommStatus, PubIp pubIp, UpnpPsk upnpPsk, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult) {
        this.deviceInfo = basicInfo;
        this.lastAlarmInfo = lastAlarmInfo;
        this.upnpInfo = upnpInfo;
        this.upnpStatus = upnpStatus;
        this.upnpCommStatus = upnpCommStatus;
        this.pubIp = pubIp;
        this.upnpPsk = upnpPsk;
        this.cameraHubSirenStatus = sirenStatusResult;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BasicInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LastAlarmInfo getLastAlarmInfo() {
        return this.lastAlarmInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UpnpStatus getUpnpStatus() {
        return this.upnpStatus;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpnpCommStatus getUpnpCommStatus() {
        return this.upnpCommStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PubIp getPubIp() {
        return this.pubIp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UpnpPsk getUpnpPsk() {
        return this.upnpPsk;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult getCameraHubSirenStatus() {
        return this.cameraHubSirenStatus;
    }

    public final AlarmMultiInfo copy(BasicInfo deviceInfo, LastAlarmInfo lastAlarmInfo, UpnpInfo upnpInfo, UpnpStatus upnpStatus, UpnpCommStatus upnpCommStatus, PubIp pubIp, UpnpPsk upnpPsk, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult cameraHubSirenStatus) {
        return new AlarmMultiInfo(deviceInfo, lastAlarmInfo, upnpInfo, upnpStatus, upnpCommStatus, pubIp, upnpPsk, cameraHubSirenStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlarmMultiInfo)) {
            return false;
        }
        AlarmMultiInfo alarmMultiInfo = (AlarmMultiInfo) other;
        return j.c(this.deviceInfo, alarmMultiInfo.deviceInfo) && j.c(this.lastAlarmInfo, alarmMultiInfo.lastAlarmInfo) && j.c(this.upnpInfo, alarmMultiInfo.upnpInfo) && j.c(this.upnpStatus, alarmMultiInfo.upnpStatus) && j.c(this.upnpCommStatus, alarmMultiInfo.upnpCommStatus) && j.c(this.pubIp, alarmMultiInfo.pubIp) && j.c(this.upnpPsk, alarmMultiInfo.upnpPsk) && j.c(this.cameraHubSirenStatus, alarmMultiInfo.cameraHubSirenStatus);
    }

    public final com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult getCameraHubSirenStatus() {
        return this.cameraHubSirenStatus;
    }

    public final BasicInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final LastAlarmInfo getLastAlarmInfo() {
        return this.lastAlarmInfo;
    }

    public final PubIp getPubIp() {
        return this.pubIp;
    }

    public final UpnpCommStatus getUpnpCommStatus() {
        return this.upnpCommStatus;
    }

    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    public final UpnpPsk getUpnpPsk() {
        return this.upnpPsk;
    }

    public final UpnpStatus getUpnpStatus() {
        return this.upnpStatus;
    }

    public int hashCode() {
        BasicInfo basicInfo = this.deviceInfo;
        int iHashCode = (basicInfo == null ? 0 : basicInfo.hashCode()) * 31;
        LastAlarmInfo lastAlarmInfo = this.lastAlarmInfo;
        int iHashCode2 = (iHashCode + (lastAlarmInfo == null ? 0 : lastAlarmInfo.hashCode())) * 31;
        UpnpInfo upnpInfo = this.upnpInfo;
        int iHashCode3 = (iHashCode2 + (upnpInfo == null ? 0 : upnpInfo.hashCode())) * 31;
        UpnpStatus upnpStatus = this.upnpStatus;
        int iHashCode4 = (iHashCode3 + (upnpStatus == null ? 0 : upnpStatus.hashCode())) * 31;
        UpnpCommStatus upnpCommStatus = this.upnpCommStatus;
        int iHashCode5 = (iHashCode4 + (upnpCommStatus == null ? 0 : upnpCommStatus.hashCode())) * 31;
        PubIp pubIp = this.pubIp;
        int iHashCode6 = (iHashCode5 + (pubIp == null ? 0 : pubIp.hashCode())) * 31;
        UpnpPsk upnpPsk = this.upnpPsk;
        int iHashCode7 = (iHashCode6 + (upnpPsk == null ? 0 : upnpPsk.hashCode())) * 31;
        com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult = this.cameraHubSirenStatus;
        return iHashCode7 + (sirenStatusResult != null ? sirenStatusResult.hashCode() : 0);
    }

    public final void setCameraHubSirenStatus(com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult) {
        this.cameraHubSirenStatus = sirenStatusResult;
    }

    public final void setDeviceInfo(BasicInfo basicInfo) {
        this.deviceInfo = basicInfo;
    }

    public final void setLastAlarmInfo(LastAlarmInfo lastAlarmInfo) {
        this.lastAlarmInfo = lastAlarmInfo;
    }

    public final void setPubIp(PubIp pubIp) {
        this.pubIp = pubIp;
    }

    public final void setUpnpCommStatus(UpnpCommStatus upnpCommStatus) {
        this.upnpCommStatus = upnpCommStatus;
    }

    public final void setUpnpInfo(UpnpInfo upnpInfo) {
        this.upnpInfo = upnpInfo;
    }

    public final void setUpnpPsk(UpnpPsk upnpPsk) {
        this.upnpPsk = upnpPsk;
    }

    public final void setUpnpStatus(UpnpStatus upnpStatus) {
        this.upnpStatus = upnpStatus;
    }

    public String toString() {
        return "AlarmMultiInfo(deviceInfo=" + this.deviceInfo + ", lastAlarmInfo=" + this.lastAlarmInfo + ", upnpInfo=" + this.upnpInfo + ", upnpStatus=" + this.upnpStatus + ", upnpCommStatus=" + this.upnpCommStatus + ", pubIp=" + this.pubIp + ", upnpPsk=" + this.upnpPsk + ", cameraHubSirenStatus=" + this.cameraHubSirenStatus + ')';
    }
}
