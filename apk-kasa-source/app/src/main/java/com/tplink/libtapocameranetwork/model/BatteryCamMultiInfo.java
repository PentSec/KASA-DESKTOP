package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryCamMultiInfo;", "", "batteryStatus", "Lcom/tplink/libtapocameranetwork/model/BatteryStatus;", "batteryConfig", "Lcom/tplink/libtapocameranetwork/model/BatteryConfig;", "batteryPowerSave", "Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;", "(Lcom/tplink/libtapocameranetwork/model/BatteryStatus;Lcom/tplink/libtapocameranetwork/model/BatteryConfig;Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;)V", "getBatteryConfig", "()Lcom/tplink/libtapocameranetwork/model/BatteryConfig;", "setBatteryConfig", "(Lcom/tplink/libtapocameranetwork/model/BatteryConfig;)V", "getBatteryPowerSave", "()Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;", "setBatteryPowerSave", "(Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;)V", AbstractCamera.getBatteryStatus, "()Lcom/tplink/libtapocameranetwork/model/BatteryStatus;", "setBatteryStatus", "(Lcom/tplink/libtapocameranetwork/model/BatteryStatus;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryCamMultiInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private BatteryConfig batteryConfig;
    private BatteryPowerSave batteryPowerSave;
    private BatteryStatus batteryStatus;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryCamMultiInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/BatteryCamMultiInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<BatteryCamMultiInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public BatteryCamMultiInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            BatteryCamMultiInfo batteryCamMultiInfo = new BatteryCamMultiInfo(null, null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_BATTERY_STATUS.getValue())) {
                    batteryCamMultiInfo.setBatteryStatus((BatteryStatus) Model.typeCast(result, Module.BATTERY, Section.STATUS));
                } else if (j.c(method, Method.GET_BATTERY_CONFIG.getValue())) {
                    batteryCamMultiInfo.setBatteryConfig((BatteryConfig) Model.typeCast(result, Module.BATTERY, Section.CONFIG));
                } else if (j.c(method, Method.GET_BATTERY_POWER_SAVE.getValue())) {
                    batteryCamMultiInfo.setBatteryPowerSave((BatteryPowerSave) Model.typeCast(result, Module.BATTERY, Section.POWER_SAVE));
                }
            }
            return batteryCamMultiInfo;
        }
    }

    public BatteryCamMultiInfo(BatteryStatus batteryStatus, BatteryConfig batteryConfig, BatteryPowerSave batteryPowerSave) {
        this.batteryStatus = batteryStatus;
        this.batteryConfig = batteryConfig;
        this.batteryPowerSave = batteryPowerSave;
    }

    public static /* synthetic */ BatteryCamMultiInfo copy$default(BatteryCamMultiInfo batteryCamMultiInfo, BatteryStatus batteryStatus, BatteryConfig batteryConfig, BatteryPowerSave batteryPowerSave, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            batteryStatus = batteryCamMultiInfo.batteryStatus;
        }
        if ((i11 & 2) != 0) {
            batteryConfig = batteryCamMultiInfo.batteryConfig;
        }
        if ((i11 & 4) != 0) {
            batteryPowerSave = batteryCamMultiInfo.batteryPowerSave;
        }
        return batteryCamMultiInfo.copy(batteryStatus, batteryConfig, batteryPowerSave);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BatteryConfig getBatteryConfig() {
        return this.batteryConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BatteryPowerSave getBatteryPowerSave() {
        return this.batteryPowerSave;
    }

    public final BatteryCamMultiInfo copy(BatteryStatus batteryStatus, BatteryConfig batteryConfig, BatteryPowerSave batteryPowerSave) {
        return new BatteryCamMultiInfo(batteryStatus, batteryConfig, batteryPowerSave);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryCamMultiInfo)) {
            return false;
        }
        BatteryCamMultiInfo batteryCamMultiInfo = (BatteryCamMultiInfo) other;
        return j.c(this.batteryStatus, batteryCamMultiInfo.batteryStatus) && j.c(this.batteryConfig, batteryCamMultiInfo.batteryConfig) && j.c(this.batteryPowerSave, batteryCamMultiInfo.batteryPowerSave);
    }

    public final BatteryConfig getBatteryConfig() {
        return this.batteryConfig;
    }

    public final BatteryPowerSave getBatteryPowerSave() {
        return this.batteryPowerSave;
    }

    public final BatteryStatus getBatteryStatus() {
        return this.batteryStatus;
    }

    public int hashCode() {
        BatteryStatus batteryStatus = this.batteryStatus;
        int iHashCode = (batteryStatus == null ? 0 : batteryStatus.hashCode()) * 31;
        BatteryConfig batteryConfig = this.batteryConfig;
        int iHashCode2 = (iHashCode + (batteryConfig == null ? 0 : batteryConfig.hashCode())) * 31;
        BatteryPowerSave batteryPowerSave = this.batteryPowerSave;
        return iHashCode2 + (batteryPowerSave != null ? batteryPowerSave.hashCode() : 0);
    }

    public final void setBatteryConfig(BatteryConfig batteryConfig) {
        this.batteryConfig = batteryConfig;
    }

    public final void setBatteryPowerSave(BatteryPowerSave batteryPowerSave) {
        this.batteryPowerSave = batteryPowerSave;
    }

    public final void setBatteryStatus(BatteryStatus batteryStatus) {
        this.batteryStatus = batteryStatus;
    }

    public String toString() {
        return "BatteryCamMultiInfo(batteryStatus=" + this.batteryStatus + ", batteryConfig=" + this.batteryConfig + ", batteryPowerSave=" + this.batteryPowerSave + ')';
    }
}
