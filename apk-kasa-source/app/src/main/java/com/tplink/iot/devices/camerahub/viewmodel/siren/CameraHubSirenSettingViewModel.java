package com.tplink.iot.devices.camerahub.viewmodel.siren;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.iot.devices.camerahub.utils.RxJavaTransformersKt;
import com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.camerahub.SetSirenStatusResult;
import com.tplink.libtapocameranetwork.model.camerahub.SirenConfig;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusParams;
import com.tplink.libtapocameranetwork.model.camerahub.SirenTypeList;
import df0.g;
import fg0.j;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: CameraHubSirenSettingViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0006\u0010\u0003\u001a\u00020\u0002J2\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001f\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R'\u0010&\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 0\u001f8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/tplink/iot/devices/camerahub/viewmodel/siren/CameraHubSirenSettingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "t", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "sirenConfig", "Lkotlin/Function0;", "onSuccess", "onFailure", "y", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenStatusParams;", "params", "Lze0/q;", "Lcom/tplink/libtapocameranetwork/model/camerahub/SetSirenStatusResult;", "w", "Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "a", "Lbg0/d;", "q", "()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", "mSettingRepository", "Landroidx/lifecycle/LiveData;", "b", "Landroidx/lifecycle/LiveData;", "u", "()Landroidx/lifecycle/LiveData;", "sirenConfigLiveData", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "c", "v", "sirenTypeListLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "d", "Landroidx/lifecycle/MutableLiveData;", "r", "()Landroidx/lifecycle/MutableLiveData;", "requestEventLiveData", "s", "()Lcom/tplink/libtapocameranetwork/model/camerahub/SirenConfig;", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "cameraDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraHubSirenSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39774e = {m.h(new PropertyReference1Impl(CameraHubSirenSettingViewModel.class, "mSettingRepository", "getMSettingRepository()Lcom/tplink/libtapocameraapi/repo/camerahub/CameraHubSettingRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mSettingRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenConfig> sirenConfigLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SirenTypeList> sirenTypeListLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> requestEventLiveData;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/camerahub/viewmodel/siren/CameraHubSirenSettingViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, CameraHubSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final CameraHubSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.camerahub.CameraHubSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, CameraHubSettingRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraHubSettingRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraHubSirenSettingViewModel(Application application, TPCameraDeviceContext cameraDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(cameraDeviceContext, "cameraDeviceContext");
        this.mSettingRepository = new a(cameraDeviceContext);
        this.sirenConfigLiveData = q().I0();
        this.sirenTypeListLiveData = q().P0();
        this.requestEventLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final CameraHubSettingRepository q() {
        return (CameraHubSettingRepository) this.mSettingRepository.getValue(this, f39774e[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z(CameraHubSirenSettingViewModel cameraHubSirenSettingViewModel, SirenConfig sirenConfig, yf0.a aVar, yf0.a aVar2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar = null;
        }
        if ((i11 & 4) != 0) {
            aVar2 = null;
        }
        cameraHubSirenSettingViewModel.y(sirenConfig, aVar, aVar2);
    }

    public final MutableLiveData<p20.a<Integer>> r() {
        return this.requestEventLiveData;
    }

    public final SirenConfig s() {
        return q().getMSirenConfig();
    }

    public final void t() {
        ze0.a aVarB0 = q().G0().b0();
        if (this.sirenConfigLiveData.getValue() == null) {
            aVarB0.f(RxJavaTransformersKt.e(this.requestEventLiveData)).C();
        } else {
            aVarB0.C();
        }
    }

    public final LiveData<SirenConfig> u() {
        return this.sirenConfigLiveData;
    }

    public final LiveData<SirenTypeList> v() {
        return this.sirenTypeListLiveData;
    }

    public final q<SetSirenStatusResult> w(SirenStatusParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return q().S0(params);
    }

    public final void y(SirenConfig sirenConfig, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        kotlin.jvm.internal.j.h(sirenConfig, "sirenConfig");
        ze0.a aVarL = q().p1(sirenConfig).b0().f(RxJavaTransformersKt.e(this.requestEventLiveData)).u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.devices.camerahub.viewmodel.siren.a
            @Override // df0.a
            public final void run() {
                CameraHubSirenSettingViewModel.A(aVar);
            }
        });
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.camerahub.viewmodel.siren.CameraHubSirenSettingViewModel$setSirenConfig$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                yf0.a<pf0.j> aVar3 = aVar2;
                if (aVar3 != null) {
                    aVar3.invoke();
                }
            }
        };
        aVarL.m(new g() { // from class: com.tplink.iot.devices.camerahub.viewmodel.siren.b
            @Override // df0.g
            public final void accept(Object obj) {
                CameraHubSirenSettingViewModel.B(lVar, obj);
            }
        }).C();
    }
}
