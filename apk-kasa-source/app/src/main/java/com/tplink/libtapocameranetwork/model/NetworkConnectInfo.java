package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;", "", "networkInfo", "Lcom/tplink/libtapocameranetwork/model/NetworkInfo;", "wan", "Lcom/tplink/libtapocameranetwork/model/Wan;", "(Lcom/tplink/libtapocameranetwork/model/NetworkInfo;Lcom/tplink/libtapocameranetwork/model/Wan;)V", "getNetworkInfo", "()Lcom/tplink/libtapocameranetwork/model/NetworkInfo;", "setNetworkInfo", "(Lcom/tplink/libtapocameranetwork/model/NetworkInfo;)V", "getWan", "()Lcom/tplink/libtapocameranetwork/model/Wan;", "setWan", "(Lcom/tplink/libtapocameranetwork/model/Wan;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NetworkConnectInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private NetworkInfo networkInfo;
    private Wan wan;

    /* JADX INFO: compiled from: ModelAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo$Companion;", "Lcom/tplink/libtapocameranetwork/model/UnwrapFromMultipleResponse;", "Lcom/tplink/libtapocameranetwork/model/NetworkConnectInfo;", "()V", "fromMultipleResponse", StreamControlType.RESPONSE, "Lcom/tplink/libtapocameranetwork/model/MultipleResponse;", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion implements UnwrapFromMultipleResponse<NetworkConnectInfo> {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tplink.libtapocameranetwork.model.UnwrapFromMultipleResponse
        public NetworkConnectInfo fromMultipleResponse(MultipleResponse response) {
            j.h(response, "response");
            NetworkConnectInfo networkConnectInfo = new NetworkConnectInfo(null, null);
            List<Response<Wrappers>> responses = response.getResponses();
            if (responses != null) {
                for (Response<Wrappers> response2 : responses) {
                    Wrappers result = response2.getResult();
                    String method = response2.getMethod();
                    if (j.c(method, Method.GET_CONNECTION_TYPE.getValue())) {
                        networkConnectInfo.setNetworkInfo((NetworkInfo) Model.typeCastJson(result, NetworkInfo.class));
                    } else if (j.c(method, Method.GET_DEVICE_IP_ADDRESS.getValue())) {
                        networkConnectInfo.setWan((Wan) Model.typeCast(result, Module.NETWORK, Section.WAN));
                    }
                }
            }
            return networkConnectInfo;
        }
    }

    public NetworkConnectInfo(NetworkInfo networkInfo, Wan wan) {
        this.networkInfo = networkInfo;
        this.wan = wan;
    }

    public static /* synthetic */ NetworkConnectInfo copy$default(NetworkConnectInfo networkConnectInfo, NetworkInfo networkInfo, Wan wan, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            networkInfo = networkConnectInfo.networkInfo;
        }
        if ((i11 & 2) != 0) {
            wan = networkConnectInfo.wan;
        }
        return networkConnectInfo.copy(networkInfo, wan);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Wan getWan() {
        return this.wan;
    }

    public final NetworkConnectInfo copy(NetworkInfo networkInfo, Wan wan) {
        return new NetworkConnectInfo(networkInfo, wan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkConnectInfo)) {
            return false;
        }
        NetworkConnectInfo networkConnectInfo = (NetworkConnectInfo) other;
        return j.c(this.networkInfo, networkConnectInfo.networkInfo) && j.c(this.wan, networkConnectInfo.wan);
    }

    public final NetworkInfo getNetworkInfo() {
        return this.networkInfo;
    }

    public final Wan getWan() {
        return this.wan;
    }

    public int hashCode() {
        NetworkInfo networkInfo = this.networkInfo;
        int iHashCode = (networkInfo == null ? 0 : networkInfo.hashCode()) * 31;
        Wan wan = this.wan;
        return iHashCode + (wan != null ? wan.hashCode() : 0);
    }

    public final void setNetworkInfo(NetworkInfo networkInfo) {
        this.networkInfo = networkInfo;
    }

    public final void setWan(Wan wan) {
        this.wan = wan;
    }

    public String toString() {
        return "NetworkConnectInfo(networkInfo=" + this.networkInfo + ", wan=" + this.wan + ')';
    }
}
