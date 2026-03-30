package com.tplink.iot.kasadevices.kasatrv.viewmodel;

import android.app.Application;
import androidx.arch.core.util.Function;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.GetScheduleRulesRequestParams;
import com.tplink.iot.cloud.bean.thing.result.SmartControlSchedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: compiled from: TRVSmartControlScheduleViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010E\u001a\u00020D\u0012\u0006\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\bF\u0010GJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010J\u000e\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014J\u001b\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0014H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R#\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001f\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0&8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010)R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010)R\u001f\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060&8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u0010)R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0019\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0&8F¢\u0006\u0006\u001a\u0004\bB\u0010)\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lze0/a;", "B", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "info", "I", "Lcom/tplink/iot/cloud/bean/thing/result/GetScheduleRulesRequestParams;", "params", "z", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "rule", "s", "editSchedule", "Lpf0/j;", "H", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "D", "", "currentSelectedDeviceIdMD5", "t", "targetDeviceIdMD5", "F", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "a", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "getThingContext", "()Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "b", "Lbg0/d;", "y", "()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", "mTRVRepository", "Landroidx/lifecycle/LiveData;", "c", "v", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "d", "Landroidx/lifecycle/LiveData;", "G", "trvDeviceLiveData", "e", "Landroidx/lifecycle/MutableLiveData;", "mLocalEditScheduleLiveData", "f", "C", "smartControlScheduleInfoLiveData", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "g", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "scheduleRulesLiveData", "Lp7/b;", "i", "Lp7/b;", "cloudRepoProvider", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "k", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "mTPIoTClientManager", "w", "localEditScheduleLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSmartControlScheduleViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f44210o = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVSmartControlScheduleViewModel.class, "mTRVRepository", "getMTRVRepository()Lcom/tplink/libtapoiotapi/repository/child/TRVRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(TRVSmartControlScheduleViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ThingContext thingContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mTRVRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<IoTSubDevice> trvDeviceLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<EditSchedule> mLocalEditScheduleLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleInfo> smartControlScheduleInfoLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<SmartControlScheduleRules> scheduleRulesLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p7.b cloudRepoProvider;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager mTPIoTClientManager;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, TRVRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final TRVRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.child.TRVRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, TRVRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TRVRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TRVSmartControlScheduleViewModel(Application application, ThingContext thingContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        this.thingContext = thingContext;
        this.mTRVRepository = new a(thingContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(thingContext);
        LiveData<IoTSubDevice> map = Transformations.map(v(), new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.n0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSmartControlScheduleViewModel.J((BaseALIoTDevice) obj);
            }
        });
        kotlin.jvm.internal.j.g(map, "map(alIoTDeviceLiveData)…ce as? IoTSubDevice\n    }");
        this.trvDeviceLiveData = map;
        this.mLocalEditScheduleLiveData = new MutableLiveData<>();
        this.smartControlScheduleInfoLiveData = y().h8();
        this.scheduleRulesLiveData = y().N7();
        p7.b bVarC = s7.b.c(thingContext.getAccountContext());
        kotlin.jvm.internal.j.g(bVarC, "of(thingContext.accountContext)");
        this.cloudRepoProvider = bVarC;
        p7.a aVarA = bVarC.a(TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "cloudRepoProvider.get(TP…lientManager::class.java)");
        this.mTPIoTClientManager = (TPIoTClientManager) aVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List E(TRVSmartControlScheduleViewModel this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list == null) {
            return kotlin.collections.r.i();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) obj;
            if ((es.g.e(baseALIoTDevice) || es.g.c(baseALIoTDevice)) && !kotlin.jvm.internal.j.c(baseALIoTDevice.getDeviceIdMD5(), this$0.thingContext.getDeviceIdMD5())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IoTSubDevice J(BaseALIoTDevice baseALIoTDevice) {
        Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
        if (localIoTDevice instanceof IoTSubDevice) {
            return (IoTSubDevice) localIoTDevice;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e u(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final LiveData<BaseALIoTDevice> v() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f44210o[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVRepository y() {
        return (TRVRepository) this.mTRVRepository.getValue(this, f44210o[0]);
    }

    public final LiveData<SmartControlScheduleRules> A() {
        return this.scheduleRulesLiveData;
    }

    public final ze0.a B() {
        return y().e8();
    }

    public final LiveData<SmartControlScheduleInfo> C() {
        return this.smartControlScheduleInfoLiveData;
    }

    public final MutableLiveData<List<BaseALIoTDevice>> D() {
        LiveData map = Transformations.map(this.mTPIoTClientManager.Q0(), new Function() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.o0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TRVSmartControlScheduleViewModel.E(this.f44262a, (List) obj);
            }
        });
        kotlin.jvm.internal.j.f(map, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.collections.List<com.tplink.libbasenetwork.base.BaseALIoTDevice>>");
        return (MutableLiveData) map;
    }

    public final Object F(String str, kotlin.coroutines.c<? super pf0.j> cVar) {
        ze0.a aVarB0 = ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(str, TRVRepository.class)).a8().b0();
        kotlin.jvm.internal.j.g(aVarB0, "createThing(targetDevice…        .ignoreElements()");
        Object objA = RxAwaitKt.a(aVarB0, cVar);
        return objA == kotlin.coroutines.intrinsics.b.d() ? objA : pf0.j.f86523a;
    }

    public final LiveData<IoTSubDevice> G() {
        return this.trvDeviceLiveData;
    }

    public final void H(EditSchedule editSchedule) {
        this.mLocalEditScheduleLiveData.postValue(editSchedule);
    }

    public final ze0.a I(SmartControlScheduleInfo info) {
        kotlin.jvm.internal.j.h(info, "info");
        return y().V9(info);
    }

    public final ze0.a s(EditSchedule rule) {
        kotlin.jvm.internal.j.h(rule, "rule");
        return y().w6(rule);
    }

    public final ze0.a t(String currentSelectedDeviceIdMD5) {
        kotlin.jvm.internal.j.h(currentSelectedDeviceIdMD5, "currentSelectedDeviceIdMD5");
        ze0.q<SmartControlSchedule> qVarR0 = ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(currentSelectedDeviceIdMD5, TRVRepository.class)).a8().R0(jf0.a.c());
        final yf0.l<SmartControlSchedule, ze0.e> lVar = new yf0.l<SmartControlSchedule, ze0.e>() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel$copyScheduleRulesFrom$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(SmartControlSchedule smartControlSchedule) {
                kotlin.jvm.internal.j.h(smartControlSchedule, "smartControlSchedule");
                SmartControlScheduleInfo info = smartControlSchedule.getInfo();
                return this.this$0.y().S9(SmartControlSchedule.copy$default(smartControlSchedule, info != null ? SmartControlScheduleInfo.copy$default(info, Boolean.TRUE, null, 2, null) : null, null, 2, null));
            }
        };
        ze0.a aVarT = qVarR0.T(new df0.l() { // from class: com.tplink.iot.kasadevices.kasatrv.viewmodel.p0
            @Override // df0.l
            public final Object apply(Object obj) {
                return TRVSmartControlScheduleViewModel.u(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarT, "fun copyScheduleRulesFro…dule)\n            }\n    }");
        return aVarT;
    }

    public final LiveData<EditSchedule> w() {
        return this.mLocalEditScheduleLiveData;
    }

    public final ze0.a z(GetScheduleRulesRequestParams params) {
        kotlin.jvm.internal.j.h(params, "params");
        return y().J7(params);
    }
}
