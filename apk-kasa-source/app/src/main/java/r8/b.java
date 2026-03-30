package r8;

import com.tplink.libtpcommonstream.stream.control.common.ClientType;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapshotDownloadResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lr8/b;", "Lcom/tplinkra/iot/common/Response;", "", "a", "[B", "()[B", "c", "([B)V", ClientType.IMAGE, "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "d", "(Ljava/lang/Long;)V", "timestamp", "", "Ljava/lang/String;", "getDeviceId", "()Ljava/lang/String;", "setDeviceId", "(Ljava/lang/String;)V", "deviceId", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private byte[] image;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Long timestamp;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String deviceId;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final byte[] getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final void c(byte[] bArr) {
        this.image = bArr;
    }

    public final void d(Long l11) {
        this.timestamp = l11;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final void setDeviceId(String str) {
        this.deviceId = str;
    }
}
