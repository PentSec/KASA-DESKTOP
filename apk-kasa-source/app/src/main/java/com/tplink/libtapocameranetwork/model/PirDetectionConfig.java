package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "channel_enabled", "", "sensitivityList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getChannel_enabled", "()Ljava/util/List;", "setChannel_enabled", "(Ljava/util/List;)V", "getEnabled", "()Ljava/lang/String;", "setEnabled", "(Ljava/lang/String;)V", "getSensitivityList", "setSensitivityList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PirDetectionConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @z3.c("channel_enabled")
    private List<String> channel_enabled;
    private String enabled;

    @z3.c("sensitivity")
    private List<String> sensitivityList;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<PirDetectionConfig> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ PirDetectionConfig fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public PirDetectionConfig fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
            if (!it.hasNext()) {
                return null;
            }
            return (PirDetectionConfig) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), PirDetectionConfig.class);
        }
    }

    public PirDetectionConfig() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PirDetectionConfig copy$default(PirDetectionConfig pirDetectionConfig, String str, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pirDetectionConfig.enabled;
        }
        if ((i11 & 2) != 0) {
            list = pirDetectionConfig.channel_enabled;
        }
        if ((i11 & 4) != 0) {
            list2 = pirDetectionConfig.sensitivityList;
        }
        return pirDetectionConfig.copy(str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    public final List<String> component2() {
        return this.channel_enabled;
    }

    public final List<String> component3() {
        return this.sensitivityList;
    }

    public final PirDetectionConfig copy(String enabled, List<String> channel_enabled, List<String> sensitivityList) {
        j.h(channel_enabled, "channel_enabled");
        j.h(sensitivityList, "sensitivityList");
        return new PirDetectionConfig(enabled, channel_enabled, sensitivityList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PirDetectionConfig)) {
            return false;
        }
        PirDetectionConfig pirDetectionConfig = (PirDetectionConfig) other;
        return j.c(this.enabled, pirDetectionConfig.enabled) && j.c(this.channel_enabled, pirDetectionConfig.channel_enabled) && j.c(this.sensitivityList, pirDetectionConfig.sensitivityList);
    }

    public final List<String> getChannel_enabled() {
        return this.channel_enabled;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final List<String> getSensitivityList() {
        return this.sensitivityList;
    }

    public int hashCode() {
        String str = this.enabled;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.channel_enabled.hashCode()) * 31) + this.sensitivityList.hashCode();
    }

    public final void setChannel_enabled(List<String> list) {
        j.h(list, "<set-?>");
        this.channel_enabled = list;
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public final void setSensitivityList(List<String> list) {
        j.h(list, "<set-?>");
        this.sensitivityList = list;
    }

    public String toString() {
        return "PirDetectionConfig(enabled=" + this.enabled + ", channel_enabled=" + this.channel_enabled + ", sensitivityList=" + this.sensitivityList + ')';
    }

    public PirDetectionConfig(String str, List<String> channel_enabled, List<String> sensitivityList) {
        j.h(channel_enabled, "channel_enabled");
        j.h(sensitivityList, "sensitivityList");
        this.enabled = str;
        this.channel_enabled = channel_enabled;
        this.sensitivityList = sensitivityList;
    }

    public /* synthetic */ PirDetectionConfig(String str, List list, List list2, int i11, f fVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? new ArrayList() : list, (i11 & 4) != 0 ? new ArrayList() : list2);
    }
}
