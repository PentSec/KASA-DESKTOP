package s8;

import com.tplink.hellotp.features.device.detail.camera.cvr.j0;
import com.tplinkra.iot.common.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: QueryCVRInformationResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Ls8/e;", "Lcom/tplinkra/iot/common/Response;", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "a", "Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "()Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;", "cameraCVRInformation", "<init>", "(Lcom/tplink/hellotp/features/device/detail/camera/cvr/j0;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final j0 cameraCVRInformation;

    public e(j0 cameraCVRInformation) {
        j.h(cameraCVRInformation, "cameraCVRInformation");
        this.cameraCVRInformation = cameraCVRInformation;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final j0 getCameraCVRInformation() {
        return this.cameraCVRInformation;
    }
}
