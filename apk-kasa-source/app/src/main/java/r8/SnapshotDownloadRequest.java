package r8;

import com.tplinkra.iot.common.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: r8.a, reason: from toString */
/* JADX INFO: compiled from: SnapshotDownloadRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\t\u0010\u0004\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lr8/a;", "Lcom/tplinkra/iot/common/Request;", "", "getMethod", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "deviceId", "", "b", "J", "getTimestamp", "()J", "timestamp", "<init>", "(Ljava/lang/String;J)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class SnapshotDownloadRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String deviceId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public SnapshotDownloadRequest(String deviceId, long j11) {
        j.h(deviceId, "deviceId");
        this.deviceId = deviceId;
        this.timestamp = j11;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapshotDownloadRequest)) {
            return false;
        }
        SnapshotDownloadRequest snapshotDownloadRequest = (SnapshotDownloadRequest) other;
        return j.c(this.deviceId, snapshotDownloadRequest.deviceId) && this.timestamp == snapshotDownloadRequest.timestamp;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "downloadSnapshot";
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (this.deviceId.hashCode() * 31) + Long.hashCode(this.timestamp);
    }

    public String toString() {
        return "SnapshotDownloadRequest(deviceId=" + this.deviceId + ", timestamp=" + this.timestamp + ')';
    }
}
