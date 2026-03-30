package q8;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import r8.SnapshotDownloadRequest;

/* JADX INFO: compiled from: DownloadCVRSnapshotInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\"\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lq8/b;", "Lv8/a;", "Lq8/a;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplinkra/iot/IOTRequest;", "Lr8/a;", StreamControlType.REQUEST, "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "Lr8/b;", "I", "Lcom/tplink/hellotp/data/cvr/a;", "l", "Lcom/tplink/hellotp/data/cvr/a;", "getCvrSnapshotRepository", "()Lcom/tplink/hellotp/data/cvr/a;", "cvrSnapshotRepository", "cvrSnapshotInteractor", "<init>", "(Lcom/tplink/hellotp/data/cvr/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b extends v8.a implements a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.cvr.a cvrSnapshotRepository;

    public b(com.tplink.hellotp.data.cvr.a cvrSnapshotInteractor) {
        j.h(cvrSnapshotInteractor, "cvrSnapshotInteractor");
        this.cvrSnapshotRepository = cvrSnapshotInteractor;
    }

    @Override // q8.a
    public p000do.b<IOTResponse<r8.b>> I(IOTRequest<SnapshotDownloadRequest> request) {
        j.h(request, "request");
        return this.cvrSnapshotRepository.N(request);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.cvrSnapshotRepository.c(scope);
    }
}
