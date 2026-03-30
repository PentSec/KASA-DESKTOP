package com.tplink.iot.devicefeature.tss.viewmodel;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceProvisioneeNotifyParams;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeInfoResult;
import com.tplink.cloud.bean.device.result.DeviceProvisioneeListResult;
import com.tplink.iot.devicefeature.tss.utils.TSSUtils;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.TSSRepository;
import df0.g;
import fg0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import xc0.h;
import yf0.l;
import ze0.q;
import zy.n;

/* JADX INFO: compiled from: TSSViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\bJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eJ\u0006\u0010\u0010\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u0002J\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\"\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R%\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e0\"8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R%\u0010-\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e0\"8\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R$\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010.0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010 R'\u00104\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u00010.0\"8\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b3\u0010&R,\u00107\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u000105\u0018\u00010.0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010 R/\u0010:\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010/\u0018\u000105\u0018\u00010.0\"8\u0006¢\u0006\f\n\u0004\b8\u0010$\u001a\u0004\b9\u0010&R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006C"}, d2 = {"Lcom/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "deviceId", "Lcom/tplink/cloud/bean/device/result/DeviceProvisioneeInfoResult;", "w", "Lcom/tplink/cloud/bean/device/params/DeviceProvisioneeNotifyParams;", "params", "Lze0/q;", "Lcom/tplink/cloud/bean/common/CloudResult;", "Ljava/lang/Void;", "C", "", "y", "r", "s", "q", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "a", "Lbg0/d;", "getMTPIoTClientManager", "()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository;", "b", "u", "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository;", "mTSSRepository", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "mProvisioneeInfoListLiveData", "Landroidx/lifecycle/LiveData;", "d", "Landroidx/lifecycle/LiveData;", "getProvisioneeInfoListLiveData", "()Landroidx/lifecycle/LiveData;", "provisioneeInfoListLiveData", "e", "t", "allProvisioneeInfoListLiveData", "f", "v", "newProvisioneeInfoListLiveData", "Lp20/a;", "", "g", "mProvisioneeScanningEvent", "i", "z", "provisioneeScanningEvent", "Lzy/n;", "k", "mNotifyProvisioneeEvent", "o", "getNotifyProvisioneeEvent", "notifyProvisioneeEvent", "Lio/reactivex/disposables/a;", "p", "Lio/reactivex/disposables/a;", "mCompositeDisposable", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TSSViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f39563q = {m.h(new PropertyReference1Impl(TSSViewModel.class, "mTPIoTClientManager", "getMTPIoTClientManager()Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", 0)), m.h(new PropertyReference1Impl(TSSViewModel.class, "mTSSRepository", "getMTSSRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/TSSRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mTPIoTClientManager;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d mTSSRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<DeviceProvisioneeInfoResult>> mProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<DeviceProvisioneeInfoResult>> provisioneeInfoListLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<DeviceProvisioneeInfoResult>> allProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<DeviceProvisioneeInfoResult>> newProvisioneeInfoListLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mProvisioneeScanningEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> provisioneeScanningEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<n<Integer>>> mNotifyProvisioneeEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<n<Integer>>> notifyProvisioneeEvent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a mCompositeDisposable;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, TPIoTClientManager> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TPIoTClientManager mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, TPIoTClientManager.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TPIoTClientManager getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devicefeature/tss/viewmodel/TSSViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d<Object, TSSRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TSSRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.TSSRepository, java.lang.Object, s7.a] */
        public b(n7.b bVar) {
            ?? A = s7.b.a(bVar, TSSRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TSSRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TSSViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        zp.a aVarG = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG, "getCurrentAccountContext()");
        this.mTPIoTClientManager = new a(aVarG);
        zp.a aVarG2 = u10.a.g();
        kotlin.jvm.internal.j.g(aVarG2, "getCurrentAccountContext()");
        this.mTSSRepository = new b(aVarG2);
        MutableLiveData<List<DeviceProvisioneeInfoResult>> mutableLiveData = new MutableLiveData<>();
        this.mProvisioneeInfoListLiveData = mutableLiveData;
        this.provisioneeInfoListLiveData = mutableLiveData;
        this.allProvisioneeInfoListLiveData = u().l();
        this.newProvisioneeInfoListLiveData = u().m();
        MutableLiveData<p20.a<Integer>> mutableLiveData2 = new MutableLiveData<>();
        this.mProvisioneeScanningEvent = mutableLiveData2;
        this.provisioneeScanningEvent = mutableLiveData2;
        MutableLiveData<p20.a<n<Integer>>> mutableLiveData3 = new MutableLiveData<>();
        this.mNotifyProvisioneeEvent = mutableLiveData3;
        this.notifyProvisioneeEvent = mutableLiveData3;
        this.mCompositeDisposable = new io.reactivex.disposables.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TSSRepository u() {
        return (TSSRepository) this.mTSSRepository.getValue(this, f39563q[1]);
    }

    public final void A() {
        q<R> qVarK = u().p().k(TSSUtils.f39511a.i(this.mProvisioneeScanningEvent));
        final l<CloudResult<DeviceProvisioneeListResult>, pf0.j> lVar = new l<CloudResult<DeviceProvisioneeListResult>, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.viewmodel.TSSViewModel$getProvisioneesForTSS$disposable$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudResult<DeviceProvisioneeListResult> cloudResult) {
                invoke2(cloudResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudResult<DeviceProvisioneeListResult> cloudResult) {
                MutableLiveData mutableLiveData = this.this$0.mProvisioneeInfoListLiveData;
                DeviceProvisioneeListResult result = cloudResult.getResult();
                mutableLiveData.postValue(result != null ? result.getProvisionees() : null);
            }
        };
        this.mCompositeDisposable.c(qVarK.G(new g() { // from class: com.tplink.iot.devicefeature.tss.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                TSSViewModel.B(lVar, obj);
            }
        }).L0());
    }

    public final q<CloudResult<Void>> C(DeviceProvisioneeNotifyParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return u().t(params);
    }

    public final void q(String deviceId) {
        kotlin.jvm.internal.j.h(deviceId, "deviceId");
        u().j(h.a(deviceId));
    }

    public final void r() {
        this.mCompositeDisposable.e();
    }

    public final void s() {
        u().k();
    }

    public final LiveData<List<DeviceProvisioneeInfoResult>> t() {
        return this.allProvisioneeInfoListLiveData;
    }

    public final LiveData<List<DeviceProvisioneeInfoResult>> v() {
        return this.newProvisioneeInfoListLiveData;
    }

    public final DeviceProvisioneeInfoResult w(String deviceId) {
        if (deviceId == null || deviceId.length() == 0) {
            return null;
        }
        return u().n(deviceId);
    }

    public final List<DeviceProvisioneeInfoResult> y() {
        return u().o();
    }

    public final LiveData<p20.a<Integer>> z() {
        return this.provisioneeScanningEvent;
    }
}
