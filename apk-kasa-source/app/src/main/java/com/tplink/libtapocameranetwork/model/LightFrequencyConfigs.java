package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LightFrequencyConfigs;", "", "light", "Lcom/tplink/libtapocameranetwork/model/Light;", "lightFrequencyCapability", "Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;", "(Lcom/tplink/libtapocameranetwork/model/Light;Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;)V", "getLight", "()Lcom/tplink/libtapocameranetwork/model/Light;", "setLight", "(Lcom/tplink/libtapocameranetwork/model/Light;)V", "getLightFrequencyCapability", "()Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;", "setLightFrequencyCapability", "(Lcom/tplink/libtapocameranetwork/model/LightFrequencyCapability;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LightFrequencyConfigs {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Light light;
    private LightFrequencyCapability lightFrequencyCapability;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LightFrequencyConfigs$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/LightFrequencyConfigs;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<LightFrequencyConfigs> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public LightFrequencyConfigs fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            LightFrequencyConfigs lightFrequencyConfigs = new LightFrequencyConfigs(null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_LIGHT_FREQUENCY_INFO.getValue())) {
                        lightFrequencyConfigs.setLight((Light) Model.typeCast(result, Module.IMAGE, Section.COMMON));
                    } else if (j.c(method, Method.GET_LIGHT_FREQUENCY_CAPABILITY.getValue())) {
                        lightFrequencyConfigs.setLightFrequencyCapability((LightFrequencyCapability) Model.typeCast(result, Module.IMAGE, Section.LIGHT_FREQUENCY_CAPABILITY));
                    }
                }
            }
            return lightFrequencyConfigs;
        }
    }

    public LightFrequencyConfigs(Light light, LightFrequencyCapability lightFrequencyCapability) {
        this.light = light;
        this.lightFrequencyCapability = lightFrequencyCapability;
    }

    public static /* synthetic */ LightFrequencyConfigs copy$default(LightFrequencyConfigs lightFrequencyConfigs, Light light, LightFrequencyCapability lightFrequencyCapability, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            light = lightFrequencyConfigs.light;
        }
        if ((i11 & 2) != 0) {
            lightFrequencyCapability = lightFrequencyConfigs.lightFrequencyCapability;
        }
        return lightFrequencyConfigs.copy(light, lightFrequencyCapability);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Light getLight() {
        return this.light;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LightFrequencyCapability getLightFrequencyCapability() {
        return this.lightFrequencyCapability;
    }

    public final LightFrequencyConfigs copy(Light light, LightFrequencyCapability lightFrequencyCapability) {
        return new LightFrequencyConfigs(light, lightFrequencyCapability);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LightFrequencyConfigs)) {
            return false;
        }
        LightFrequencyConfigs lightFrequencyConfigs = (LightFrequencyConfigs) other;
        return j.c(this.light, lightFrequencyConfigs.light) && j.c(this.lightFrequencyCapability, lightFrequencyConfigs.lightFrequencyCapability);
    }

    public final Light getLight() {
        return this.light;
    }

    public final LightFrequencyCapability getLightFrequencyCapability() {
        return this.lightFrequencyCapability;
    }

    public int hashCode() {
        Light light = this.light;
        int iHashCode = (light == null ? 0 : light.hashCode()) * 31;
        LightFrequencyCapability lightFrequencyCapability = this.lightFrequencyCapability;
        return iHashCode + (lightFrequencyCapability != null ? lightFrequencyCapability.hashCode() : 0);
    }

    public final void setLight(Light light) {
        this.light = light;
    }

    public final void setLightFrequencyCapability(LightFrequencyCapability lightFrequencyCapability) {
        this.lightFrequencyCapability = lightFrequencyCapability;
    }

    public String toString() {
        return "LightFrequencyConfigs(light=" + this.light + ", lightFrequencyCapability=" + this.lightFrequencyCapability + ')';
    }
}
