package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0002\u0010\rJ\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003JV\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015¨\u0006/"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LiveViewConfig;", "", "patrolStatus", "", "patrolInfo", "", "Lcom/tplink/libtapocameranetwork/model/MarkPointInfo;", "patrolAction", "Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "quickRespCapability", "Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;", "quickRespList", "Lcom/tplink/libtapocameranetwork/model/QuickRespItem;", "(Ljava/lang/Boolean;Ljava/util/List;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;Ljava/util/List;)V", "getPatrolAction", "()Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "setPatrolAction", "(Lcom/tplink/libtapocameranetwork/model/PatrolAction;)V", "getPatrolInfo", "()Ljava/util/List;", "setPatrolInfo", "(Ljava/util/List;)V", "getPatrolStatus", "()Ljava/lang/Boolean;", "setPatrolStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getQuickRespCapability", "()Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;", "setQuickRespCapability", "(Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;)V", "getQuickRespList", "setQuickRespList", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;Ljava/util/List;)Lcom/tplink/libtapocameranetwork/model/LiveViewConfig;", "equals", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class LiveViewConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private PatrolAction patrolAction;
    private List<MarkPointInfo> patrolInfo;
    private Boolean patrolStatus;
    private QuickRespCapability quickRespCapability;
    private List<QuickRespItem> quickRespList;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/LiveViewConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/LiveViewConfig;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<LiveViewConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public LiveViewConfig fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            LiveViewConfig liveViewConfig = new LiveViewConfig(null, null, null, null, null);
            PatrolConfig patrolConfigFromMultipleResponse = PatrolConfig.INSTANCE.fromMultipleResponse(response);
            QuickResponseConfig quickResponseConfigFromMultipleResponse = QuickResponseConfig.INSTANCE.fromMultipleResponse(response);
            liveViewConfig.setPatrolInfo(patrolConfigFromMultipleResponse.getMarkPositionList());
            liveViewConfig.setPatrolAction(patrolConfigFromMultipleResponse.getPatrolAction());
            liveViewConfig.setPatrolStatus(patrolConfigFromMultipleResponse.getPatrolStatus());
            liveViewConfig.setQuickRespList(quickResponseConfigFromMultipleResponse.getQuickRespList());
            liveViewConfig.setQuickRespCapability(quickResponseConfigFromMultipleResponse.getQuickRespCapability());
            return liveViewConfig;
        }
    }

    public LiveViewConfig(Boolean bool, List<MarkPointInfo> list, PatrolAction patrolAction, QuickRespCapability quickRespCapability, List<QuickRespItem> list2) {
        this.patrolStatus = bool;
        this.patrolInfo = list;
        this.patrolAction = patrolAction;
        this.quickRespCapability = quickRespCapability;
        this.quickRespList = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveViewConfig copy$default(LiveViewConfig liveViewConfig, Boolean bool, List list, PatrolAction patrolAction, QuickRespCapability quickRespCapability, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = liveViewConfig.patrolStatus;
        }
        if ((i11 & 2) != 0) {
            list = liveViewConfig.patrolInfo;
        }
        List list3 = list;
        if ((i11 & 4) != 0) {
            patrolAction = liveViewConfig.patrolAction;
        }
        PatrolAction patrolAction2 = patrolAction;
        if ((i11 & 8) != 0) {
            quickRespCapability = liveViewConfig.quickRespCapability;
        }
        QuickRespCapability quickRespCapability2 = quickRespCapability;
        if ((i11 & 16) != 0) {
            list2 = liveViewConfig.quickRespList;
        }
        return liveViewConfig.copy(bool, list3, patrolAction2, quickRespCapability2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    public final List<MarkPointInfo> component2() {
        return this.patrolInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QuickRespCapability getQuickRespCapability() {
        return this.quickRespCapability;
    }

    public final List<QuickRespItem> component5() {
        return this.quickRespList;
    }

    public final LiveViewConfig copy(Boolean patrolStatus, List<MarkPointInfo> patrolInfo, PatrolAction patrolAction, QuickRespCapability quickRespCapability, List<QuickRespItem> quickRespList) {
        return new LiveViewConfig(patrolStatus, patrolInfo, patrolAction, quickRespCapability, quickRespList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveViewConfig)) {
            return false;
        }
        LiveViewConfig liveViewConfig = (LiveViewConfig) other;
        return j.c(this.patrolStatus, liveViewConfig.patrolStatus) && j.c(this.patrolInfo, liveViewConfig.patrolInfo) && j.c(this.patrolAction, liveViewConfig.patrolAction) && j.c(this.quickRespCapability, liveViewConfig.quickRespCapability) && j.c(this.quickRespList, liveViewConfig.quickRespList);
    }

    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    public final List<MarkPointInfo> getPatrolInfo() {
        return this.patrolInfo;
    }

    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    public final QuickRespCapability getQuickRespCapability() {
        return this.quickRespCapability;
    }

    public final List<QuickRespItem> getQuickRespList() {
        return this.quickRespList;
    }

    public int hashCode() {
        Boolean bool = this.patrolStatus;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<MarkPointInfo> list = this.patrolInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        PatrolAction patrolAction = this.patrolAction;
        int iHashCode3 = (iHashCode2 + (patrolAction == null ? 0 : patrolAction.hashCode())) * 31;
        QuickRespCapability quickRespCapability = this.quickRespCapability;
        int iHashCode4 = (iHashCode3 + (quickRespCapability == null ? 0 : quickRespCapability.hashCode())) * 31;
        List<QuickRespItem> list2 = this.quickRespList;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final void setPatrolAction(PatrolAction patrolAction) {
        this.patrolAction = patrolAction;
    }

    public final void setPatrolInfo(List<MarkPointInfo> list) {
        this.patrolInfo = list;
    }

    public final void setPatrolStatus(Boolean bool) {
        this.patrolStatus = bool;
    }

    public final void setQuickRespCapability(QuickRespCapability quickRespCapability) {
        this.quickRespCapability = quickRespCapability;
    }

    public final void setQuickRespList(List<QuickRespItem> list) {
        this.quickRespList = list;
    }

    public String toString() {
        return "LiveViewConfig(patrolStatus=" + this.patrolStatus + ", patrolInfo=" + this.patrolInfo + ", patrolAction=" + this.patrolAction + ", quickRespCapability=" + this.quickRespCapability + ", quickRespList=" + this.quickRespList + ')';
    }
}
