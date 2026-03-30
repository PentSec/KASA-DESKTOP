package com.tplink.libtapocameraapi.repo.camerahub;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.SubThingCategoryBean;
import com.tplink.iot.cloud.bean.thing.common.ThingSupportCategory;
import com.tplink.iot.cloud.bean.thing.result.SubThingScanListResult;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.AddPairingDeviceListResult;
import com.tplink.libtapocameranetwork.model.camerahub.AddScanChildDeviceInfo;
import com.tplink.libtapocameranetwork.model.camerahub.ChildDeviceIdList;
import com.tplink.libtapocameranetwork.model.camerahub.ChildInheritInfoResult;
import com.tplink.libtapocameranetwork.model.camerahub.DeviceErrorList;
import com.tplink.libtapocameranetwork.model.camerahub.GenericChildDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.PageParams;
import com.tplink.libtapocameranetwork.model.camerahub.PairingDeviceList;
import com.tplink.libtapocameranetwork.model.camerahub.ScanChildDeviceList;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.InheritInfoResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CameraHubChildControlRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\u000b\u001a\u00020\nJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002J\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010\u0012\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u0012\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00050\u0002J$\u0010\u001c\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006J$\u0010\u001d\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00022\u0006\u0010\u001f\u001a\u00020\u001eJ\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00022\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0005J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006J\u0018\u0010,\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010+\u001a\u00020*R\"\u00101\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020.\u0018\u00010\u00050-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R%\u00107\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020.\u0018\u00010\u0005028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006<"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubChildControlRepository;", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubBaseRepository;", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingSupportCategory;", "Q", "", "", "categories", "Lze0/a;", "X", "Lpf0/j;", "Y", "Lcom/tplink/libtapocameranetwork/model/camerahub/ScanChildDeviceList;", "O", "Lcom/tplink/iot/cloud/bean/thing/result/SubThingScanListResult;", "P", "Lcom/tplink/libtapocameranetwork/model/camerahub/AddScanChildDeviceInfo;", "childDeviceInfoList", "H", "Lcom/tplink/libtapocameranetwork/model/camerahub/PageParams;", "params", "Lcom/tplink/libtapocameranetwork/model/camerahub/GenericChildDeviceList;", "K", "Lcom/google/gson/j;", "getAllChildDeviceList", "deviceId", "alias", "avatar", "U", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceIdList;", "childDeviceIdList", "Lcom/tplink/libtapocameranetwork/model/camerahub/DeviceErrorList;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/libtapocameranetwork/model/camerahub/PairingDeviceList;", "N", "Lcom/tplink/libtapocameranetwork/model/camerahub/AddPairingDeviceInfo;", "pairingDeviceInfoList", "Lcom/tplink/libtapocameranetwork/model/camerahub/AddPairingDeviceListResult;", "G", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/InheritInfoResult;", "L", "", "isInherit", ExifInterface.LONGITUDE_WEST, "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/SubThingCategoryBean;", "b", "Landroidx/lifecycle/MutableLiveData;", "mSupportChildDeviceCategoryLiveData", "Landroidx/lifecycle/LiveData;", "c", "Landroidx/lifecycle/LiveData;", ExifInterface.LATITUDE_SOUTH, "()Landroidx/lifecycle/LiveData;", "supportChildDeviceCategoryLiveData", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "tpCameraDeviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubChildControlRepository extends CameraHubBaseRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<SubThingCategoryBean>> mSupportChildDeviceCategoryLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<SubThingCategoryBean>> supportChildDeviceCategoryLiveData;

    /* JADX INFO: renamed from: com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository$getAllChildDeviceList$2, reason: invalid class name */
    /* JADX INFO: compiled from: CameraHubChildControlRepository.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements yf0.l<Throwable, Boolean> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(1, g80.u.class, "isRetryException", "isRetryException(Ljava/lang/Throwable;)Z", 0);
        }

        @Override // yf0.l
        public final Boolean invoke(Throwable th2) {
            return Boolean.valueOf(g80.u.c(th2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubChildControlRepository(TPCameraDeviceContext tpCameraDeviceContext) {
        super(tpCameraDeviceContext);
        kotlin.jvm.internal.j.h(tpCameraDeviceContext, "tpCameraDeviceContext");
        MutableLiveData<List<SubThingCategoryBean>> mutableLiveData = new MutableLiveData<>();
        this.mSupportChildDeviceCategoryLiveData = mutableLiveData;
        this.supportChildDeviceCategoryLiveData = mutableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean J(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return ((Boolean) tmp0.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InheritInfoResult M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (InheritInfoResult) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.q<AddPairingDeviceListResult> G(List<AddPairingDeviceInfo> pairingDeviceInfoList) {
        kotlin.jvm.internal.j.h(pairingDeviceInfoList, "pairingDeviceInfoList");
        ze0.q<AddPairingDeviceListResult> qVarR0 = z().t(pairingDeviceInfoList).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.a H(List<AddScanChildDeviceInfo> childDeviceInfoList) {
        kotlin.jvm.internal.j.h(childDeviceInfoList, "childDeviceInfoList");
        ze0.a aVarB0 = z().b(childDeviceInfoList).k(t20.m.i()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "getCameraHubProtocolImpl…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.q<GenericChildDeviceList> K(PageParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        ze0.q<GenericChildDeviceList> qVarR0 = z().i(params).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<InheritInfoResult> L(String deviceId) {
        ze0.q qVarR0 = z().q(deviceId).k(t20.m.i()).R0(jf0.a.c());
        final CameraHubChildControlRepository$getChildIoTSubGInheritInfo$1 cameraHubChildControlRepository$getChildIoTSubGInheritInfo$1 = new yf0.l<ChildInheritInfoResult, InheritInfoResult>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository$getChildIoTSubGInheritInfo$1
            @Override // yf0.l
            public final InheritInfoResult invoke(ChildInheritInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return new InheritInfoResult(it.getInheritStatus());
            }
        };
        ze0.q<InheritInfoResult> qVarI0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubChildControlRepository.M(cameraHubChildControlRepository$getChildIoTSubGInheritInfo$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "getCameraHubProtocolImpl…eritStatus)\n            }");
        return qVarI0;
    }

    public final ze0.q<PairingDeviceList> N(List<String> categories) {
        kotlin.jvm.internal.j.h(categories, "categories");
        ze0.q<PairingDeviceList> qVarR0 = z().n(categories).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<ScanChildDeviceList> O() {
        ze0.q<ScanChildDeviceList> qVarR0 = z().r().k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<SubThingScanListResult> P(List<String> categories) {
        kotlin.jvm.internal.j.h(categories, "categories");
        ze0.q<SubThingScanListResult> qVarR0 = z().x(categories).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.q<ThingSupportCategory> Q() {
        ze0.q qVarR0 = z().o().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<ThingSupportCategory, pf0.j> lVar = new yf0.l<ThingSupportCategory, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository$getSupportChildDeviceCategory$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingSupportCategory thingSupportCategory) {
                invoke2(thingSupportCategory);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingSupportCategory thingSupportCategory) {
                this.this$0.mSupportChildDeviceCategoryLiveData.postValue(thingSupportCategory.getDeviceCategoryList());
            }
        };
        ze0.q<ThingSupportCategory> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.camerahub.a
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubChildControlRepository.R(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getSupportChildDevic…List)\n            }\n    }");
        return qVarG;
    }

    public final LiveData<List<SubThingCategoryBean>> S() {
        return this.supportChildDeviceCategoryLiveData;
    }

    public final ze0.q<DeviceErrorList> T(ChildDeviceIdList childDeviceIdList) {
        kotlin.jvm.internal.j.h(childDeviceIdList, "childDeviceIdList");
        ze0.q<DeviceErrorList> qVarR0 = z().c(childDeviceIdList).k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "getCameraHubProtocolImpl…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final ze0.a U(String deviceId, String alias, String avatar) {
        ze0.a aVarB0 = z().d(deviceId, alias, avatar).k(t20.m.i()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "getCameraHubProtocolImpl…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a V(String deviceId, String alias, String avatar) {
        ze0.a aVarB0 = z().k(deviceId, alias, avatar).k(t20.m.i()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "getCameraHubProtocolImpl…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a W(String deviceId, boolean isInherit) {
        ze0.a aVarB0 = z().s(deviceId, isInherit).k(t20.m.i()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "getCameraHubProtocolImpl…        .ignoreElements()");
        return aVarB0;
    }

    public final ze0.a X(List<String> categories) {
        kotlin.jvm.internal.j.h(categories, "categories");
        ze0.a aVarB0 = z().z(categories).k(t20.m.i()).R0(jf0.a.c()).b0();
        kotlin.jvm.internal.j.g(aVarB0, "getCameraHubProtocolImpl…        .ignoreElements()");
        return aVarB0;
    }

    public final void Y() {
        z().w().R0(jf0.a.c()).L0();
    }

    public final ze0.q<List<com.google.gson.j>> getAllChildDeviceList() {
        final PageParams pageParams = new PageParams(0);
        final ArrayList arrayList = new ArrayList();
        ze0.q<GenericChildDeviceList> qVarK = K(pageParams);
        final yf0.l<GenericChildDeviceList, List<? extends com.google.gson.j>> lVar = new yf0.l<GenericChildDeviceList, List<? extends com.google.gson.j>>() { // from class: com.tplink.libtapocameraapi.repo.camerahub.CameraHubChildControlRepository.getAllChildDeviceList.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final List<com.google.gson.j> invoke(GenericChildDeviceList genericChildDeviceList) throws Exception {
                kotlin.jvm.internal.j.h(genericChildDeviceList, "genericChildDeviceList");
                int sum = genericChildDeviceList.getSum();
                if (sum == 0) {
                    List<com.google.gson.j> childDeviceList = genericChildDeviceList.getChildDeviceList();
                    return childDeviceList == null ? arrayList : childDeviceList;
                }
                List<com.google.gson.j> childDeviceList2 = genericChildDeviceList.getChildDeviceList();
                if (childDeviceList2 != null) {
                    arrayList.addAll(childDeviceList2);
                }
                if (arrayList.size() >= sum) {
                    return arrayList;
                }
                pageParams.setStartIndex(arrayList.size());
                Exception excB = g80.u.b();
                kotlin.jvm.internal.j.g(excB, "getRetryException()");
                throw excB;
            }
        };
        ze0.q<R> qVarI0 = qVarK.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.camerahub.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return CameraHubChildControlRepository.I(lVar, obj);
            }
        });
        final AnonymousClass2 anonymousClass2 = AnonymousClass2.INSTANCE;
        ze0.q<List<com.google.gson.j>> qVarB0 = qVarI0.B0(new df0.n() { // from class: com.tplink.libtapocameraapi.repo.camerahub.d
            @Override // df0.n
            public final boolean test(Object obj) {
                return CameraHubChildControlRepository.J(anonymousClass2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarB0, "params = PageParams(0)\n …eUtils::isRetryException)");
        return qVarB0;
    }
}
