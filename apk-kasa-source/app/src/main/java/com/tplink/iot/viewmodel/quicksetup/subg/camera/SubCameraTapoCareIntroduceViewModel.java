package com.tplink.iot.viewmodel.quicksetup.subg.camera;

import android.app.Application;
import android.util.Pair;
import com.tplink.iot.cloud.bean.cloudvideo.common.OrderInfo;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.libiotcloud.bean.cloudvideo.DeviceCloudProductV2;
import com.tplink.libiotcloud.repository.CloudVideoRepository;
import df0.c;
import df0.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;
import yf0.p;
import ze0.q;

/* JADX INFO: compiled from: SubCameraTapoCareIntroduceViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00060\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u0006R*\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/camera/SubCameraTapoCareIntroduceViewModel;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "deviceId", "deviceType", "Lze0/q;", "Landroid/util/Pair;", "Lcom/tplink/libiotcloud/bean/cloudvideo/DeviceCloudProductV2;", "", "Lcom/tplink/iot/cloud/bean/cloudvideo/common/OrderInfo;", "r", "", "v", "u", "a", "Landroid/util/Pair;", "mTapoCareInfo", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraTapoCareIntroduceViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Pair<DeviceCloudProductV2, List<OrderInfo>> mTapoCareInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubCameraTapoCareIntroduceViewModel(Application application) {
        super(application);
        j.h(application, "application");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair s(p tmp0, Object obj, Object obj2) {
        j.h(tmp0, "$tmp0");
        return (Pair) tmp0.mo6invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final q<Pair<DeviceCloudProductV2, List<OrderInfo>>> r(String deviceId, String deviceType) {
        if (deviceId == null || deviceId.length() == 0) {
            q<Pair<DeviceCloudProductV2, List<OrderInfo>>> qVarL = q.L(new Exception("checkTrialResult: deviceId is null"));
            j.g(qVarL, "error(Exception(\"checkTr…sult: deviceId is null\"))");
            return qVarL;
        }
        if (deviceId == null || deviceId.length() == 0) {
            q<Pair<DeviceCloudProductV2, List<OrderInfo>>> qVarL2 = q.L(new Exception("checkTrialResult: deviceType is null"));
            j.g(qVarL2, "error(Exception(\"checkTr…lt: deviceType is null\"))");
            return qVarL2;
        }
        CloudVideoRepository cloudVideoRepository = (CloudVideoRepository) s7.b.a(u10.a.g(), CloudVideoRepository.class);
        q<DeviceCloudProductV2> qVarK0 = cloudVideoRepository.k0(deviceId, deviceType);
        q<List<OrderInfo>> qVarB0 = cloudVideoRepository.B0();
        final SubCameraTapoCareIntroduceViewModel$checkTrialResult$1 subCameraTapoCareIntroduceViewModel$checkTrialResult$1 = new p<DeviceCloudProductV2, List<OrderInfo>, Pair<DeviceCloudProductV2, List<OrderInfo>>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel$checkTrialResult$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Pair<DeviceCloudProductV2, List<OrderInfo>> mo6invoke(DeviceCloudProductV2 deviceCloudProduct, List<OrderInfo> orderInfos) {
                j.h(deviceCloudProduct, "deviceCloudProduct");
                j.h(orderInfos, "orderInfos");
                return new Pair<>(deviceCloudProduct, orderInfos);
            }
        };
        q qVarM1 = q.m1(qVarK0, qVarB0, new c() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camera.a
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return SubCameraTapoCareIntroduceViewModel.s(subCameraTapoCareIntroduceViewModel$checkTrialResult$1, obj, obj2);
            }
        });
        final l<Pair<DeviceCloudProductV2, List<OrderInfo>>, pf0.j> lVar = new l<Pair<DeviceCloudProductV2, List<OrderInfo>>, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraTapoCareIntroduceViewModel$checkTrialResult$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
                invoke2(pair);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<DeviceCloudProductV2, List<OrderInfo>> pair) {
                this.this$0.mTapoCareInfo = pair;
            }
        };
        q<Pair<DeviceCloudProductV2, List<OrderInfo>>> qVarG = qVarM1.G(new g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.camera.b
            @Override // df0.g
            public final void accept(Object obj) {
                SubCameraTapoCareIntroduceViewModel.t(lVar, obj);
            }
        });
        j.g(qVarG, "fun checkTrialResult(dev…Info = it\n        }\n    }");
        return qVarG;
    }

    public final Pair<DeviceCloudProductV2, List<OrderInfo>> u() {
        return this.mTapoCareInfo;
    }

    public final boolean v() {
        Pair<DeviceCloudProductV2, List<OrderInfo>> pair = this.mTapoCareInfo;
        return yz.b.i(pair != null ? (DeviceCloudProductV2) pair.first : null);
    }
}
