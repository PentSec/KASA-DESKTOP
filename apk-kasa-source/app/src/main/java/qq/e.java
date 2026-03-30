package qq;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterCommissionedStatusResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterSetupInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterStartCommissionResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.RemoveFabricParams;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: IoTMatterSetupCodeViewModelDelegate.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\"\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R\"\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00118\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0015R*\u0010\"\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010!R*\u0010$\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001b\u0010!R*\u0010&\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010!R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010'¨\u0006-"}, d2 = {"Lqq/e;", "Lqq/h;", "Lpf0/j;", "f", "", "restart", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterStartCommissionResult;", "i", "d", "", "fabricIndex", "m", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "a", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "mMatterComponentProxy", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterSetupInfo;", "b", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "matterSetupInfoLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/matter/MatterCommissionedStatusResult;", "c", "commissionedStatusResultLiveData", "isBound", "e", "isSetupInfoValid", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "Landroidx/lifecycle/MutableLiveData;", "k", "()Landroidx/lifecycle/MutableLiveData;", "setupInfoRequestEvent", "g", "getCommissionedStatusRequestEvent", "j", "startCommissionRequestEvent", "Z", "mHasStartCommissioned", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtapoiotapi.iotcomponent.matter.e mMatterComponentProxy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<MatterSetupInfo> matterSetupInfoLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LiveData<MatterCommissionedStatusResult> commissionedStatusResultLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isBound;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isSetupInfoValid;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> setupInfoRequestEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> getCommissionedStatusRequestEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> startCommissionRequestEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mHasStartCommissioned;

    public e(ThingContext thingContext) {
        j.h(thingContext, "thingContext");
        String deviceIdMD5 = thingContext.getDeviceIdMD5();
        j.g(deviceIdMD5, "thingContext.deviceIdMD5");
        com.tplink.libtapoiotapi.iotcomponent.matter.e eVarF = d30.b.f(deviceIdMD5);
        this.mMatterComponentProxy = eVarF;
        this.matterSetupInfoLiveData = eVarF.a();
        this.commissionedStatusResultLiveData = eVarF.c();
        LiveData<Boolean> map = Transformations.map(c(), new Function() { // from class: qq.b
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return e.l((MatterCommissionedStatusResult) obj);
            }
        });
        j.g(map, "map(commissionedStatusRe…?.isBound() == true\n    }");
        this.isBound = map;
        LiveData<Boolean> map2 = Transformations.map(a(), new Function() { // from class: qq.c
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return e.n((MatterSetupInfo) obj);
            }
        });
        j.g(map2, "map(matterSetupInfoLiveD…?.isValid() == true\n    }");
        this.isSetupInfoValid = map2;
        this.setupInfoRequestEvent = new MutableLiveData<>();
        this.getCommissionedStatusRequestEvent = new MutableLiveData<>();
        this.startCommissionRequestEvent = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean l(MatterCommissionedStatusResult matterCommissionedStatusResult) {
        boolean z11 = false;
        if (matterCommissionedStatusResult != null && com.tplink.libtapoiotapi.iotcomponent.matter.j.b(matterCommissionedStatusResult)) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n(MatterSetupInfo matterSetupInfo) {
        boolean z11 = false;
        if (matterSetupInfo != null && com.tplink.libtapoiotapi.iotcomponent.matter.j.c(matterSetupInfo)) {
            z11 = true;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t o(q it) {
        j.h(it, "it");
        return it;
    }

    @Override // qq.h
    public LiveData<MatterSetupInfo> a() {
        return this.matterSetupInfoLiveData;
    }

    @Override // qq.h
    public LiveData<MatterCommissionedStatusResult> c() {
        return this.commissionedStatusResultLiveData;
    }

    @Override // qq.h
    public void d() {
        this.mMatterComponentProxy.d().L0();
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> e() {
        return this.getCommissionedStatusRequestEvent;
    }

    @Override // qq.h
    public void f() {
        MatterSetupInfo value = a().getValue();
        boolean z11 = false;
        if (value != null && com.tplink.libtapoiotapi.iotcomponent.matter.j.c(value)) {
            z11 = true;
        }
        if (z11) {
            return;
        }
        this.mMatterComponentProxy.l().k(RxJavaTransformersKt.i(k())).L0();
    }

    @Override // qq.h
    public q<MatterStartCommissionResult> i(boolean restart) {
        if (restart) {
            this.mHasStartCommissioned = false;
        }
        if (this.mHasStartCommissioned) {
            q<MatterStartCommissionResult> qVarK = q.K();
            j.g(qVarK, "{\n            Observable.empty()\n        }");
            return qVarK;
        }
        u uVarI = restart ? RxJavaTransformersKt.i(j()) : new u() { // from class: qq.d
            @Override // ze0.u
            public final t a(q qVar) {
                return e.o(qVar);
            }
        };
        this.mHasStartCommissioned = true;
        q<MatterStartCommissionResult> qVarZ0 = this.mMatterComponentProxy.n().k(uVarI).z0(1L);
        j.g(qVarZ0, "{\n            val compos…      .retry(1)\n        }");
        return qVarZ0;
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> j() {
        return this.startCommissionRequestEvent;
    }

    @Override // qq.h
    public MutableLiveData<p20.a<Integer>> k() {
        return this.setupInfoRequestEvent;
    }

    @Override // qq.h
    public void m(int i11) {
        this.mMatterComponentProxy.w(new RemoveFabricParams(i11)).d(this.mMatterComponentProxy.d()).k(RxJavaTransformersKt.i(e())).L0();
    }
}
