package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 @2\u00020\u0001:\u0001@BU\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0011J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003Ji\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020?HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010#\"\u0004\b/\u0010%¨\u0006A"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryCamAlarmMultiInfo;", "", "batCamAlarmConfig", "Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "batCamAlarmPlan", "Lcom/tplink/libtapocameranetwork/model/BatCamAlarmPlan;", "sirenTypeList", "Lcom/tplink/libtapocameranetwork/model/SirenTypeList;", "lightTypeList", "Lcom/tplink/libtapocameranetwork/model/LightTypeList;", "sirenStatusResult", "Lcom/tplink/libtapocameranetwork/model/SirenStatusResult;", "hubSirenEnable", "Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "hubAlarmSoundConfig", "Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;", "hubSirenTypeList", "(Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;Lcom/tplink/libtapocameranetwork/model/BatCamAlarmPlan;Lcom/tplink/libtapocameranetwork/model/SirenTypeList;Lcom/tplink/libtapocameranetwork/model/LightTypeList;Lcom/tplink/libtapocameranetwork/model/SirenStatusResult;Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;Lcom/tplink/libtapocameranetwork/model/SirenTypeList;)V", "getBatCamAlarmConfig", "()Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;", "setBatCamAlarmConfig", "(Lcom/tplink/libtapocameranetwork/model/BatCamAlarmConfig;)V", "getBatCamAlarmPlan", "()Lcom/tplink/libtapocameranetwork/model/BatCamAlarmPlan;", "setBatCamAlarmPlan", "(Lcom/tplink/libtapocameranetwork/model/BatCamAlarmPlan;)V", "getHubAlarmSoundConfig", "()Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;", "setHubAlarmSoundConfig", "(Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;)V", "getHubSirenEnable", "()Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "setHubSirenEnable", "(Lcom/tplink/libtapocameranetwork/model/CommonStatus;)V", "getHubSirenTypeList", "()Lcom/tplink/libtapocameranetwork/model/SirenTypeList;", "setHubSirenTypeList", "(Lcom/tplink/libtapocameranetwork/model/SirenTypeList;)V", "getLightTypeList", "()Lcom/tplink/libtapocameranetwork/model/LightTypeList;", "setLightTypeList", "(Lcom/tplink/libtapocameranetwork/model/LightTypeList;)V", "getSirenStatusResult", "()Lcom/tplink/libtapocameranetwork/model/SirenStatusResult;", "setSirenStatusResult", "(Lcom/tplink/libtapocameranetwork/model/SirenStatusResult;)V", "getSirenTypeList", "setSirenTypeList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryCamAlarmMultiInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BatCamAlarmConfig batCamAlarmConfig;
    private BatCamAlarmPlan batCamAlarmPlan;
    private HubAlarmSoundConfig hubAlarmSoundConfig;
    private CommonStatus hubSirenEnable;
    private SirenTypeList hubSirenTypeList;
    private LightTypeList lightTypeList;
    private SirenStatusResult sirenStatusResult;
    private SirenTypeList sirenTypeList;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryCamAlarmMultiInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/BatteryCamAlarmMultiInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<BatteryCamAlarmMultiInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public BatteryCamAlarmMultiInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            BatteryCamAlarmMultiInfo batteryCamAlarmMultiInfo = new BatteryCamAlarmMultiInfo(null, null, null, null, null, null, null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_ALARM_CONFIG.getValue())) {
                    batteryCamAlarmMultiInfo.setBatCamAlarmConfig((BatCamAlarmConfig) Model.typeCastJson(result, BatCamAlarmConfig.class));
                } else if (j.c(method, Method.GET_ALARM_PLAN.getValue())) {
                    batteryCamAlarmMultiInfo.setBatCamAlarmPlan((BatCamAlarmPlan) Model.typeCastJson(result, BatCamAlarmPlan.class));
                } else if (j.c(method, Method.GET_SIREN_TYPE_LIST.getValue())) {
                    batteryCamAlarmMultiInfo.setSirenTypeList((SirenTypeList) Model.typeCastJson(result, SirenTypeList.class));
                } else if (j.c(method, Method.GET_LIGHT_TYPE_LIST.getValue())) {
                    batteryCamAlarmMultiInfo.setLightTypeList((LightTypeList) Model.typeCastJson(result, LightTypeList.class));
                } else if (j.c(method, Method.GET_SIREN_STATUS.getValue())) {
                    batteryCamAlarmMultiInfo.setSirenStatusResult((SirenStatusResult) Model.typeCastJson(result, SirenStatusResult.class));
                } else if (j.c(method, Method.GET_HUB_ALARM_STATUS.getValue())) {
                    batteryCamAlarmMultiInfo.setHubSirenEnable((CommonStatus) Model.typeCastFromWrappers(result, CommonStatus.class));
                } else if (j.c(method, Method.GET_HUB_ALARM_SOUND_CONFIG.getValue())) {
                    batteryCamAlarmMultiInfo.setHubAlarmSoundConfig((HubAlarmSoundConfig) Model.typeCastFromWrappers(result, HubAlarmSoundConfig.class));
                } else if (j.c(method, Method.GET_HUB_SIREN_TYPE_LIST.getValue())) {
                    batteryCamAlarmMultiInfo.setHubSirenTypeList((SirenTypeList) Model.typeCastFromWrappers(result, SirenTypeList.class));
                }
            }
            return batteryCamAlarmMultiInfo;
        }
    }

    public BatteryCamAlarmMultiInfo(BatCamAlarmConfig batCamAlarmConfig, BatCamAlarmPlan batCamAlarmPlan, SirenTypeList sirenTypeList, LightTypeList lightTypeList, SirenStatusResult sirenStatusResult, CommonStatus commonStatus, HubAlarmSoundConfig hubAlarmSoundConfig, SirenTypeList sirenTypeList2) {
        this.batCamAlarmConfig = batCamAlarmConfig;
        this.batCamAlarmPlan = batCamAlarmPlan;
        this.sirenTypeList = sirenTypeList;
        this.lightTypeList = lightTypeList;
        this.sirenStatusResult = sirenStatusResult;
        this.hubSirenEnable = commonStatus;
        this.hubAlarmSoundConfig = hubAlarmSoundConfig;
        this.hubSirenTypeList = sirenTypeList2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BatCamAlarmConfig getBatCamAlarmConfig() {
        return this.batCamAlarmConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BatCamAlarmPlan getBatCamAlarmPlan() {
        return this.batCamAlarmPlan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SirenTypeList getSirenTypeList() {
        return this.sirenTypeList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LightTypeList getLightTypeList() {
        return this.lightTypeList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SirenStatusResult getSirenStatusResult() {
        return this.sirenStatusResult;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CommonStatus getHubSirenEnable() {
        return this.hubSirenEnable;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final HubAlarmSoundConfig getHubAlarmSoundConfig() {
        return this.hubAlarmSoundConfig;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SirenTypeList getHubSirenTypeList() {
        return this.hubSirenTypeList;
    }

    public final BatteryCamAlarmMultiInfo copy(BatCamAlarmConfig batCamAlarmConfig, BatCamAlarmPlan batCamAlarmPlan, SirenTypeList sirenTypeList, LightTypeList lightTypeList, SirenStatusResult sirenStatusResult, CommonStatus hubSirenEnable, HubAlarmSoundConfig hubAlarmSoundConfig, SirenTypeList hubSirenTypeList) {
        return new BatteryCamAlarmMultiInfo(batCamAlarmConfig, batCamAlarmPlan, sirenTypeList, lightTypeList, sirenStatusResult, hubSirenEnable, hubAlarmSoundConfig, hubSirenTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryCamAlarmMultiInfo)) {
            return false;
        }
        BatteryCamAlarmMultiInfo batteryCamAlarmMultiInfo = (BatteryCamAlarmMultiInfo) other;
        return j.c(this.batCamAlarmConfig, batteryCamAlarmMultiInfo.batCamAlarmConfig) && j.c(this.batCamAlarmPlan, batteryCamAlarmMultiInfo.batCamAlarmPlan) && j.c(this.sirenTypeList, batteryCamAlarmMultiInfo.sirenTypeList) && j.c(this.lightTypeList, batteryCamAlarmMultiInfo.lightTypeList) && j.c(this.sirenStatusResult, batteryCamAlarmMultiInfo.sirenStatusResult) && j.c(this.hubSirenEnable, batteryCamAlarmMultiInfo.hubSirenEnable) && j.c(this.hubAlarmSoundConfig, batteryCamAlarmMultiInfo.hubAlarmSoundConfig) && j.c(this.hubSirenTypeList, batteryCamAlarmMultiInfo.hubSirenTypeList);
    }

    public final BatCamAlarmConfig getBatCamAlarmConfig() {
        return this.batCamAlarmConfig;
    }

    public final BatCamAlarmPlan getBatCamAlarmPlan() {
        return this.batCamAlarmPlan;
    }

    public final HubAlarmSoundConfig getHubAlarmSoundConfig() {
        return this.hubAlarmSoundConfig;
    }

    public final CommonStatus getHubSirenEnable() {
        return this.hubSirenEnable;
    }

    public final SirenTypeList getHubSirenTypeList() {
        return this.hubSirenTypeList;
    }

    public final LightTypeList getLightTypeList() {
        return this.lightTypeList;
    }

    public final SirenStatusResult getSirenStatusResult() {
        return this.sirenStatusResult;
    }

    public final SirenTypeList getSirenTypeList() {
        return this.sirenTypeList;
    }

    public int hashCode() {
        BatCamAlarmConfig batCamAlarmConfig = this.batCamAlarmConfig;
        int iHashCode = (batCamAlarmConfig == null ? 0 : batCamAlarmConfig.hashCode()) * 31;
        BatCamAlarmPlan batCamAlarmPlan = this.batCamAlarmPlan;
        int iHashCode2 = (iHashCode + (batCamAlarmPlan == null ? 0 : batCamAlarmPlan.hashCode())) * 31;
        SirenTypeList sirenTypeList = this.sirenTypeList;
        int iHashCode3 = (iHashCode2 + (sirenTypeList == null ? 0 : sirenTypeList.hashCode())) * 31;
        LightTypeList lightTypeList = this.lightTypeList;
        int iHashCode4 = (iHashCode3 + (lightTypeList == null ? 0 : lightTypeList.hashCode())) * 31;
        SirenStatusResult sirenStatusResult = this.sirenStatusResult;
        int iHashCode5 = (iHashCode4 + (sirenStatusResult == null ? 0 : sirenStatusResult.hashCode())) * 31;
        CommonStatus commonStatus = this.hubSirenEnable;
        int iHashCode6 = (iHashCode5 + (commonStatus == null ? 0 : commonStatus.hashCode())) * 31;
        HubAlarmSoundConfig hubAlarmSoundConfig = this.hubAlarmSoundConfig;
        int iHashCode7 = (iHashCode6 + (hubAlarmSoundConfig == null ? 0 : hubAlarmSoundConfig.hashCode())) * 31;
        SirenTypeList sirenTypeList2 = this.hubSirenTypeList;
        return iHashCode7 + (sirenTypeList2 != null ? sirenTypeList2.hashCode() : 0);
    }

    public final void setBatCamAlarmConfig(BatCamAlarmConfig batCamAlarmConfig) {
        this.batCamAlarmConfig = batCamAlarmConfig;
    }

    public final void setBatCamAlarmPlan(BatCamAlarmPlan batCamAlarmPlan) {
        this.batCamAlarmPlan = batCamAlarmPlan;
    }

    public final void setHubAlarmSoundConfig(HubAlarmSoundConfig hubAlarmSoundConfig) {
        this.hubAlarmSoundConfig = hubAlarmSoundConfig;
    }

    public final void setHubSirenEnable(CommonStatus commonStatus) {
        this.hubSirenEnable = commonStatus;
    }

    public final void setHubSirenTypeList(SirenTypeList sirenTypeList) {
        this.hubSirenTypeList = sirenTypeList;
    }

    public final void setLightTypeList(LightTypeList lightTypeList) {
        this.lightTypeList = lightTypeList;
    }

    public final void setSirenStatusResult(SirenStatusResult sirenStatusResult) {
        this.sirenStatusResult = sirenStatusResult;
    }

    public final void setSirenTypeList(SirenTypeList sirenTypeList) {
        this.sirenTypeList = sirenTypeList;
    }

    public String toString() {
        return "BatteryCamAlarmMultiInfo(batCamAlarmConfig=" + this.batCamAlarmConfig + ", batCamAlarmPlan=" + this.batCamAlarmPlan + ", sirenTypeList=" + this.sirenTypeList + ", lightTypeList=" + this.lightTypeList + ", sirenStatusResult=" + this.sirenStatusResult + ", hubSirenEnable=" + this.hubSirenEnable + ", hubAlarmSoundConfig=" + this.hubAlarmSoundConfig + ", hubSirenTypeList=" + this.hubSirenTypeList + ')';
    }
}
