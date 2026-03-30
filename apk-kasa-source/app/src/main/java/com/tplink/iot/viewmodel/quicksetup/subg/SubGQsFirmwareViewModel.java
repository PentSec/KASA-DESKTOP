package com.tplink.iot.viewmodel.quicksetup.subg;

import android.annotation.SuppressLint;
import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapocameraapi.repo.FirmwareRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FirmwareUpdateStatus;
import com.tplink.libtapocameranetwork.model.LatestFirmwareInfo;
import com.tplink.libtapocameranetwork.model.StartUpdateFirmwareInfo;
import com.tplink.libtapoiotapi.repository.child.SubGQuickSetupFirmwareRepository;
import com.tplink.libtapoiotnetwork.bean.common.result.ComponentBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubGQsFirmwareViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 D2\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010A\u001a\u00020@\u0012\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0017¢\u0006\u0004\bB\u0010CJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\b\u0010\b\u001a\u00020\u0002H\u0002J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0002H\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\u0012\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\b\u0010\u0011\u001a\u00020\u0002H\u0002J\u0010\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012H\u0002J\u0010\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00150\u0015H\u0002R\u0018\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\"\u001a\n \u0013*\u0004\u0018\u00010\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010+\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010*R$\u00100\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R'\u00106\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010-018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001c\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r018\u0006¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b:\u00105R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006E"}, d2 = {"Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGQsFirmwareViewModel;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "Lpf0/j;", "Q", "p0", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "P", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/iot/cloud/bean/thing/common/ThingFirmware;", "d0", "R", "t0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "fwDownloadStatus", "n0", "q0", "i0", "Lcom/tplink/libtapoiotapi/repository/child/SubGQuickSetupFirmwareRepository;", "kotlin.jvm.PlatformType", "m0", "Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "a0", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "a", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "mBaseDeviceContext", "", "b", "Z", "mIsCamera", "", "c", "Ljava/lang/String;", "mDeviceIdMD5", "d", "Lpf0/f;", "h0", "()Lcom/tplink/libtapoiotapi/repository/child/SubGQuickSetupFirmwareRepository;", "mSubGQsFirmwareRepository", "e", "g0", "()Lcom/tplink/libtapocameraapi/repo/FirmwareRepository;", "mCameraFirmwareRepository", "Landroidx/lifecycle/MutableLiveData;", "Lzy/n;", "f", "Landroidx/lifecycle/MutableLiveData;", "mFirmwareCheckResultLiveData", "Landroidx/lifecycle/LiveData;", "g", "Landroidx/lifecycle/LiveData;", "b0", "()Landroidx/lifecycle/LiveData;", "firmwareCheckResultLiveData", "i", "mFwDownloadStatusLiveData", "k", "c0", "fwDownloadStatusLiveData", "Lio/reactivex/disposables/b;", "o", "Lio/reactivex/disposables/b;", "mCameraFirmwareDisposable", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGQsFirmwareViewModel extends SubGBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPBaseDeviceContext<?> mBaseDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean mIsCamera;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mSubGQsFirmwareRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mCameraFirmwareRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<ThingFirmware>> mFirmwareCheckResultLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<ThingFirmware>> firmwareCheckResultLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<FwDownloadStatus> mFwDownloadStatusLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LiveData<FwDownloadStatus> fwDownloadStatusLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mCameraFirmwareDisposable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubGQsFirmwareViewModel(Application application, TPBaseDeviceContext<?> mBaseDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(mBaseDeviceContext, "mBaseDeviceContext");
        this.mBaseDeviceContext = mBaseDeviceContext;
        this.mIsCamera = mBaseDeviceContext instanceof TPCameraDeviceContext;
        this.mDeviceIdMD5 = mBaseDeviceContext.getDeviceIdMD5();
        this.mSubGQsFirmwareRepository = kotlin.b.b(new yf0.a<SubGQuickSetupFirmwareRepository>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$mSubGQsFirmwareRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final SubGQuickSetupFirmwareRepository invoke() {
                return this.this$0.m0();
            }
        });
        this.mCameraFirmwareRepository = kotlin.b.b(new yf0.a<FirmwareRepository>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$mCameraFirmwareRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final FirmwareRepository invoke() {
                return this.this$0.a0();
            }
        });
        MutableLiveData<zy.n<ThingFirmware>> mutableLiveData = new MutableLiveData<>();
        this.mFirmwareCheckResultLiveData = mutableLiveData;
        this.firmwareCheckResultLiveData = mutableLiveData;
        MutableLiveData<FwDownloadStatus> mutableLiveData2 = new MutableLiveData<>();
        this.mFwDownloadStatusLiveData = mutableLiveData2;
        this.fwDownloadStatusLiveData = mutableLiveData2;
    }

    private final void R() {
        com.tplink.iot.Utils.extension.m.a(this.mCameraFirmwareDisposable);
        ze0.q<LatestFirmwareInfo> qVarT = g0().T();
        final yf0.l<LatestFirmwareInfo, ThingFirmware> lVar = new yf0.l<LatestFirmwareInfo, ThingFirmware>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubCamera$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ThingFirmware invoke(LatestFirmwareInfo it) {
                kotlin.jvm.internal.j.h(it, "it");
                return g20.a.a(this.this$0.mBaseDeviceContext.getIoTDevice(), it);
            }
        };
        ze0.q<R> qVarI0 = qVarT.i0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQsFirmwareViewModel.S(lVar, obj);
            }
        });
        final yf0.l<ThingFirmware, pf0.j> lVar2 = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubCamera$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubCamera 请求Camera最新固件成功");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(0, thingFirmware));
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.r
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.T(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubCamera$3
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
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubCamera 请求失败");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(-1, null));
            }
        };
        this.mCameraFirmwareDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.s
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.U(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThingFirmware S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ThingFirmware) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void V() {
        ze0.q<List<ComponentBean>> qVarM3 = h0().M3();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubIoT$1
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
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubIoT 请求组件列表失败");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(-1, null));
            }
        };
        ze0.q<List<ComponentBean>> qVarE = qVarM3.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.t
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.W(lVar, obj);
            }
        });
        final yf0.l<List<? extends ComponentBean>, ze0.t<? extends RealTimeBatteryInfoResult>> lVar2 = new yf0.l<List<? extends ComponentBean>, ze0.t<? extends RealTimeBatteryInfoResult>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubIoT$2
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends RealTimeBatteryInfoResult> invoke(List<? extends ComponentBean> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.h0().L3();
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQsFirmwareViewModel.X(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubIoT$3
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
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubIoT 请求实时电量信息失败");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(-1, null));
            }
        };
        ze0.q qVarE2 = qVarP.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.v
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.Y(lVar3, obj);
            }
        });
        final yf0.l<RealTimeBatteryInfoResult, ze0.e> lVar4 = new yf0.l<RealTimeBatteryInfoResult, ze0.e>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$checkFirmwareLatestInfoOfSubIoT$4
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(RealTimeBatteryInfoResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                if (it.getAllowUpgrade()) {
                    return ze0.a.e();
                }
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubIoT 电量不允许固件升级");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(1, null));
                return ze0.a.p(new Throwable("Unable to upgrade due to low battery."));
            }
        };
        qVarE2.T(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQsFirmwareViewModel.Z(lVar4, obj);
            }
        }).d(d0()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FirmwareRepository a0() {
        return (FirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.e(this.mDeviceIdMD5, FirmwareRepository.class);
    }

    private final ze0.q<ThingFirmware> d0() {
        ze0.q<ThingFirmware> qVarY3 = h0().Y3();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$getLatestFirmwareInfo$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubIoT 请求最新固件成功");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(0, thingFirmware));
            }
        };
        ze0.q<ThingFirmware> qVarG = qVarY3.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.o
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.e0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$getLatestFirmwareInfo$2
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
                qb0.a.f("SubGQsFirmware", "checkFirmwareLatestInfoOfSubIoT 请求失败");
                this.this$0.mFirmwareCheckResultLiveData.postValue(new zy.n(-1, null));
            }
        };
        ze0.q<ThingFirmware> qVarE = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.p
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.f0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "private fun getLatestFir…ull))\n            }\n    }");
        return qVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final FirmwareRepository g0() {
        Object value = this.mCameraFirmwareRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mCameraFirmwareRepository>(...)");
        return (FirmwareRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubGQuickSetupFirmwareRepository h0() {
        Object value = this.mSubGQsFirmwareRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-mSubGQsFirmwareRepository>(...)");
        return (SubGQuickSetupFirmwareRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        com.tplink.iot.Utils.extension.m.a(this.mCameraFirmwareDisposable);
        ze0.q<FirmwareUpdateStatus> qVarV = g0().V();
        final SubGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$1 subGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$1 = new yf0.l<ze0.q<Object>, ze0.t<?>>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$1
            @Override // yf0.l
            public final ze0.t<?> invoke(ze0.q<Object> it) {
                kotlin.jvm.internal.j.h(it, "it");
                return it.q(60L, TimeUnit.SECONDS);
            }
        };
        ze0.q<FirmwareUpdateStatus> qVarD0 = qVarV.x0(new df0.l() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return SubGQsFirmwareViewModel.j0(subGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$1, obj);
            }
        }).D0(new t20.b(t20.b.f89862d));
        final yf0.l<FirmwareUpdateStatus, pf0.j> lVar = new yf0.l<FirmwareUpdateStatus, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FirmwareUpdateStatus firmwareUpdateStatus) {
                invoke2(firmwareUpdateStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareUpdateStatus firmwareUpdateStatus) {
                if (!kotlin.jvm.internal.j.c("normal", firmwareUpdateStatus.getStatus())) {
                    qb0.a.f("SubGQsFirmware", "getSubCameraFirmwareUpdateStatus not NORMAL status");
                    return;
                }
                com.tplink.iot.Utils.extension.m.a(this.this$0.mCameraFirmwareDisposable);
                boolean lastUpgradingSuccess = firmwareUpdateStatus.getLastUpgradingSuccess();
                if (lastUpgradingSuccess) {
                    this.this$0.mFwDownloadStatusLiveData.postValue(new FwDownloadStatus(6));
                }
                qb0.a.f("SubGQsFirmware", "getSubCameraFirmwareUpdateStatus NORMAL status, success = " + lastUpgradingSuccess);
            }
        };
        ze0.q<FirmwareUpdateStatus> qVarG = qVarD0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.m
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.k0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$getSubCameraFirmwareUpdateStatus$3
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
                this.this$0.mFwDownloadStatusLiveData.postValue(new FwDownloadStatus(3));
            }
        };
        this.mCameraFirmwareDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.n
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.l0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t j0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SubGQuickSetupFirmwareRepository m0() {
        return (SubGQuickSetupFirmwareRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(this.mDeviceIdMD5, SubGQuickSetupFirmwareRepository.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"CheckResult"})
    public final void n0(final FwDownloadStatus fwDownloadStatus) {
        this.mFwDownloadStatusLiveData.postValue(fwDownloadStatus);
        if (fwDownloadStatus == null || fwDownloadStatus.getErrorCode() != 5) {
            return;
        }
        int installTime = fwDownloadStatus.getInstallTime();
        if (installTime <= 0) {
            fwDownloadStatus.setErrorCode(6);
            this.mFwDownloadStatusLiveData.postValue(fwDownloadStatus);
        } else {
            ze0.q<Long> qVarF1 = ze0.q.f1(installTime, TimeUnit.SECONDS);
            final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$postSubIoTDownloadStatus$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                    invoke2(l11);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Long l11) {
                    fwDownloadStatus.setErrorCode(6);
                    this.mFwDownloadStatusLiveData.postValue(fwDownloadStatus);
                }
            };
            qVarF1.M0(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.q
                @Override // df0.g
                public final void accept(Object obj) {
                    SubGQsFirmwareViewModel.o0(lVar, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void q0() {
        ze0.q<StartUpdateFirmwareInfo> qVarP0 = g0().p0();
        final yf0.l<StartUpdateFirmwareInfo, pf0.j> lVar = new yf0.l<StartUpdateFirmwareInfo, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$startDownloadOfSubCamera$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(StartUpdateFirmwareInfo startUpdateFirmwareInfo) {
                invoke2(startUpdateFirmwareInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(StartUpdateFirmwareInfo startUpdateFirmwareInfo) {
                this.this$0.mFwDownloadStatusLiveData.postValue(new FwDownloadStatus(5));
                this.this$0.i0();
            }
        };
        ze0.q<StartUpdateFirmwareInfo> qVarG = qVarP0.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.x
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.r0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$startDownloadOfSubCamera$2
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
                this.this$0.mFwDownloadStatusLiveData.postValue(new FwDownloadStatus(3));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.y
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.s0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void t0() {
        qb0.a.f("SubGQsFirmware", "SubGQsFirmwareViewModel startDownload");
        ze0.q<FwDownloadStatus> qVarA4 = h0().a4();
        final yf0.l<FwDownloadStatus, pf0.j> lVar = new yf0.l<FwDownloadStatus, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$startDownloadOfSubIoT$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
                invoke2(fwDownloadStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FwDownloadStatus fwDownloadStatus) {
                this.this$0.n0(fwDownloadStatus);
            }
        };
        ze0.q<FwDownloadStatus> qVarG = qVarA4.G(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.z
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.u0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.SubGQsFirmwareViewModel$startDownloadOfSubIoT$3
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
                this.this$0.mFwDownloadStatusLiveData.postValue(new FwDownloadStatus(3));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.viewmodel.quicksetup.subg.k
            @Override // df0.g
            public final void accept(Object obj) {
                SubGQsFirmwareViewModel.v0(lVar2, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final ze0.q<FirmwareDownloadState> P() {
        ze0.q<FirmwareDownloadState> qVarCheckFirmwareDownloadState = h0().checkFirmwareDownloadState();
        kotlin.jvm.internal.j.g(qVarCheckFirmwareDownloadState, "mSubGQsFirmwareRepositor…ckFirmwareDownloadState()");
        return qVarCheckFirmwareDownloadState;
    }

    public final void Q() {
        if (this.mIsCamera) {
            R();
        } else {
            V();
        }
    }

    public final LiveData<zy.n<ThingFirmware>> b0() {
        return this.firmwareCheckResultLiveData;
    }

    public final LiveData<FwDownloadStatus> c0() {
        return this.fwDownloadStatusLiveData;
    }

    public final void p0() {
        if (this.mIsCamera) {
            q0();
        } else {
            t0();
        }
    }
}
