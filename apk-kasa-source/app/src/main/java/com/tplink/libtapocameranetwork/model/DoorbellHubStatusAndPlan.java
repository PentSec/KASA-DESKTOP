package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DoorbellHubStatusAndPlan;", "", "hubRingStatus", "Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "hubRingPlan", "Lcom/tplink/libtapocameranetwork/model/HubRingPlan;", "(Lcom/tplink/libtapocameranetwork/model/CommonStatus;Lcom/tplink/libtapocameranetwork/model/HubRingPlan;)V", "getHubRingPlan", "()Lcom/tplink/libtapocameranetwork/model/HubRingPlan;", "setHubRingPlan", "(Lcom/tplink/libtapocameranetwork/model/HubRingPlan;)V", "getHubRingStatus", "()Lcom/tplink/libtapocameranetwork/model/CommonStatus;", "setHubRingStatus", "(Lcom/tplink/libtapocameranetwork/model/CommonStatus;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DoorbellHubStatusAndPlan {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HubRingPlan hubRingPlan;
    private CommonStatus hubRingStatus;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DoorbellHubStatusAndPlan$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/DoorbellHubStatusAndPlan;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<DoorbellHubStatusAndPlan> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public DoorbellHubStatusAndPlan fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            DoorbellHubStatusAndPlan doorbellHubStatusAndPlan = new DoorbellHubStatusAndPlan(null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_HUB_RING_STATUS.getValue())) {
                    doorbellHubStatusAndPlan.setHubRingStatus((CommonStatus) Model.typeCastFromWrappers(result, CommonStatus.class));
                } else if (j.c(method, Method.GET_HUB_RING_PLAN.getValue())) {
                    doorbellHubStatusAndPlan.setHubRingPlan((HubRingPlan) Model.typeCast(result, Module.HUB_RING_PLAN, Section.CHNL_HUB_RING_PLAN));
                }
            }
            return doorbellHubStatusAndPlan;
        }
    }

    public DoorbellHubStatusAndPlan(CommonStatus commonStatus, HubRingPlan hubRingPlan) {
        this.hubRingStatus = commonStatus;
        this.hubRingPlan = hubRingPlan;
    }

    public static /* synthetic */ DoorbellHubStatusAndPlan copy$default(DoorbellHubStatusAndPlan doorbellHubStatusAndPlan, CommonStatus commonStatus, HubRingPlan hubRingPlan, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            commonStatus = doorbellHubStatusAndPlan.hubRingStatus;
        }
        if ((i11 & 2) != 0) {
            hubRingPlan = doorbellHubStatusAndPlan.hubRingPlan;
        }
        return doorbellHubStatusAndPlan.copy(commonStatus, hubRingPlan);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CommonStatus getHubRingStatus() {
        return this.hubRingStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HubRingPlan getHubRingPlan() {
        return this.hubRingPlan;
    }

    public final DoorbellHubStatusAndPlan copy(CommonStatus hubRingStatus, HubRingPlan hubRingPlan) {
        return new DoorbellHubStatusAndPlan(hubRingStatus, hubRingPlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoorbellHubStatusAndPlan)) {
            return false;
        }
        DoorbellHubStatusAndPlan doorbellHubStatusAndPlan = (DoorbellHubStatusAndPlan) other;
        return j.c(this.hubRingStatus, doorbellHubStatusAndPlan.hubRingStatus) && j.c(this.hubRingPlan, doorbellHubStatusAndPlan.hubRingPlan);
    }

    public final HubRingPlan getHubRingPlan() {
        return this.hubRingPlan;
    }

    public final CommonStatus getHubRingStatus() {
        return this.hubRingStatus;
    }

    public int hashCode() {
        CommonStatus commonStatus = this.hubRingStatus;
        int iHashCode = (commonStatus == null ? 0 : commonStatus.hashCode()) * 31;
        HubRingPlan hubRingPlan = this.hubRingPlan;
        return iHashCode + (hubRingPlan != null ? hubRingPlan.hashCode() : 0);
    }

    public final void setHubRingPlan(HubRingPlan hubRingPlan) {
        this.hubRingPlan = hubRingPlan;
    }

    public final void setHubRingStatus(CommonStatus commonStatus) {
        this.hubRingStatus = commonStatus;
    }

    public String toString() {
        return "DoorbellHubStatusAndPlan(hubRingStatus=" + this.hubRingStatus + ", hubRingPlan=" + this.hubRingPlan + ')';
    }
}
