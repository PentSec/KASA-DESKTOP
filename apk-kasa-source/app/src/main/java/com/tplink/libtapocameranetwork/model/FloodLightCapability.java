package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "", "intensityLevelMax", "", "minIntensity", "manualDurationMax", "triggerDurationMax", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIntensityLevelMax", "()Ljava/lang/String;", "setIntensityLevelMax", "(Ljava/lang/String;)V", "getManualDurationMax", "setManualDurationMax", "getMinIntensity", "setMinIntensity", "getTriggerDurationMax", "setTriggerDurationMax", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FloodLightCapability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("intensity_level_max")
    private String intensityLevelMax;

    @z3.c("manual_duration_max")
    private String manualDurationMax;

    @z3.c("min_intensity")
    private String minIntensity;

    @z3.c("trigger_duration_max")
    private String triggerDurationMax;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/FloodLightCapability$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/FloodLightCapability;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<FloodLightCapability> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ FloodLightCapability fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public FloodLightCapability fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            if (j.c(response.getMethod(), Method.GET_FLOODLIGHT_CAPABILITY.getValue())) {
                Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
                if (it.hasNext()) {
                    return (FloodLightCapability) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), FloodLightCapability.class);
                }
            }
            return null;
        }
    }

    public FloodLightCapability(String str, String str2, String str3, String str4) {
        this.intensityLevelMax = str;
        this.minIntensity = str2;
        this.manualDurationMax = str3;
        this.triggerDurationMax = str4;
    }

    public static /* synthetic */ FloodLightCapability copy$default(FloodLightCapability floodLightCapability, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = floodLightCapability.intensityLevelMax;
        }
        if ((i11 & 2) != 0) {
            str2 = floodLightCapability.minIntensity;
        }
        if ((i11 & 4) != 0) {
            str3 = floodLightCapability.manualDurationMax;
        }
        if ((i11 & 8) != 0) {
            str4 = floodLightCapability.triggerDurationMax;
        }
        return floodLightCapability.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIntensityLevelMax() {
        return this.intensityLevelMax;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMinIntensity() {
        return this.minIntensity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getManualDurationMax() {
        return this.manualDurationMax;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTriggerDurationMax() {
        return this.triggerDurationMax;
    }

    public final FloodLightCapability copy(String intensityLevelMax, String minIntensity, String manualDurationMax, String triggerDurationMax) {
        return new FloodLightCapability(intensityLevelMax, minIntensity, manualDurationMax, triggerDurationMax);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FloodLightCapability)) {
            return false;
        }
        FloodLightCapability floodLightCapability = (FloodLightCapability) other;
        return j.c(this.intensityLevelMax, floodLightCapability.intensityLevelMax) && j.c(this.minIntensity, floodLightCapability.minIntensity) && j.c(this.manualDurationMax, floodLightCapability.manualDurationMax) && j.c(this.triggerDurationMax, floodLightCapability.triggerDurationMax);
    }

    public final String getIntensityLevelMax() {
        return this.intensityLevelMax;
    }

    public final String getManualDurationMax() {
        return this.manualDurationMax;
    }

    public final String getMinIntensity() {
        return this.minIntensity;
    }

    public final String getTriggerDurationMax() {
        return this.triggerDurationMax;
    }

    public int hashCode() {
        String str = this.intensityLevelMax;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.minIntensity;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.manualDurationMax;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.triggerDurationMax;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setIntensityLevelMax(String str) {
        this.intensityLevelMax = str;
    }

    public final void setManualDurationMax(String str) {
        this.manualDurationMax = str;
    }

    public final void setMinIntensity(String str) {
        this.minIntensity = str;
    }

    public final void setTriggerDurationMax(String str) {
        this.triggerDurationMax = str;
    }

    public String toString() {
        return "FloodLightCapability(intensityLevelMax=" + this.intensityLevelMax + ", minIntensity=" + this.minIntensity + ", manualDurationMax=" + this.manualDurationMax + ", triggerDurationMax=" + this.triggerDurationMax + ')';
    }
}
