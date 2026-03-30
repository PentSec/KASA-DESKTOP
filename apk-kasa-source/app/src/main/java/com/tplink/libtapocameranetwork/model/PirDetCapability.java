package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PirDetCapability;", "", "sensitivity_level", "", "channel_count", "(Ljava/lang/String;Ljava/lang/String;)V", "getChannel_count", "()Ljava/lang/String;", "setChannel_count", "(Ljava/lang/String;)V", "getSensitivity_level", "setSensitivity_level", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PirDetCapability {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String channel_count;
    private String sensitivity_level;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PirDetCapability$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromResponse;", "Lcom/tplink/libtapocameranetwork/model/PirDetCapability;", "()V", "fromResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/Response;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromResponse<PirDetCapability> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public /* bridge */ /* synthetic */ PirDetCapability fromResponse(Response response) {
            return fromResponse((Response<Wrappers>) response);
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromResponse
        public PirDetCapability fromResponse(Response<Wrappers> response) {
            j.h(response, "response");
            Iterator<Wrapper<?>> it = response.getResult().getWrapperList().iterator();
            if (!it.hasNext()) {
                return null;
            }
            return (PirDetCapability) TypeDispatcher.INSTANCE.fromJson(String.valueOf(it.next().getData()), PirDetCapability.class);
        }
    }

    public PirDetCapability(String sensitivity_level, String channel_count) {
        j.h(sensitivity_level, "sensitivity_level");
        j.h(channel_count, "channel_count");
        this.sensitivity_level = sensitivity_level;
        this.channel_count = channel_count;
    }

    public static /* synthetic */ PirDetCapability copy$default(PirDetCapability pirDetCapability, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pirDetCapability.sensitivity_level;
        }
        if ((i11 & 2) != 0) {
            str2 = pirDetCapability.channel_count;
        }
        return pirDetCapability.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSensitivity_level() {
        return this.sensitivity_level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChannel_count() {
        return this.channel_count;
    }

    public final PirDetCapability copy(String sensitivity_level, String channel_count) {
        j.h(sensitivity_level, "sensitivity_level");
        j.h(channel_count, "channel_count");
        return new PirDetCapability(sensitivity_level, channel_count);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PirDetCapability)) {
            return false;
        }
        PirDetCapability pirDetCapability = (PirDetCapability) other;
        return j.c(this.sensitivity_level, pirDetCapability.sensitivity_level) && j.c(this.channel_count, pirDetCapability.channel_count);
    }

    public final String getChannel_count() {
        return this.channel_count;
    }

    public final String getSensitivity_level() {
        return this.sensitivity_level;
    }

    public int hashCode() {
        return (this.sensitivity_level.hashCode() * 31) + this.channel_count.hashCode();
    }

    public final void setChannel_count(String str) {
        j.h(str, "<set-?>");
        this.channel_count = str;
    }

    public final void setSensitivity_level(String str) {
        j.h(str, "<set-?>");
        this.sensitivity_level = str;
    }

    public String toString() {
        return "PirDetCapability(sensitivity_level=" + this.sensitivity_level + ", channel_count=" + this.channel_count + ')';
    }
}
