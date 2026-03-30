package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DoorbellHubRingConfig;", "", "ringTypeList", "Ljava/util/ArrayList;", "", "playStatus", "Lcom/tplink/libtapocameranetwork/model/RingStatus;", "soundConfig", "Lcom/tplink/libtapocameranetwork/model/CommonSoundConfig;", "(Ljava/util/ArrayList;Lcom/tplink/libtapocameranetwork/model/RingStatus;Lcom/tplink/libtapocameranetwork/model/CommonSoundConfig;)V", "getPlayStatus", "()Lcom/tplink/libtapocameranetwork/model/RingStatus;", "setPlayStatus", "(Lcom/tplink/libtapocameranetwork/model/RingStatus;)V", "getRingTypeList", "()Ljava/util/ArrayList;", "setRingTypeList", "(Ljava/util/ArrayList;)V", "getSoundConfig", "()Lcom/tplink/libtapocameranetwork/model/CommonSoundConfig;", "setSoundConfig", "(Lcom/tplink/libtapocameranetwork/model/CommonSoundConfig;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DoorbellHubRingConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RingStatus playStatus;
    private ArrayList<String> ringTypeList;
    private CommonSoundConfig soundConfig;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DoorbellHubRingConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/DoorbellHubRingConfig;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<DoorbellHubRingConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public DoorbellHubRingConfig fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            DoorbellHubRingConfig doorbellHubRingConfig = new DoorbellHubRingConfig(null, null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_HUB_RING_TYPE_LIST.getValue())) {
                    RingTypeList ringTypeList = (RingTypeList) Model.typeCastFromWrappers(result, RingTypeList.class);
                    if (ringTypeList != null) {
                        doorbellHubRingConfig.setRingTypeList(ringTypeList.getList());
                    }
                } else if (j.c(method, Method.GET_HUB_RING_SOUND_CONFIG.getValue())) {
                    doorbellHubRingConfig.setSoundConfig((CommonSoundConfig) Model.typeCastFromWrappers(result, CommonSoundConfig.class));
                } else if (j.c(method, Method.GET_HUB_RING_PLAY.getValue())) {
                    doorbellHubRingConfig.setPlayStatus((RingStatus) Model.typeCastFromWrappers(result, RingStatus.class));
                }
            }
            return doorbellHubRingConfig;
        }
    }

    public DoorbellHubRingConfig(ArrayList<String> arrayList, RingStatus ringStatus, CommonSoundConfig commonSoundConfig) {
        this.ringTypeList = arrayList;
        this.playStatus = ringStatus;
        this.soundConfig = commonSoundConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DoorbellHubRingConfig copy$default(DoorbellHubRingConfig doorbellHubRingConfig, ArrayList arrayList, RingStatus ringStatus, CommonSoundConfig commonSoundConfig, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = doorbellHubRingConfig.ringTypeList;
        }
        if ((i11 & 2) != 0) {
            ringStatus = doorbellHubRingConfig.playStatus;
        }
        if ((i11 & 4) != 0) {
            commonSoundConfig = doorbellHubRingConfig.soundConfig;
        }
        return doorbellHubRingConfig.copy(arrayList, ringStatus, commonSoundConfig);
    }

    public final ArrayList<String> component1() {
        return this.ringTypeList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RingStatus getPlayStatus() {
        return this.playStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CommonSoundConfig getSoundConfig() {
        return this.soundConfig;
    }

    public final DoorbellHubRingConfig copy(ArrayList<String> ringTypeList, RingStatus playStatus, CommonSoundConfig soundConfig) {
        return new DoorbellHubRingConfig(ringTypeList, playStatus, soundConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoorbellHubRingConfig)) {
            return false;
        }
        DoorbellHubRingConfig doorbellHubRingConfig = (DoorbellHubRingConfig) other;
        return j.c(this.ringTypeList, doorbellHubRingConfig.ringTypeList) && j.c(this.playStatus, doorbellHubRingConfig.playStatus) && j.c(this.soundConfig, doorbellHubRingConfig.soundConfig);
    }

    public final RingStatus getPlayStatus() {
        return this.playStatus;
    }

    public final ArrayList<String> getRingTypeList() {
        return this.ringTypeList;
    }

    public final CommonSoundConfig getSoundConfig() {
        return this.soundConfig;
    }

    public int hashCode() {
        ArrayList<String> arrayList = this.ringTypeList;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        RingStatus ringStatus = this.playStatus;
        int iHashCode2 = (iHashCode + (ringStatus == null ? 0 : ringStatus.hashCode())) * 31;
        CommonSoundConfig commonSoundConfig = this.soundConfig;
        return iHashCode2 + (commonSoundConfig != null ? commonSoundConfig.hashCode() : 0);
    }

    public final void setPlayStatus(RingStatus ringStatus) {
        this.playStatus = ringStatus;
    }

    public final void setRingTypeList(ArrayList<String> arrayList) {
        this.ringTypeList = arrayList;
    }

    public final void setSoundConfig(CommonSoundConfig commonSoundConfig) {
        this.soundConfig = commonSoundConfig;
    }

    public String toString() {
        return "DoorbellHubRingConfig(ringTypeList=" + this.ringTypeList + ", playStatus=" + this.playStatus + ", soundConfig=" + this.soundConfig + ')';
    }
}
