package s8;

import com.tplinkra.iot.common.Request;
import kotlin.Metadata;

/* JADX INFO: compiled from: QueryCVRInformationRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\r"}, d2 = {"Ls8/d;", "Lcom/tplinkra/iot/common/Request;", "", "getMethod", "", "a", "J", "b", "()J", "startTime", "endTime", "<init>", "(JJ)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long startTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long endTime;

    public d(long j11, long j12) {
        this.startTime = j11;
        this.endTime = j12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "queryCVRInformation";
    }
}
