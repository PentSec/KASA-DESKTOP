package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PatrolConfig;", "", "patrolStatus", "", "patrolAction", "Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "markPositionList", "", "Lcom/tplink/libtapocameranetwork/model/MarkPointInfo;", "(Ljava/lang/Boolean;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Ljava/util/List;)V", "getMarkPositionList", "()Ljava/util/List;", "setMarkPositionList", "(Ljava/util/List;)V", "getPatrolAction", "()Lcom/tplink/libtapocameranetwork/model/PatrolAction;", "setPatrolAction", "(Lcom/tplink/libtapocameranetwork/model/PatrolAction;)V", "getPatrolStatus", "()Ljava/lang/Boolean;", "setPatrolStatus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/tplink/libtapocameranetwork/model/PatrolAction;Ljava/util/List;)Lcom/tplink/libtapocameranetwork/model/PatrolConfig;", "equals", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PatrolConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private List<MarkPointInfo> markPositionList;
    private PatrolAction patrolAction;
    private Boolean patrolStatus;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PatrolConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/PatrolConfig;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<PatrolConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public PatrolConfig fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            PatrolConfig patrolConfig = new PatrolConfig(null, null, null);
            SettingComposite settingCompositeFromMultipleResponse = SettingComposite.INSTANCE.fromMultipleResponse(response);
            patrolConfig.setPatrolStatus(settingCompositeFromMultipleResponse != null ? settingCompositeFromMultipleResponse.getPatrolStatus() : null);
            patrolConfig.setMarkPositionList(settingCompositeFromMultipleResponse != null ? settingCompositeFromMultipleResponse.getPatrolInfo() : null);
            patrolConfig.setPatrolAction(settingCompositeFromMultipleResponse != null ? settingCompositeFromMultipleResponse.getPatrolAction() : null);
            return patrolConfig;
        }
    }

    public PatrolConfig(Boolean bool, PatrolAction patrolAction, List<MarkPointInfo> list) {
        this.patrolStatus = bool;
        this.patrolAction = patrolAction;
        this.markPositionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PatrolConfig copy$default(PatrolConfig patrolConfig, Boolean bool, PatrolAction patrolAction, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = patrolConfig.patrolStatus;
        }
        if ((i11 & 2) != 0) {
            patrolAction = patrolConfig.patrolAction;
        }
        if ((i11 & 4) != 0) {
            list = patrolConfig.markPositionList;
        }
        return patrolConfig.copy(bool, patrolAction, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    public final List<MarkPointInfo> component3() {
        return this.markPositionList;
    }

    public final PatrolConfig copy(Boolean patrolStatus, PatrolAction patrolAction, List<MarkPointInfo> markPositionList) {
        return new PatrolConfig(patrolStatus, patrolAction, markPositionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PatrolConfig)) {
            return false;
        }
        PatrolConfig patrolConfig = (PatrolConfig) other;
        return j.c(this.patrolStatus, patrolConfig.patrolStatus) && j.c(this.patrolAction, patrolConfig.patrolAction) && j.c(this.markPositionList, patrolConfig.markPositionList);
    }

    public final List<MarkPointInfo> getMarkPositionList() {
        return this.markPositionList;
    }

    public final PatrolAction getPatrolAction() {
        return this.patrolAction;
    }

    public final Boolean getPatrolStatus() {
        return this.patrolStatus;
    }

    public int hashCode() {
        Boolean bool = this.patrolStatus;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        PatrolAction patrolAction = this.patrolAction;
        int iHashCode2 = (iHashCode + (patrolAction == null ? 0 : patrolAction.hashCode())) * 31;
        List<MarkPointInfo> list = this.markPositionList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setMarkPositionList(List<MarkPointInfo> list) {
        this.markPositionList = list;
    }

    public final void setPatrolAction(PatrolAction patrolAction) {
        this.patrolAction = patrolAction;
    }

    public final void setPatrolStatus(Boolean bool) {
        this.patrolStatus = bool;
    }

    public String toString() {
        return "PatrolConfig(patrolStatus=" + this.patrolStatus + ", patrolAction=" + this.patrolAction + ", markPositionList=" + this.markPositionList + ')';
    }
}
