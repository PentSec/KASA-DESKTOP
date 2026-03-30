package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\u001c\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\n2\u0006\u0010!\u001a\u00020\"J\t\u0010%\u001a\u00020 HÖ\u0001J\u0006\u0010&\u001a\u00020\nJ\u0006\u0010'\u001a\u00020\nJ\u0006\u0010(\u001a\u00020\nJ\u0006\u0010)\u001a\u00020\nJ\u0006\u0010*\u001a\u00020\nJ\u0006\u0010+\u001a\u00020\nJ\u0006\u0010,\u001a\u00020\nJ\u0006\u0010-\u001a\u00020\nJ\u0006\u0010.\u001a\u00020\nJ\u0006\u0010/\u001a\u00020\nJ\u0006\u00100\u001a\u00020\nJ\u0006\u00101\u001a\u00020\nJ\u0006\u00102\u001a\u00020\nJ\u0006\u00103\u001a\u00020\nJ\u0006\u00104\u001a\u00020\nJ\u0006\u00105\u001a\u00020\nJ\u0006\u00106\u001a\u00020\nJ\u0006\u00107\u001a\u00020\nJ\u0006\u00108\u001a\u00020\nJ\u0006\u00109\u001a\u00020\nJ\u0006\u0010:\u001a\u00020\nJ\u0006\u0010;\u001a\u00020\nJ\u0006\u0010<\u001a\u00020\nJ\u0006\u0010=\u001a\u00020\nJ\u0006\u0010>\u001a\u00020\nJ\u0006\u0010?\u001a\u00020\nJ\u0006\u0010@\u001a\u00020\nJ\u0006\u0010A\u001a\u00020\nJ\u0006\u0010B\u001a\u00020\nJ\u0006\u0010C\u001a\u00020\nJ\u0006\u0010D\u001a\u00020\nJ\u0006\u0010E\u001a\u00020\nJ\u0006\u0010F\u001a\u00020\nJ\u0006\u0010G\u001a\u00020\nJ\u0006\u0010H\u001a\u00020\nJ\u0006\u0010I\u001a\u00020\nJ\u0006\u0010J\u001a\u00020\nJ\u0006\u0010K\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\u0006\u0010M\u001a\u00020\nJ\u0006\u0010N\u001a\u00020\nJ\u0006\u0010O\u001a\u00020\nJ\u0006\u0010P\u001a\u00020\nJ\u0006\u0010Q\u001a\u00020\nJ\u0006\u0010R\u001a\u00020\nJ\u0006\u0010S\u001a\u00020\nJ\u0006\u0010T\u001a\u00020\nJ\u0006\u0010U\u001a\u00020\nJ\u0006\u0010V\u001a\u00020\nJ\u0006\u0010W\u001a\u00020\nJ\u0006\u0010X\u001a\u00020\nJ\u0006\u0010Y\u001a\u00020\nJ\u0006\u0010Z\u001a\u00020\nJ\u0006\u0010[\u001a\u00020\nJ\u0006\u0010\\\u001a\u00020\nJ\u0006\u0010]\u001a\u00020\nJ\u0006\u0010^\u001a\u00020\nJ\u0006\u0010_\u001a\u00020\nJ\u0006\u0010`\u001a\u00020\nJ\u0006\u0010a\u001a\u00020\nJ\u0006\u0010b\u001a\u00020\nJ\u0006\u0010c\u001a\u00020\nJ\u0006\u0010d\u001a\u00020\nJ\u0006\u0010e\u001a\u00020\nJ\u0006\u0010f\u001a\u00020\nJ\t\u0010g\u001a\u00020hHÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006i"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CameraComponent;", "", "componentList", "Ljava/util/ArrayList;", "Lcom/tplink/libtapocameranetwork/model/ComponentBean;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getComponentList", "()Ljava/util/ArrayList;", "supportAdapterMode", "", "getSupportAdapterMode", "()Z", "setSupportAdapterMode", "(Z)V", "supportBatteryUseTime", "getSupportBatteryUseTime", "setSupportBatteryUseTime", "supportChargingPrivacyMode", "getSupportChargingPrivacyMode", "setSupportChargingPrivacyMode", "supportInfLampType", "getSupportInfLampType", "setSupportInfLampType", "supportUseBatteryWhileCharging", "getSupportUseBatteryWhileCharging", "setSupportUseBatteryWhileCharging", "component1", "copy", "equals", "other", "getComponent", "", "type", "Lcom/tplink/libtapocameranetwork/model/ComponentType;", "hasBatteryComponent", "hasComponent", "hashCode", "isBatCamera", "isBatteryV1", "isSupportAlarmDetection", "isSupportAntiTheft", "isSupportAudioV3", "isSupportBabyCry", "isSupportBarkDetection", "isSupportBatCamAlarm", "isSupportBatCamAlarmConnectHub", "isSupportBatCamNodeRelay", "isSupportBatCamP2PNeedEnd", "isSupportBatCamPreRelay", "isSupportBatteryV2", "isSupportCameraAlarm", "isSupportCameraAlarmV2", "isSupportCheckDetectEventState", "isSupportDetectionSensitivityRange", "isSupportDnSwitchMode", "isSupportDoorbellNightVision", "isSupportExpressDetection", "isSupportFirmware", "isSupportFloodLight", "isSupportForceWhitelampStatus", "isSupportFwAutoUpdate", "isSupportGlassDetection", "isSupportHprDetection", "isSupportInfLamp", "isSupportInfLampType", "isSupportIntrusionDetection", "isSupportIoTCloud", "isSupportLightFrequency", "isSupportLightFrequencyCapability", "isSupportLineCrossingDetection", "isSupportMarkerBox", "isSupportMeowDetection", "isSupportMsgPush", "isSupportMsgPushV3", "isSupportNightVision", "isSupportOsdLogo", "isSupportPackageDetection", "isSupportPanoramic", "isSupportPatrol", "isSupportPersonDetection", "isSupportPersonDetectionSensitivityRange", "isSupportPersonEnhanced", "isSupportPetDetection", "isSupportPreWakeUp", "isSupportQuickResponse", "isSupportRecordDownload", "isSupportRing", "isSupportSmartLightNight", "isSupportSnapshot", "isSupportSubscriptionService", "isSupportSystemComponent", "isSupportTamperDetection", "isSupportUpnp", "isSupportUtcDst", "isSupportVehicleDetection", "isSupportVideoQuality", "isSupportVideoQualityChange", "isSupportVideoUpperV2", "isSupportVideoUpperV3", "isSupportWakeUp", "isSupportWhiteLampConfig", "isSupportWhitelampStatusV3", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CameraComponent {

    @z3.c("app_component_list")
    private final ArrayList<ComponentBean> componentList;
    private boolean supportAdapterMode;
    private boolean supportBatteryUseTime;
    private boolean supportChargingPrivacyMode;
    private boolean supportInfLampType;
    private boolean supportUseBatteryWhileCharging;

    public CameraComponent(ArrayList<ComponentBean> componentList) {
        j.h(componentList, "componentList");
        this.componentList = componentList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CameraComponent copy$default(CameraComponent cameraComponent, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = cameraComponent.componentList;
        }
        return cameraComponent.copy(arrayList);
    }

    public final ArrayList<ComponentBean> component1() {
        return this.componentList;
    }

    public final CameraComponent copy(ArrayList<ComponentBean> componentList) {
        j.h(componentList, "componentList");
        return new CameraComponent(componentList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CameraComponent) && j.c(this.componentList, ((CameraComponent) other).componentList);
    }

    public final int getComponent(ComponentType type) {
        j.h(type, "type");
        for (ComponentBean componentBean : this.componentList) {
            if (type == ComponentType.fromComponentName(componentBean.getName())) {
                return componentBean.getVersion();
            }
        }
        return -1;
    }

    public final ArrayList<ComponentBean> getComponentList() {
        return this.componentList;
    }

    public final boolean getSupportAdapterMode() {
        return this.supportAdapterMode;
    }

    public final boolean getSupportBatteryUseTime() {
        return this.supportBatteryUseTime;
    }

    public final boolean getSupportChargingPrivacyMode() {
        return this.supportChargingPrivacyMode;
    }

    public final boolean getSupportInfLampType() {
        return this.supportInfLampType;
    }

    public final boolean getSupportUseBatteryWhileCharging() {
        return this.supportUseBatteryWhileCharging;
    }

    public final boolean hasBatteryComponent() {
        return hasComponent(ComponentType.BATTERY);
    }

    public final boolean hasComponent(ComponentType type) {
        j.h(type, "type");
        return type.isTargetComponentVersionAPPSupport(Integer.valueOf(getComponent(type)));
    }

    public int hashCode() {
        return this.componentList.hashCode();
    }

    public final boolean isBatCamera() {
        return getComponent(ComponentType.BAT_CAM_SYSTEM) >= 1;
    }

    public final boolean isBatteryV1() {
        return getComponent(ComponentType.BATTERY) == 1;
    }

    public final boolean isSupportAlarmDetection() {
        return hasComponent(ComponentType.ALARM_DETECTION);
    }

    public final boolean isSupportAntiTheft() {
        return hasComponent(ComponentType.ANTI_THEFT);
    }

    public final boolean isSupportAudioV3() {
        return getComponent(ComponentType.AUDIO) >= 3;
    }

    public final boolean isSupportBabyCry() {
        return hasComponent(ComponentType.BABY_CRYING_DETECTION);
    }

    public final boolean isSupportBarkDetection() {
        return hasComponent(ComponentType.BARK_DETECTION);
    }

    public final boolean isSupportBatCamAlarm() {
        return hasComponent(ComponentType.BAT_CAM_ALARM);
    }

    public final boolean isSupportBatCamAlarmConnectHub() {
        return getComponent(ComponentType.BAT_CAM_ALARM) >= 2;
    }

    public final boolean isSupportBatCamNodeRelay() {
        return hasComponent(ComponentType.BAT_CAM_NODE_RELAY);
    }

    public final boolean isSupportBatCamP2PNeedEnd() {
        return hasComponent(ComponentType.BAT_CAM_P2P_NEED_END);
    }

    public final boolean isSupportBatCamPreRelay() {
        return hasComponent(ComponentType.BAT_CAM_PRE_RELAY);
    }

    public final boolean isSupportBatteryV2() {
        return getComponent(ComponentType.BATTERY) >= 2;
    }

    public final boolean isSupportCameraAlarm() {
        return hasComponent(ComponentType.ALERT);
    }

    public final boolean isSupportCameraAlarmV2() {
        return getComponent(ComponentType.ALERT) >= 2;
    }

    public final boolean isSupportCheckDetectEventState() {
        return getComponent(ComponentType.PLAYBACK) >= 4;
    }

    public final boolean isSupportDetectionSensitivityRange() {
        return getComponent(ComponentType.DETECTION) >= 3;
    }

    public final boolean isSupportDnSwitchMode() {
        return hasComponent(ComponentType.DN_SWITCH_MODE);
    }

    public final boolean isSupportDoorbellNightVision() {
        return hasComponent(ComponentType.DOORBELL_NIGHT_VISION);
    }

    public final boolean isSupportExpressDetection() {
        return false;
    }

    public final boolean isSupportFirmware() {
        return hasComponent(ComponentType.FIRMWARE);
    }

    public final boolean isSupportFloodLight() {
        return hasComponent(ComponentType.FLOOD_LIGHT);
    }

    public final boolean isSupportForceWhitelampStatus() {
        int component = getComponent(ComponentType.NIGHT_VISION_MODE);
        return 1 <= component && component < 3;
    }

    public final boolean isSupportFwAutoUpdate() {
        return getComponent(ComponentType.FIRMWARE) >= 2;
    }

    public final boolean isSupportGlassDetection() {
        return hasComponent(ComponentType.GLASS_DETECTION);
    }

    public final boolean isSupportHprDetection() {
        return false;
    }

    public final boolean isSupportInfLamp() {
        return hasComponent(ComponentType.INF_LAMP);
    }

    public final boolean isSupportInfLampType() {
        return this.supportInfLampType;
    }

    public final boolean isSupportIntrusionDetection() {
        return hasComponent(ComponentType.INTRUSION_DETECTION);
    }

    public final boolean isSupportIoTCloud() {
        return hasComponent(ComponentType.IOT_CLOUD);
    }

    public final boolean isSupportLightFrequency() {
        return hasComponent(ComponentType.LIGHT_FREQUENCY);
    }

    public final boolean isSupportLightFrequencyCapability() {
        return getComponent(ComponentType.LIGHT_FREQUENCY) >= 2;
    }

    public final boolean isSupportLineCrossingDetection() {
        return hasComponent(ComponentType.LINE_CROSSING_DETECTION);
    }

    public final boolean isSupportMarkerBox() {
        return hasComponent(ComponentType.MARKER_BOX);
    }

    public final boolean isSupportMeowDetection() {
        return hasComponent(ComponentType.MEOW_DETECTION);
    }

    public final boolean isSupportMsgPush() {
        return getComponent(ComponentType.MSG_PUSH) >= 2;
    }

    public final boolean isSupportMsgPushV3() {
        return getComponent(ComponentType.MSG_PUSH) >= 3;
    }

    public final boolean isSupportNightVision() {
        return hasComponent(ComponentType.NIGHT_VISION_MODE);
    }

    public final boolean isSupportOsdLogo() {
        return getComponent(ComponentType.OSD) >= 2;
    }

    public final boolean isSupportPackageDetection() {
        return hasComponent(ComponentType.PACKAGE_DETECTION);
    }

    public final boolean isSupportPanoramic() {
        return hasComponent(ComponentType.PANORAMIC_VIEW);
    }

    public final boolean isSupportPatrol() {
        return hasComponent(ComponentType.PATROL);
    }

    public final boolean isSupportPersonDetection() {
        return hasComponent(ComponentType.PERSON_DETECTION);
    }

    public final boolean isSupportPersonDetectionSensitivityRange() {
        return getComponent(ComponentType.PERSON_DETECTION) >= 2;
    }

    public final boolean isSupportPersonEnhanced() {
        return getComponent(ComponentType.DETECTION) == 2;
    }

    public final boolean isSupportPetDetection() {
        return hasComponent(ComponentType.PET_DETECTION);
    }

    public final boolean isSupportPreWakeUp() {
        return hasComponent(ComponentType.PRE_WAKE_UP);
    }

    public final boolean isSupportQuickResponse() {
        return hasComponent(ComponentType.QUICK_RESPONSE);
    }

    public final boolean isSupportRecordDownload() {
        return hasComponent(ComponentType.RECORD_DOWNLOAD);
    }

    public final boolean isSupportRing() {
        return hasComponent(ComponentType.RING);
    }

    public final boolean isSupportSmartLightNight() {
        return hasComponent(ComponentType.DARK_LIGHT_NIGHT_VISION);
    }

    public final boolean isSupportSnapshot() {
        return getComponent(ComponentType.PLAYBACK) >= 3;
    }

    public final boolean isSupportSubscriptionService() {
        return hasComponent(ComponentType.NEED_SUBSCRIPTION_SERVICE_LIST);
    }

    public final boolean isSupportSystemComponent() {
        return hasComponent(ComponentType.SYSTEM);
    }

    public final boolean isSupportTamperDetection() {
        return hasComponent(ComponentType.TAMPER_DETECTION);
    }

    public final boolean isSupportUpnp() {
        return hasComponent(ComponentType.UPNPC);
    }

    public final boolean isSupportUtcDst() {
        return getComponent(ComponentType.PLAYBACK) >= 2;
    }

    public final boolean isSupportVehicleDetection() {
        return hasComponent(ComponentType.VEHICLE_DETECTION);
    }

    public final boolean isSupportVideoQuality() {
        return getComponent(ComponentType.VIDEO) >= 2;
    }

    public final boolean isSupportVideoQualityChange() {
        return getComponent(ComponentType.VIDEO) == 1;
    }

    public final boolean isSupportVideoUpperV2() {
        return getComponent(ComponentType.VIDEO) >= 2;
    }

    public final boolean isSupportVideoUpperV3() {
        return getComponent(ComponentType.VIDEO) >= 3;
    }

    public final boolean isSupportWakeUp() {
        return hasComponent(ComponentType.WAKE_UP);
    }

    public final boolean isSupportWhiteLampConfig() {
        int component = getComponent(ComponentType.NIGHT_VISION_MODE);
        return 1 <= component && component < 3;
    }

    public final boolean isSupportWhitelampStatusV3() {
        return hasComponent(ComponentType.WHITE_LAMP);
    }

    public final void setSupportAdapterMode(boolean z11) {
        this.supportAdapterMode = z11;
    }

    public final void setSupportBatteryUseTime(boolean z11) {
        this.supportBatteryUseTime = z11;
    }

    public final void setSupportChargingPrivacyMode(boolean z11) {
        this.supportChargingPrivacyMode = z11;
    }

    public final void setSupportInfLampType(boolean z11) {
        this.supportInfLampType = z11;
    }

    public final void setSupportUseBatteryWhileCharging(boolean z11) {
        this.supportUseBatteryWhileCharging = z11;
    }

    public String toString() {
        return "CameraComponent(componentList=" + this.componentList + ')';
    }
}
