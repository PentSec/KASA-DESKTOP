package com.tplink.iot.viewmodel.smart.taskdevice.hub;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingService;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.PlayAlarmParams;
import df0.g;
import fg0.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import pf0.f;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: TaskHubControlViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010H\u001a\u00020G\u0012\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u0018\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0003J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\u0010J$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0014J\u0006\u0010\u0018\u001a\u00020\u0016R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u001d\u0010)\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001f\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u000100088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010A\u001a\u0002008\u0006¢\u0006\f\n\u0004\b>\u00102\u001a\u0004\b?\u0010@R\u0017\u0010D\u001a\u00020*8\u0006¢\u0006\f\n\u0004\bB\u0010,\u001a\u0004\bC\u0010.R\u001d\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002088F¢\u0006\u0006\u001a\u0004\bE\u0010<¨\u0006M"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/taskdevice/hub/TaskHubControlViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "", "", "types", "y", "Lpf0/j;", "J", "C", "type", "M", "volume", "N", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "L", "Lcom/google/gson/j;", "u", "t", "alarmType", "Lkotlin/Function0;", "errorAction", "Lze0/a;", "H", "K", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "a", "Lbg0/d;", "z", "()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "mHubRepository", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "b", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "mThingCloudRepository", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "c", "Lpf0/f;", "B", "()Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "mThingModel", "", "d", "Z", "G", "()Z", "isTapoRemodelKasaHub", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "e", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "mAlarmConfigure", "Landroidx/lifecycle/MutableLiveData;", "f", "Landroidx/lifecycle/MutableLiveData;", "mAlarmConfigureLiveData", "Landroidx/lifecycle/LiveData;", "g", "Landroidx/lifecycle/LiveData;", "v", "()Landroidx/lifecycle/LiveData;", "alarmConfigureLiveData", "i", "w", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "cachedAlarmConfigure", "k", "F", "isSupportServiceRing", ExifInterface.LONGITUDE_EAST, "supportAlarmTypeListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TaskHubControlViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f62318o = {m.h(new PropertyReference1Impl(TaskHubControlViewModel.class, "mHubRepository", "getMHubRepository()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", 0)), m.h(new PropertyReference1Impl(TaskHubControlViewModel.class, "mThingCloudRepository", "getMThingCloudRepository()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mHubRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d mThingCloudRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mThingModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isTapoRemodelKasaHub;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private AlarmConfigure mAlarmConfigure;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<AlarmConfigure> mAlarmConfigureLiveData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AlarmConfigure> alarmConfigureLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final AlarmConfigure cachedAlarmConfigure;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportServiceRing;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/taskdevice/hub/TaskHubControlViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, ThingCloudRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final ThingCloudRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libiotcloud.repository.ThingCloudRepository, java.lang.Object, s7.a] */
        public a(n7.b bVar) {
            ?? A = s7.b.a(bVar, ThingCloudRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(this@cloudR…sitory, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ThingCloudRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/smart/taskdevice/hub/TaskHubControlViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d<Object, HubRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HubRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.HubRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public b(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, HubRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HubRepository getValue(Object thisRef, j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskHubControlViewModel(Application application, final ThingContext iotDeviceContext) {
        List<ThingService> services;
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mHubRepository = new b(iotDeviceContext);
        n7.b accountContext = iotDeviceContext.getAccountContext();
        kotlin.jvm.internal.j.g(accountContext, "iotDeviceContext.accountContext");
        this.mThingCloudRepository = new a(accountContext);
        this.mThingModel = kotlin.b.b(new yf0.a<ThingModel>() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.TaskHubControlViewModel$mThingModel$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ThingModel invoke() {
                String thingModelId;
                ThingModel thingModel = iotDeviceContext.getThingModel();
                if (thingModel != null) {
                    return thingModel;
                }
                TaskHubControlViewModel taskHubControlViewModel = this;
                ThingDevice thingDevice = iotDeviceContext.getThingDevice();
                if (thingDevice == null || (thingModelId = thingDevice.getThingModelId()) == null) {
                    return null;
                }
                kotlin.jvm.internal.j.g(thingModelId, "thingModelId");
                return taskHubControlViewModel.A().x0(thingModelId);
            }
        });
        ALIoTDevice ioTDevice = iotDeviceContext.getIoTDevice();
        boolean z11 = true;
        boolean z12 = false;
        this.isTapoRemodelKasaHub = ioTDevice != null && ioTDevice.isTapoRemodelKasaHub();
        this.mAlarmConfigure = new AlarmConfigure(y(E().getValue()), AlarmVolume.HIGH.getValue(), 300);
        MutableLiveData<AlarmConfigure> mutableLiveData = new MutableLiveData<>(this.mAlarmConfigure);
        this.mAlarmConfigureLiveData = mutableLiveData;
        this.alarmConfigureLiveData = mutableLiveData;
        this.cachedAlarmConfigure = this.mAlarmConfigure;
        ThingModel thingModelB = B();
        if (thingModelB != null && (services = thingModelB.getServices()) != null) {
            List<ThingService> list = services;
            if ((list instanceof Collection) && list.isEmpty()) {
                z11 = false;
                z12 = z11;
            } else {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.j.c("ring", ((ThingService) it.next()).getId())) {
                        break;
                    }
                }
                z11 = false;
                z12 = z11;
            }
        }
        this.isSupportServiceRing = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ThingCloudRepository A() {
        return (ThingCloudRepository) this.mThingCloudRepository.getValue(this, f62318o[1]);
    }

    private final ThingModel B() {
        return (ThingModel) this.mThingModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void J() {
        this.mAlarmConfigureLiveData.postValue(this.mAlarmConfigure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String y(List<String> types) {
        Object next;
        if (types != null) {
            Iterator<T> it = types.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.j.c((String) next, "Doorbell Ring 1")) {
                    break;
                }
            }
            String str = (String) next;
            if (str != null) {
                return str;
            }
        }
        String str2 = types != null ? (String) CollectionsKt___CollectionsKt.N(types) : null;
        return str2 == null ? "" : str2;
    }

    private final HubRepository z() {
        return (HubRepository) this.mHubRepository.getValue(this, f62318o[0]);
    }

    public final void C() {
        q<List<String>> qVarK2 = z().k2();
        final l<List<String>, pf0.j> lVar = new l<List<String>, pf0.j>() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.TaskHubControlViewModel$getSupportAlarmTypeList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<String> list) {
                boolean z11 = true;
                if (this.this$0.mAlarmConfigure.getType().length() == 0) {
                    List<String> list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        z11 = false;
                    }
                    if (z11) {
                        return;
                    }
                    TaskHubControlViewModel taskHubControlViewModel = this.this$0;
                    taskHubControlViewModel.M(taskHubControlViewModel.y(list));
                }
            }
        };
        qVarK2.G(new g() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.b
            @Override // df0.g
            public final void accept(Object obj) {
                TaskHubControlViewModel.D(lVar, obj);
            }
        }).L0();
    }

    public final LiveData<List<String>> E() {
        MutableLiveData<List<String>> mutableLiveDataL2 = z().l2();
        kotlin.jvm.internal.j.g(mutableLiveDataL2, "mHubRepository.supportAlarmTypeListLiveData");
        return mutableLiveDataL2;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getIsSupportServiceRing() {
        return this.isSupportServiceRing;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getIsTapoRemodelKasaHub() {
        return this.isTapoRemodelKasaHub;
    }

    public final ze0.a H(String alarmType, String volume, final yf0.a<pf0.j> errorAction) {
        kotlin.jvm.internal.j.h(alarmType, "alarmType");
        kotlin.jvm.internal.j.h(volume, "volume");
        kotlin.jvm.internal.j.h(errorAction, "errorAction");
        ze0.a aVarU = z().W2(new PlayAlarmParams(alarmType, volume, 0)).u(bf0.a.a());
        final l<Throwable, pf0.j> lVar = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.TaskHubControlViewModel$playRingtone$1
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
                errorAction.invoke();
            }
        };
        ze0.a aVarM = aVarU.m(new g() { // from class: com.tplink.iot.viewmodel.smart.taskdevice.hub.c
            @Override // df0.g
            public final void accept(Object obj) {
                TaskHubControlViewModel.I(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "errorAction: () -> Unit)…on.invoke()\n            }");
        return aVarM;
    }

    public final ze0.a K() {
        ze0.a aVarD3 = z().d3();
        kotlin.jvm.internal.j.g(aVarD3, "mHubRepository.stopRingtone()");
        return aVarD3;
    }

    public final void L(int i11) {
        this.mAlarmConfigure.setDuration(i11);
        J();
    }

    public final void M(String type) {
        kotlin.jvm.internal.j.h(type, "type");
        this.mAlarmConfigure.setType(type);
        J();
    }

    public final void N(String volume) {
        kotlin.jvm.internal.j.h(volume, "volume");
        this.mAlarmConfigure.setVolume(volume);
        J();
    }

    public final com.google.gson.j t() {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", "");
        jVar.r("volume", AlarmVolume.MUTE.getValue());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, 0);
        return jVar;
    }

    public final com.google.gson.j u() {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.r("type", this.mAlarmConfigure.getType());
        jVar.r("volume", this.mAlarmConfigure.getVolume());
        jVar.q(FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, Integer.valueOf(this.mAlarmConfigure.getDuration()));
        return jVar;
    }

    public final LiveData<AlarmConfigure> v() {
        return this.alarmConfigureLiveData;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final AlarmConfigure getCachedAlarmConfigure() {
        return this.cachedAlarmConfigure;
    }
}
