package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/QuickResponseConfig;", "", "quickRespCapability", "Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;", "quickRespList", "", "Lcom/tplink/libtapocameranetwork/model/QuickRespItem;", "(Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;Ljava/util/List;)V", "getQuickRespCapability", "()Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;", "setQuickRespCapability", "(Lcom/tplink/libtapocameranetwork/model/QuickRespCapability;)V", "getQuickRespList", "()Ljava/util/List;", "setQuickRespList", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class QuickResponseConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private QuickRespCapability quickRespCapability;
    private List<QuickRespItem> quickRespList;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/QuickResponseConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/QuickResponseConfig;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<QuickResponseConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public QuickResponseConfig fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            QuickResponseConfig quickResponseConfig = new QuickResponseConfig(null, null);
            for (Response<Wrappers> response2 : response.getResponses()) {
                Wrappers result = response2.getResult();
                String method = response2.getMethod();
                if (j.c(method, Method.GET_QUICK_RESP_CAPABILITY.getValue())) {
                    quickResponseConfig.setQuickRespCapability((QuickRespCapability) Model.typeCast(result, Module.QUICK_RESP, Section.CAPABILITY));
                } else if (j.c(method, Method.GET_QUICK_RESP_LIST.getValue())) {
                    quickResponseConfig.setQuickRespList(Model.extractMapList((List) Model.typeCast(result, Module.QUICK_RESP, Section.QUICK_RESP_AUDIO)));
                }
            }
            return quickResponseConfig;
        }
    }

    public QuickResponseConfig(QuickRespCapability quickRespCapability, List<QuickRespItem> list) {
        this.quickRespCapability = quickRespCapability;
        this.quickRespList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QuickResponseConfig copy$default(QuickResponseConfig quickResponseConfig, QuickRespCapability quickRespCapability, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            quickRespCapability = quickResponseConfig.quickRespCapability;
        }
        if ((i11 & 2) != 0) {
            list = quickResponseConfig.quickRespList;
        }
        return quickResponseConfig.copy(quickRespCapability, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QuickRespCapability getQuickRespCapability() {
        return this.quickRespCapability;
    }

    public final List<QuickRespItem> component2() {
        return this.quickRespList;
    }

    public final QuickResponseConfig copy(QuickRespCapability quickRespCapability, List<QuickRespItem> quickRespList) {
        return new QuickResponseConfig(quickRespCapability, quickRespList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickResponseConfig)) {
            return false;
        }
        QuickResponseConfig quickResponseConfig = (QuickResponseConfig) other;
        return j.c(this.quickRespCapability, quickResponseConfig.quickRespCapability) && j.c(this.quickRespList, quickResponseConfig.quickRespList);
    }

    public final QuickRespCapability getQuickRespCapability() {
        return this.quickRespCapability;
    }

    public final List<QuickRespItem> getQuickRespList() {
        return this.quickRespList;
    }

    public int hashCode() {
        QuickRespCapability quickRespCapability = this.quickRespCapability;
        int iHashCode = (quickRespCapability == null ? 0 : quickRespCapability.hashCode()) * 31;
        List<QuickRespItem> list = this.quickRespList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setQuickRespCapability(QuickRespCapability quickRespCapability) {
        this.quickRespCapability = quickRespCapability;
    }

    public final void setQuickRespList(List<QuickRespItem> list) {
        this.quickRespList = list;
    }

    public String toString() {
        return "QuickResponseConfig(quickRespCapability=" + this.quickRespCapability + ", quickRespList=" + this.quickRespList + ')';
    }
}
