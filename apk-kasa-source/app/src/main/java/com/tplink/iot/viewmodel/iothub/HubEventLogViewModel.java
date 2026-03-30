package com.tplink.iot.viewmodel.iothub;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.extension.DelegateUtilsKt;
import com.tplink.iot.adapter.iothub.HubEventLogItemBean;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.dailysummary.network.bean.common.SummaryConfig;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtapocameraapi.repo.CameraEventLogRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapoiotapi.repository.child.ThingEventLogRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: HubEventLogViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010J\u001a\u00020I\u0012\n\u0010L\u001a\u0006\u0012\u0002\b\u00030K¢\u0006\u0004\bM\u0010NJ\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u0004\u0018\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R%\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000101008\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b6\u00107R\"\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00103R%\u0010=\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u000101008\u0006¢\u0006\f\n\u0004\b;\u00103\u001a\u0004\b<\u00107R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000b008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00103R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000b008\u0006¢\u0006\f\n\u0004\b@\u00103\u001a\u0004\bA\u00107R\u0017\u0010F\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bC\u0010\b\u001a\u0004\bD\u0010ER\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+0!8F¢\u0006\u0006\u001a\u0004\bG\u0010%¨\u0006O"}, d2 = {"Lcom/tplink/iot/viewmodel/iothub/HubEventLogViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "allLogs", "Lpf0/j;", "Y", "O", "Z", "c0", "P", "", "timeInMillis", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LATITUDE_SOUTH, "H", "", "smartId", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "F", "", "filterSmart", "f0", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/eventlog/b;", "mThingEventLogRepository", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "b", "Lbg0/d;", "L", "()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", "mSmartRepository", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "c", "G", "()Landroidx/lifecycle/LiveData;", "alIoTDeviceLiveData", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mALIoTDevice", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/iot/adapter/iothub/a;", "e", "Landroidx/lifecycle/MediatorLiveData;", "mEventLogItemListLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "f", "Landroidx/lifecycle/MutableLiveData;", "mLogGetFinishedEvent", "g", "K", "()Landroidx/lifecycle/MutableLiveData;", "logGetFinishedEvent", "i", "mLogFilterFinishedEvent", "k", "J", "logFilterFinishedEvent", "o", "mSelectedDateInMillisLiveData", "p", "M", "selectedDateInMillisLiveData", "q", "N", "()Z", "isNoCloud", "I", "eventLogItemListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubEventLogViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f58733r = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(HubEventLogViewModel.class, "mSmartRepository", "getMSmartRepository()Lcom/tplink/libtpnetwork/IoTNetwork/repository/SmartRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(HubEventLogViewModel.class, "alIoTDeviceLiveData", "getAlIoTDeviceLiveData()Landroidx/lifecycle/LiveData;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b mThingEventLogRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mSmartRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d alIoTDeviceLiveData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final BaseALIoTDevice mALIoTDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<List<HubEventLogItemBean>> mEventLogItemListLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogGetFinishedEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logGetFinishedEvent;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> mLogFilterFinishedEvent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Boolean>> logFilterFinishedEvent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> mSelectedDateInMillisLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Long> selectedDateInMillisLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isNoCloud;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/iothub/HubEventLogViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, SmartRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SmartRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository, java.lang.Object, s7.a] */
        public a(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), SmartRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubEventLogViewModel(Application application, TPBaseDeviceContext<?> baseDeviceContext) {
        com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b aVar;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(baseDeviceContext, "baseDeviceContext");
        if (baseDeviceContext instanceof ThingContext) {
            Object objC = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c((ThingContext) baseDeviceContext, ThingEventLogRepository.class);
            kotlin.jvm.internal.j.g(objC, "{\n            IoTDeviceR…ry::class.java)\n        }");
            aVar = (com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b) objC;
        } else if (baseDeviceContext instanceof TPCameraDeviceContext) {
            Object objB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b((TPCameraDeviceContext) baseDeviceContext, CameraEventLogRepository.class);
            kotlin.jvm.internal.j.g(objB, "{\n            IoTDeviceR…ry::class.java)\n        }");
            aVar = (com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.b) objB;
        } else {
            aVar = new com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.a();
        }
        this.mThingEventLogRepository = aVar;
        this.mSmartRepository = new a(baseDeviceContext);
        this.alIoTDeviceLiveData = DelegateUtilsKt.a(baseDeviceContext);
        this.mALIoTDevice = baseDeviceContext.getIoTDevice();
        MediatorLiveData<List<HubEventLogItemBean>> mediatorLiveData = new MediatorLiveData<>();
        this.mEventLogItemListLiveData = mediatorLiveData;
        MutableLiveData<p20.a<Boolean>> mutableLiveData = new MutableLiveData<>();
        this.mLogGetFinishedEvent = mutableLiveData;
        this.logGetFinishedEvent = mutableLiveData;
        MutableLiveData<p20.a<Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this.mLogFilterFinishedEvent = mutableLiveData2;
        this.logFilterFinishedEvent = mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3 = new MutableLiveData<>();
        this.mSelectedDateInMillisLiveData = mutableLiveData3;
        this.selectedDateInMillisLiveData = mutableLiveData3;
        BaseALIoTDevice ioTDevice = baseDeviceContext.getIoTDevice();
        this.isNoCloud = ioTDevice != null ? ioTDevice.isLocalOnly() : true;
        LiveData<List<ThingEventLog>> liveDataK = aVar.k();
        final yf0.l<List<? extends ThingEventLog>, pf0.j> lVar = new yf0.l<List<? extends ThingEventLog>, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingEventLog> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingEventLog> list) {
                if (list != null) {
                    HubEventLogViewModel.this.Y(list);
                }
            }
        };
        mediatorLiveData.addSource(liveDataK, new Observer() { // from class: com.tplink.iot.viewmodel.iothub.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubEventLogViewModel.A(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final SmartRepository L() {
        return (SmartRepository) this.mSmartRepository.getValue(this, f58733r[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(HubEventLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(HubEventLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(HubEventLogViewModel this$0, long j11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSelectedDateInMillisLiveData.postValue(Long.valueOf(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y(List<? extends ThingEventLog> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BaseALIoTDevice baseALIoTDevice = this.mALIoTDevice;
        TimeZone deviceTimeZone = z.d(baseALIoTDevice != null ? baseALIoTDevice.getDeviceRegion() : null);
        for (ThingEventLog thingEventLog : list) {
            long jT = e00.a.t(thingEventLog.getTimestamp());
            kotlin.jvm.internal.j.g(deviceTimeZone, "deviceTimeZone");
            long jP = e00.a.p(jT, deviceTimeZone);
            List list2 = (List) linkedHashMap.get(Long.valueOf(jP));
            if (list2 == null) {
                linkedHashMap.put(Long.valueOf(jP), kotlin.collections.r.n(thingEventLog));
            } else {
                list2.add(thingEventLog);
            }
        }
        List listH0 = CollectionsKt___CollectionsKt.h0(linkedHashMap.keySet());
        ArrayList arrayList = new ArrayList();
        Iterator it = listH0.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            arrayList.add(new HubEventLogItemBean(1, Long.valueOf(jLongValue), null, 4, null));
            List list3 = (List) linkedHashMap.get(Long.valueOf(jLongValue));
            if (list3 != null) {
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new HubEventLogItemBean(2, null, (ThingEventLog) it2.next(), 2, null));
                }
            }
        }
        this.mEventLogItemListLiveData.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(HubEventLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogGetFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(HubEventLogViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mLogFilterFinishedEvent.postValue(new p20.a<>(Boolean.TRUE));
    }

    public final SmartInfo F(String smartId) {
        return L().h0(smartId);
    }

    public final LiveData<BaseALIoTDevice> G() {
        return (LiveData) this.alIoTDeviceLiveData.getValue(this, f58733r[1]);
    }

    public final void H() {
        List<SmartInfo> value = L().l0().getValue();
        if (value == null || value.isEmpty()) {
            L().p0().L0();
        }
    }

    public final LiveData<List<HubEventLogItemBean>> I() {
        return this.mEventLogItemListLiveData;
    }

    public final MutableLiveData<p20.a<Boolean>> J() {
        return this.logFilterFinishedEvent;
    }

    public final MutableLiveData<p20.a<Boolean>> K() {
        return this.logGetFinishedEvent;
    }

    public final MutableLiveData<Long> M() {
        return this.selectedDateInMillisLiveData;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getIsNoCloud() {
        return this.isNoCloud;
    }

    public final void O() {
        this.mThingEventLogRepository.l();
    }

    public final void P() {
        ze0.a aVarC = this.mThingEventLogRepository.c();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel$loadMoreLog$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarC.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.q
            @Override // df0.g
            public final void accept(Object obj) {
                HubEventLogViewModel.Q(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.r
            @Override // df0.a
            public final void run() {
                HubEventLogViewModel.R(this.f58768a);
            }
        }).C();
    }

    public final void S() {
        ze0.a aVarG = this.mThingEventLogRepository.g();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel$loadTriggerLogsLater$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarG.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.u
            @Override // df0.g
            public final void accept(Object obj) {
                HubEventLogViewModel.T(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.l
            @Override // df0.a
            public final void run() {
                HubEventLogViewModel.U(this.f58761a);
            }
        }).C();
    }

    public final void V(long j11) {
        final long jF = a0.f(j11);
        ze0.a aVarL = this.mThingEventLogRepository.o(jF / ((long) 1000)).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.o
            @Override // df0.a
            public final void run() {
                HubEventLogViewModel.W(this.f58764a, jF);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel$loadTriggerLogsSpecificDay$2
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
                this.this$0.mSelectedDateInMillisLiveData.postValue(0L);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.p
            @Override // df0.g
            public final void accept(Object obj) {
                HubEventLogViewModel.X(lVar, obj);
            }
        }).C();
    }

    public final void Z() {
        ze0.a aVarB = this.mThingEventLogRepository.b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel$refreshLog$1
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
                this.this$0.mLogGetFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarB.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.s
            @Override // df0.g
            public final void accept(Object obj) {
                HubEventLogViewModel.a0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.t
            @Override // df0.a
            public final void run() {
                HubEventLogViewModel.b0(this.f58770a);
            }
        }).C();
    }

    public final void c0() {
        ze0.a aVarB = this.mThingEventLogRepository.b();
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.iothub.HubEventLogViewModel$refreshLogByFilter$1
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
                this.this$0.mLogFilterFinishedEvent.postValue(new p20.a(Boolean.FALSE));
            }
        };
        aVarB.m(new df0.g() { // from class: com.tplink.iot.viewmodel.iothub.k
            @Override // df0.g
            public final void accept(Object obj) {
                HubEventLogViewModel.d0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.iothub.m
            @Override // df0.a
            public final void run() {
                HubEventLogViewModel.e0(this.f58762a);
            }
        }).C();
    }

    public final void f0(boolean z11) {
        this.mThingEventLogRepository.p(z11 ? SummaryConfig.STRATEGE_SMART : "normal");
    }
}
