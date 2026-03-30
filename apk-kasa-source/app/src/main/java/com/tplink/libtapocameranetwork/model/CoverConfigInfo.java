package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CoverConfigInfo;", "", "config", "Lcom/tplink/libtapocameranetwork/model/CoverConfig;", "regions", "", "Lcom/tplink/libtapocameranetwork/model/CoverConfigRegion;", "(Lcom/tplink/libtapocameranetwork/model/CoverConfig;Ljava/util/List;)V", "getConfig", "()Lcom/tplink/libtapocameranetwork/model/CoverConfig;", "setConfig", "(Lcom/tplink/libtapocameranetwork/model/CoverConfig;)V", "getRegions", "()Ljava/util/List;", "setRegions", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CoverConfigInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private CoverConfig config;
    private List<CoverConfigRegion> regions;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CoverConfigInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/CoverConfigInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<CoverConfigInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public CoverConfigInfo fromMultipleResponse(MultipleResponse response) {
            ArrayList arrayList;
            j.h(response, "response");
            CoverConfigInfo coverConfigInfo = new CoverConfigInfo(null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_COVER_CONFIG.getValue())) {
                        coverConfigInfo.setConfig((CoverConfig) Model.typeCast(result, CoverConfig.class));
                    } else if (j.c(method, Method.GET_COVER_REGION.getValue())) {
                        List list = (List) Model.typeCast(result, Module.COVER, Section.REGION_INFO);
                        if (list != null) {
                            List list2 = list;
                            arrayList = new ArrayList(s.s(list2, 10));
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                arrayList.add((CoverConfigRegion) CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
                            }
                        } else {
                            arrayList = null;
                        }
                        coverConfigInfo.setRegions(arrayList);
                    }
                }
            }
            return coverConfigInfo;
        }
    }

    public CoverConfigInfo(CoverConfig coverConfig, List<CoverConfigRegion> list) {
        this.config = coverConfig;
        this.regions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CoverConfigInfo copy$default(CoverConfigInfo coverConfigInfo, CoverConfig coverConfig, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            coverConfig = coverConfigInfo.config;
        }
        if ((i11 & 2) != 0) {
            list = coverConfigInfo.regions;
        }
        return coverConfigInfo.copy(coverConfig, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CoverConfig getConfig() {
        return this.config;
    }

    public final List<CoverConfigRegion> component2() {
        return this.regions;
    }

    public final CoverConfigInfo copy(CoverConfig config, List<CoverConfigRegion> regions) {
        return new CoverConfigInfo(config, regions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoverConfigInfo)) {
            return false;
        }
        CoverConfigInfo coverConfigInfo = (CoverConfigInfo) other;
        return j.c(this.config, coverConfigInfo.config) && j.c(this.regions, coverConfigInfo.regions);
    }

    public final CoverConfig getConfig() {
        return this.config;
    }

    public final List<CoverConfigRegion> getRegions() {
        return this.regions;
    }

    public int hashCode() {
        CoverConfig coverConfig = this.config;
        int iHashCode = (coverConfig == null ? 0 : coverConfig.hashCode()) * 31;
        List<CoverConfigRegion> list = this.regions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final void setConfig(CoverConfig coverConfig) {
        this.config = coverConfig;
    }

    public final void setRegions(List<CoverConfigRegion> list) {
        this.regions = list;
    }

    public String toString() {
        return "CoverConfigInfo(config=" + this.config + ", regions=" + this.regions + ')';
    }
}
