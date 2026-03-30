package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006("}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HomePageDeviceInfo;", "", "deviceInfo", "Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "lastAlarmInfo", "Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;", "componentInfo", "Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "cameraHubSirenStatus", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;Lcom/tplink/libtapocameranetwork/model/CameraComponent;Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", "getCameraHubSirenStatus", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;", "setCameraHubSirenStatus", "(Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusResult;)V", "getComponentInfo", "()Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "setComponentInfo", "(Lcom/tplink/libtapocameranetwork/model/CameraComponent;)V", AbstractDevice.getDeviceInfo, "()Lcom/tplink/libtapocameranetwork/model/BasicInfo;", "setDeviceInfo", "(Lcom/tplink/libtapocameranetwork/model/BasicInfo;)V", "getLastAlarmInfo", "()Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;", "setLastAlarmInfo", "(Lcom/tplink/libtapocameranetwork/model/LastAlarmInfo;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HomePageDeviceInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult cameraHubSirenStatus;
    private CameraComponent componentInfo;
    private BasicInfo deviceInfo;
    private LastAlarmInfo lastAlarmInfo;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HomePageDeviceInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/HomePageDeviceInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<HomePageDeviceInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public HomePageDeviceInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            HomePageDeviceInfo homePageDeviceInfo = new HomePageDeviceInfo(null, null, null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_DEVICE_INFO.getValue())) {
                        homePageDeviceInfo.setDeviceInfo((BasicInfo) Model.typeCast(result, Module.DEVICE_INFO, Section.BASIC_INFO));
                    } else if (j.c(method, Method.GET_LAST_ALARM_INFO.getValue())) {
                        homePageDeviceInfo.setLastAlarmInfo((LastAlarmInfo) Model.typeCast(result, Module.SYSTEM, Section.LAST_ALARM_INFO));
                    } else if (j.c(method, Method.GET_APP_COMPONENT_LIST.getValue())) {
                        homePageDeviceInfo.setComponentInfo((CameraComponent) Model.typeCast(result, Module.APP_COMPONENT, Section.APP_COMPONENT_LIST));
                    } else if (j.c(method, Method.GET_SIREN_STATUS.getValue())) {
                        homePageDeviceInfo.setCameraHubSirenStatus((com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult) Model.typeCastJson(result, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult.class));
                    }
                }
            }
            return homePageDeviceInfo;
        }
    }

    public HomePageDeviceInfo(BasicInfo basicInfo, LastAlarmInfo lastAlarmInfo, CameraComponent cameraComponent, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult) {
        this.deviceInfo = basicInfo;
        this.lastAlarmInfo = lastAlarmInfo;
        this.componentInfo = cameraComponent;
        this.cameraHubSirenStatus = sirenStatusResult;
    }

    public static /* synthetic */ HomePageDeviceInfo copy$default(HomePageDeviceInfo homePageDeviceInfo, BasicInfo basicInfo, LastAlarmInfo lastAlarmInfo, CameraComponent cameraComponent, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            basicInfo = homePageDeviceInfo.deviceInfo;
        }
        if ((i11 & 2) != 0) {
            lastAlarmInfo = homePageDeviceInfo.lastAlarmInfo;
        }
        if ((i11 & 4) != 0) {
            cameraComponent = homePageDeviceInfo.componentInfo;
        }
        if ((i11 & 8) != 0) {
            sirenStatusResult = homePageDeviceInfo.cameraHubSirenStatus;
        }
        return homePageDeviceInfo.copy(basicInfo, lastAlarmInfo, cameraComponent, sirenStatusResult);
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
    public final CameraComponent getComponentInfo() {
        return this.componentInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult getCameraHubSirenStatus() {
        return this.cameraHubSirenStatus;
    }

    public final HomePageDeviceInfo copy(BasicInfo deviceInfo, LastAlarmInfo lastAlarmInfo, CameraComponent componentInfo, com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult cameraHubSirenStatus) {
        return new HomePageDeviceInfo(deviceInfo, lastAlarmInfo, componentInfo, cameraHubSirenStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomePageDeviceInfo)) {
            return false;
        }
        HomePageDeviceInfo homePageDeviceInfo = (HomePageDeviceInfo) other;
        return j.c(this.deviceInfo, homePageDeviceInfo.deviceInfo) && j.c(this.lastAlarmInfo, homePageDeviceInfo.lastAlarmInfo) && j.c(this.componentInfo, homePageDeviceInfo.componentInfo) && j.c(this.cameraHubSirenStatus, homePageDeviceInfo.cameraHubSirenStatus);
    }

    public final com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult getCameraHubSirenStatus() {
        return this.cameraHubSirenStatus;
    }

    public final CameraComponent getComponentInfo() {
        return this.componentInfo;
    }

    public final BasicInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final LastAlarmInfo getLastAlarmInfo() {
        return this.lastAlarmInfo;
    }

    public int hashCode() {
        BasicInfo basicInfo = this.deviceInfo;
        int iHashCode = (basicInfo == null ? 0 : basicInfo.hashCode()) * 31;
        LastAlarmInfo lastAlarmInfo = this.lastAlarmInfo;
        int iHashCode2 = (iHashCode + (lastAlarmInfo == null ? 0 : lastAlarmInfo.hashCode())) * 31;
        CameraComponent cameraComponent = this.componentInfo;
        int iHashCode3 = (iHashCode2 + (cameraComponent == null ? 0 : cameraComponent.hashCode())) * 31;
        com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult = this.cameraHubSirenStatus;
        return iHashCode3 + (sirenStatusResult != null ? sirenStatusResult.hashCode() : 0);
    }

    public final void setCameraHubSirenStatus(com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult sirenStatusResult) {
        this.cameraHubSirenStatus = sirenStatusResult;
    }

    public final void setComponentInfo(CameraComponent cameraComponent) {
        this.componentInfo = cameraComponent;
    }

    public final void setDeviceInfo(BasicInfo basicInfo) {
        this.deviceInfo = basicInfo;
    }

    public final void setLastAlarmInfo(LastAlarmInfo lastAlarmInfo) {
        this.lastAlarmInfo = lastAlarmInfo;
    }

    public String toString() {
        return "HomePageDeviceInfo(deviceInfo=" + this.deviceInfo + ", lastAlarmInfo=" + this.lastAlarmInfo + ", componentInfo=" + this.componentInfo + ", cameraHubSirenStatus=" + this.cameraHubSirenStatus + ')';
    }
}
