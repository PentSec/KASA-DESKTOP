package com.tplink.libtapocameraapi.repo.camerahub;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapocameraapi.repo.base.CameraBaseRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubBaseRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubBaseRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraBaseRepository;", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ls20/a;", "z", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class CameraHubBaseRepository extends CameraBaseRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubBaseRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
    }

    public final boolean A() {
        y20.q qVarV3 = t().v3();
        return qVarV3 != null && qVarV3.X5();
    }

    protected final s20.a z() {
        s20.a aVarI2 = t().I2();
        kotlin.jvm.internal.j.g(aVarI2, "cameraClient.cameraHubProtocolImpl");
        return aVarI2;
    }
}
