package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UpnpMultiInfo;", "", "upnpInfo", "Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", "upnpStatus", "Lcom/tplink/libtapocameranetwork/model/UpnpStatus;", "upnpCommStatus", "Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;", "pubIp", "Lcom/tplink/libtapocameranetwork/model/PubIp;", "upnpPsk", "Lcom/tplink/libtapocameranetwork/model/UpnpPsk;", "(Lcom/tplink/libtapocameranetwork/model/UpnpInfo;Lcom/tplink/libtapocameranetwork/model/UpnpStatus;Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;Lcom/tplink/libtapocameranetwork/model/PubIp;Lcom/tplink/libtapocameranetwork/model/UpnpPsk;)V", AbstractCamera.getPubIp, "()Lcom/tplink/libtapocameranetwork/model/PubIp;", "setPubIp", "(Lcom/tplink/libtapocameranetwork/model/PubIp;)V", AbstractCamera.getUpnpCommStatus, "()Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;", AbstractCamera.setUpnpCommStatus, "(Lcom/tplink/libtapocameranetwork/model/UpnpCommStatus;)V", AbstractCamera.getUpnpInfo, "()Lcom/tplink/libtapocameranetwork/model/UpnpInfo;", AbstractCamera.setUpnpInfo, "(Lcom/tplink/libtapocameranetwork/model/UpnpInfo;)V", "getUpnpPsk", "()Lcom/tplink/libtapocameranetwork/model/UpnpPsk;", "setUpnpPsk", "(Lcom/tplink/libtapocameranetwork/model/UpnpPsk;)V", AbstractCamera.getUpnpStatus, "()Lcom/tplink/libtapocameranetwork/model/UpnpStatus;", "setUpnpStatus", "(Lcom/tplink/libtapocameranetwork/model/UpnpStatus;)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UpnpMultiInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private PubIp pubIp;
    private UpnpCommStatus upnpCommStatus;
    private UpnpInfo upnpInfo;
    private UpnpPsk upnpPsk;
    private UpnpStatus upnpStatus;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UpnpMultiInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/UpnpMultiInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<UpnpMultiInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public UpnpMultiInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            UpnpMultiInfo upnpMultiInfo = new UpnpMultiInfo(null, null, null, null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_UPNP_INFO.getValue())) {
                        upnpMultiInfo.setUpnpInfo((UpnpInfo) Model.typeCast(result, Module.UPNPC, Section.UPNPC_INFO));
                    } else if (j.c(method, Method.GET_UPNP_STATUS.getValue())) {
                        upnpMultiInfo.setUpnpStatus(new UpnpStatus(result));
                    } else if (j.c(method, Method.GET_UPNP_COMM_STATUS.getValue())) {
                        upnpMultiInfo.setUpnpCommStatus((UpnpCommStatus) Model.typeCast(result, Module.UPNPC, Section.COMMUNICATE));
                    } else if (j.c(method, Method.GET_PUB_IP.getValue())) {
                        upnpMultiInfo.setPubIp((PubIp) Model.typeCast(result, Module.UPNPC, Section.PUB_IP));
                    } else if (j.c(method, Method.GET_UPNP_PSK.getValue()) && result.getWrapperList() != null && (!result.getWrapperList().isEmpty()) && result.getWrapperList().get(0).getData() != null) {
                        upnpMultiInfo.setUpnpPsk((UpnpPsk) xc0.b.b(String.valueOf(result.getWrapperList().get(0).getData()), UpnpPsk.class));
                    }
                }
            }
            return upnpMultiInfo;
        }
    }

    public UpnpMultiInfo(UpnpInfo upnpInfo, UpnpStatus upnpStatus, UpnpCommStatus upnpCommStatus, PubIp pubIp, UpnpPsk upnpPsk) {
        this.upnpInfo = upnpInfo;
        this.upnpStatus = upnpStatus;
        this.upnpCommStatus = upnpCommStatus;
        this.pubIp = pubIp;
        this.upnpPsk = upnpPsk;
    }

    public static /* synthetic */ UpnpMultiInfo copy$default(UpnpMultiInfo upnpMultiInfo, UpnpInfo upnpInfo, UpnpStatus upnpStatus, UpnpCommStatus upnpCommStatus, PubIp pubIp, UpnpPsk upnpPsk, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            upnpInfo = upnpMultiInfo.upnpInfo;
        }
        if ((i11 & 2) != 0) {
            upnpStatus = upnpMultiInfo.upnpStatus;
        }
        UpnpStatus upnpStatus2 = upnpStatus;
        if ((i11 & 4) != 0) {
            upnpCommStatus = upnpMultiInfo.upnpCommStatus;
        }
        UpnpCommStatus upnpCommStatus2 = upnpCommStatus;
        if ((i11 & 8) != 0) {
            pubIp = upnpMultiInfo.pubIp;
        }
        PubIp pubIp2 = pubIp;
        if ((i11 & 16) != 0) {
            upnpPsk = upnpMultiInfo.upnpPsk;
        }
        return upnpMultiInfo.copy(upnpInfo, upnpStatus2, upnpCommStatus2, pubIp2, upnpPsk);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpnpStatus getUpnpStatus() {
        return this.upnpStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final UpnpCommStatus getUpnpCommStatus() {
        return this.upnpCommStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PubIp getPubIp() {
        return this.pubIp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UpnpPsk getUpnpPsk() {
        return this.upnpPsk;
    }

    public final UpnpMultiInfo copy(UpnpInfo upnpInfo, UpnpStatus upnpStatus, UpnpCommStatus upnpCommStatus, PubIp pubIp, UpnpPsk upnpPsk) {
        return new UpnpMultiInfo(upnpInfo, upnpStatus, upnpCommStatus, pubIp, upnpPsk);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpnpMultiInfo)) {
            return false;
        }
        UpnpMultiInfo upnpMultiInfo = (UpnpMultiInfo) other;
        return j.c(this.upnpInfo, upnpMultiInfo.upnpInfo) && j.c(this.upnpStatus, upnpMultiInfo.upnpStatus) && j.c(this.upnpCommStatus, upnpMultiInfo.upnpCommStatus) && j.c(this.pubIp, upnpMultiInfo.pubIp) && j.c(this.upnpPsk, upnpMultiInfo.upnpPsk);
    }

    public final PubIp getPubIp() {
        return this.pubIp;
    }

    public final UpnpCommStatus getUpnpCommStatus() {
        return this.upnpCommStatus;
    }

    public final UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    public final UpnpPsk getUpnpPsk() {
        return this.upnpPsk;
    }

    public final UpnpStatus getUpnpStatus() {
        return this.upnpStatus;
    }

    public int hashCode() {
        UpnpInfo upnpInfo = this.upnpInfo;
        int iHashCode = (upnpInfo == null ? 0 : upnpInfo.hashCode()) * 31;
        UpnpStatus upnpStatus = this.upnpStatus;
        int iHashCode2 = (iHashCode + (upnpStatus == null ? 0 : upnpStatus.hashCode())) * 31;
        UpnpCommStatus upnpCommStatus = this.upnpCommStatus;
        int iHashCode3 = (iHashCode2 + (upnpCommStatus == null ? 0 : upnpCommStatus.hashCode())) * 31;
        PubIp pubIp = this.pubIp;
        int iHashCode4 = (iHashCode3 + (pubIp == null ? 0 : pubIp.hashCode())) * 31;
        UpnpPsk upnpPsk = this.upnpPsk;
        return iHashCode4 + (upnpPsk != null ? upnpPsk.hashCode() : 0);
    }

    public final void setPubIp(PubIp pubIp) {
        this.pubIp = pubIp;
    }

    public final void setUpnpCommStatus(UpnpCommStatus upnpCommStatus) {
        this.upnpCommStatus = upnpCommStatus;
    }

    public final void setUpnpInfo(UpnpInfo upnpInfo) {
        this.upnpInfo = upnpInfo;
    }

    public final void setUpnpPsk(UpnpPsk upnpPsk) {
        this.upnpPsk = upnpPsk;
    }

    public final void setUpnpStatus(UpnpStatus upnpStatus) {
        this.upnpStatus = upnpStatus;
    }

    public String toString() {
        return "UpnpMultiInfo(upnpInfo=" + this.upnpInfo + ", upnpStatus=" + this.upnpStatus + ", upnpCommStatus=" + this.upnpCommStatus + ", pubIp=" + this.pubIp + ", upnpPsk=" + this.upnpPsk + ')';
    }
}
