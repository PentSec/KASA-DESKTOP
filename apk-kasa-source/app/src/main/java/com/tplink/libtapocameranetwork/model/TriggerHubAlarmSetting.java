package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TriggerHubAlarmSetting;", "", "hubAlarmSoundConfig", "Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;", "hubSrienPlayStatus", "Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;", "(Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;)V", "getHubAlarmSoundConfig", "()Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;", "setHubAlarmSoundConfig", "(Lcom/tplink/libtapocameranetwork/model/HubAlarmSoundConfig;)V", "getHubSrienPlayStatus", "()Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;", "setHubSrienPlayStatus", "(Lcom/tplink/libtapocameranetwork/model/HubSirenPlayStatus;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TriggerHubAlarmSetting {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HubAlarmSoundConfig hubAlarmSoundConfig;
    private HubSirenPlayStatus hubSrienPlayStatus;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/TriggerHubAlarmSetting$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/TriggerHubAlarmSetting;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<TriggerHubAlarmSetting> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public TriggerHubAlarmSetting fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            TriggerHubAlarmSetting triggerHubAlarmSetting = new TriggerHubAlarmSetting(null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_HUB_ALARM_SOUND_CONFIG.getValue())) {
                    triggerHubAlarmSetting.setHubAlarmSoundConfig((HubAlarmSoundConfig) Model.typeCastFromWrappers(result, HubAlarmSoundConfig.class));
                } else if (j.c(method, Method.GET_HUB_SIREN_PLAY.getValue())) {
                    triggerHubAlarmSetting.setHubSrienPlayStatus((HubSirenPlayStatus) Model.typeCastFromWrappers(result, HubSirenPlayStatus.class));
                }
            }
            return triggerHubAlarmSetting;
        }
    }

    public TriggerHubAlarmSetting(HubAlarmSoundConfig hubAlarmSoundConfig, HubSirenPlayStatus hubSirenPlayStatus) {
        this.hubAlarmSoundConfig = hubAlarmSoundConfig;
        this.hubSrienPlayStatus = hubSirenPlayStatus;
    }

    public static /* synthetic */ TriggerHubAlarmSetting copy$default(TriggerHubAlarmSetting triggerHubAlarmSetting, HubAlarmSoundConfig hubAlarmSoundConfig, HubSirenPlayStatus hubSirenPlayStatus, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hubAlarmSoundConfig = triggerHubAlarmSetting.hubAlarmSoundConfig;
        }
        if ((i11 & 2) != 0) {
            hubSirenPlayStatus = triggerHubAlarmSetting.hubSrienPlayStatus;
        }
        return triggerHubAlarmSetting.copy(hubAlarmSoundConfig, hubSirenPlayStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HubAlarmSoundConfig getHubAlarmSoundConfig() {
        return this.hubAlarmSoundConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HubSirenPlayStatus getHubSrienPlayStatus() {
        return this.hubSrienPlayStatus;
    }

    public final TriggerHubAlarmSetting copy(HubAlarmSoundConfig hubAlarmSoundConfig, HubSirenPlayStatus hubSrienPlayStatus) {
        return new TriggerHubAlarmSetting(hubAlarmSoundConfig, hubSrienPlayStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriggerHubAlarmSetting)) {
            return false;
        }
        TriggerHubAlarmSetting triggerHubAlarmSetting = (TriggerHubAlarmSetting) other;
        return j.c(this.hubAlarmSoundConfig, triggerHubAlarmSetting.hubAlarmSoundConfig) && j.c(this.hubSrienPlayStatus, triggerHubAlarmSetting.hubSrienPlayStatus);
    }

    public final HubAlarmSoundConfig getHubAlarmSoundConfig() {
        return this.hubAlarmSoundConfig;
    }

    public final HubSirenPlayStatus getHubSrienPlayStatus() {
        return this.hubSrienPlayStatus;
    }

    public int hashCode() {
        HubAlarmSoundConfig hubAlarmSoundConfig = this.hubAlarmSoundConfig;
        int iHashCode = (hubAlarmSoundConfig == null ? 0 : hubAlarmSoundConfig.hashCode()) * 31;
        HubSirenPlayStatus hubSirenPlayStatus = this.hubSrienPlayStatus;
        return iHashCode + (hubSirenPlayStatus != null ? hubSirenPlayStatus.hashCode() : 0);
    }

    public final void setHubAlarmSoundConfig(HubAlarmSoundConfig hubAlarmSoundConfig) {
        this.hubAlarmSoundConfig = hubAlarmSoundConfig;
    }

    public final void setHubSrienPlayStatus(HubSirenPlayStatus hubSirenPlayStatus) {
        this.hubSrienPlayStatus = hubSirenPlayStatus;
    }

    public String toString() {
        return "TriggerHubAlarmSetting(hubAlarmSoundConfig=" + this.hubAlarmSoundConfig + ", hubSrienPlayStatus=" + this.hubSrienPlayStatus + ')';
    }
}
