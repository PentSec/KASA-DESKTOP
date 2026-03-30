package com.tplink.libtapocameraapi.repo.camerahub;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.bean.ALCameraDevice;
import com.tplink.libtapocameranetwork.model.CameraInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommonCameraHubRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/camerahub/CommonCameraHubRepository;", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubBaseRepository;", "Lpf0/j;", "H", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "G", "()Landroidx/lifecycle/LiveData;", "allChildDeviceListLiveData", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CommonCameraHubRepository extends CameraHubBaseRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCameraHubRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D(String str, List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) obj;
            if (baseALIoTDevice.isSubDevice() && kotlin.jvm.internal.j.c(baseALIoTDevice.getParentDeviceIDMD5(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<List<BaseALIoTDevice>> G() {
        final String deviceIdMD5 = ((TPCameraDeviceContext) this.mThingContext).getDeviceIdMD5();
        LiveData<List<BaseALIoTDevice>> map = Transformations.map(this.mClientManager.Q0(), new Function() { // from class: com.tplink.libtapocameraapi.repo.camerahub.l0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return CommonCameraHubRepository.D(deviceIdMD5, (List) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(mClientManager.allIo…5\n            }\n        }");
        return map;
    }

    public final void H() {
        ze0.q qVarR0 = t().U2().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<CameraInfo, pf0.j> lVar = new yf0.l<CameraInfo, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CommonCameraHubRepository$getDeviceRunningInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CameraInfo cameraInfo) {
                invoke2(cameraInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CameraInfo cameraInfo) {
                if (cameraInfo.getBasicInfo() != null) {
                    ALCameraDevice ioTDevice = ((TPCameraDeviceContext) ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mThingContext).getIoTDevice();
                    if (ioTDevice != null) {
                        ioTDevice.setBasicInfo(cameraInfo.getBasicInfo());
                    }
                    ((com.tplink.libtpnetwork.IoTNetwork.repository.base.b) this.this$0).mClientManager.b3();
                }
            }
        };
        qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.k0
            @Override // df0.g
            public final void accept(Object obj) {
                CommonCameraHubRepository.I(lVar, obj);
            }
        }).L0();
    }
}
