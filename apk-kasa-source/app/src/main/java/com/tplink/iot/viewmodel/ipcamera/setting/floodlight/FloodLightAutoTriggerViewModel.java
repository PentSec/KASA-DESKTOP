package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.DetectionSettingRepository;
import com.tplink.libtapocameraapi.repo.FloodLightSettingRepository;
import com.tplink.libtapocameraapi.repo.PirDetectionRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.FloodLightConfig;
import com.tplink.libtapocameranetwork.model.PirDetectionConfig;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: FloodLightAutoTriggerViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004J\u001e\u0010\u000e\u001a\u00020\u00022\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000bj\b\u0012\u0004\u0012\u00020\u0004`\fJ\u0006\u0010\u0010\u001a\u00020\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R%\u0010 \u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00070\u00070\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR%\u0010#\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\u00070\u00070\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020'0\u001a8\u0006¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001fR#\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040+0\u001a8\u0006¢\u0006\f\n\u0004\b,\u0010\u001d\u001a\u0004\b-\u0010\u001fR\u0017\u00104\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006G"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/FloodLightAutoTriggerViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "P", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "X", "", "area", "channelEnabled", "c0", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sensitivityList", "h0", "Lcom/tplink/libtapocameranetwork/model/PirDetectionConfig;", "L", "Landroidx/databinding/ObservableBoolean;", "a", "Landroidx/databinding/ObservableBoolean;", "J", "()Landroidx/databinding/ObservableBoolean;", "imageDetectionChecked", "b", "O", "isLoading", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "c", "Landroidx/lifecycle/MutableLiveData;", "N", "()Landroidx/lifecycle/MutableLiveData;", "sensitivityProgress", "d", "M", "sensitivityMax", "e", "I", "failedMessage", "", "f", "H", "detectionInfoReady", "", "g", "G", "channelsEnabled", "Lcom/tplink/libtapocameraapi/repo/PirDetectionRepository;", "i", "Lcom/tplink/libtapocameraapi/repo/PirDetectionRepository;", "K", "()Lcom/tplink/libtapocameraapi/repo/PirDetectionRepository;", "mPirRepository", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "k", "Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "getMFloodLightSettingRepository", "()Lcom/tplink/libtapocameraapi/repo/FloodLightSettingRepository;", "mFloodLightSettingRepository", "Lcom/tplink/libtapocameraapi/repo/DetectionSettingRepository;", "o", "Lcom/tplink/libtapocameraapi/repo/DetectionSettingRepository;", "getMDetectionRepository", "()Lcom/tplink/libtapocameraapi/repo/DetectionSettingRepository;", "mDetectionRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FloodLightAutoTriggerViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean imageDetectionChecked;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> sensitivityProgress;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> sensitivityMax;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> failedMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> detectionInfoReady;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<String>> channelsEnabled;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final PirDetectionRepository mPirRepository;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final FloodLightSettingRepository mFloodLightSettingRepository;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final DetectionSettingRepository mDetectionRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloodLightAutoTriggerViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.imageDetectionChecked = new ObservableBoolean(false);
        this.isLoading = new ObservableBoolean(false);
        this.sensitivityProgress = new MutableLiveData<>(10);
        this.sensitivityMax = new MutableLiveData<>(10);
        this.failedMessage = new MutableLiveData<>();
        this.detectionInfoReady = new MutableLiveData<>(Boolean.FALSE);
        this.channelsEnabled = new MutableLiveData<>();
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, PirDetectionRepository.class);
        kotlin.jvm.internal.j.g(bVarB, "create(deviceContext, Pi…onRepository::class.java)");
        this.mPirRepository = (PirDetectionRepository) bVarB;
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB2 = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, FloodLightSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB2, "create(deviceContext, Fl…ngRepository::class.java)");
        this.mFloodLightSettingRepository = (FloodLightSettingRepository) bVarB2;
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarB3 = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(deviceContext, DetectionSettingRepository.class);
        kotlin.jvm.internal.j.g(bVarB3, "create(deviceContext, De…ngRepository::class.java)");
        this.mDetectionRepository = (DetectionSettingRepository) bVarB3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final pf0.j U(yf0.p tmp0, Object obj, Object obj2) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (pf0.j) tmp0.mo6invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(FloodLightAutoTriggerViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(FloodLightAutoTriggerViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(FloodLightAutoTriggerViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.isLoading.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(FloodLightAutoTriggerViewModel this$0, ArrayList sensitivityList) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(sensitivityList, "$sensitivityList");
        MutableLiveData<Integer> mutableLiveData = this$0.sensitivityProgress;
        Object obj = sensitivityList.get(0);
        kotlin.jvm.internal.j.g(obj, "sensitivityList[0]");
        mutableLiveData.setValue(Integer.valueOf(Integer.parseInt((String) obj)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<List<String>> G() {
        return this.channelsEnabled;
    }

    public final MutableLiveData<Boolean> H() {
        return this.detectionInfoReady;
    }

    public final MutableLiveData<String> I() {
        return this.failedMessage;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final ObservableBoolean getImageDetectionChecked() {
        return this.imageDetectionChecked;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final PirDetectionRepository getMPirRepository() {
        return this.mPirRepository;
    }

    public final PirDetectionConfig L() {
        return this.mPirRepository.g2();
    }

    public final MutableLiveData<Integer> M() {
        return this.sensitivityMax;
    }

    public final MutableLiveData<Integer> N() {
        return this.sensitivityProgress;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final ObservableBoolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void P() {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel.P():void");
    }

    public final void X(String enabled) {
        kotlin.jvm.internal.j.h(enabled, "enabled");
        FloodLightConfig floodLightConfigT2 = this.mFloodLightSettingRepository.getMFloodLightConfigCache();
        ze0.a aVarE2 = this.mFloodLightSettingRepository.E2(floodLightConfigT2.copy((1791 & 1) != 0 ? floodLightConfigT2.intensityLevel : null, (1791 & 2) != 0 ? floodLightConfigT2.manualDuration : null, (1791 & 4) != 0 ? floodLightConfigT2.triggerDuration : null, (1791 & 8) != 0 ? floodLightConfigT2.armingScheduleMode : null, (1791 & 16) != 0 ? floodLightConfigT2.autoOffEnabled : null, (1791 & 32) != 0 ? floodLightConfigT2.lightScheduleEnabled : null, (1791 & 64) != 0 ? floodLightConfigT2.sunriseOffset : null, (1791 & 128) != 0 ? floodLightConfigT2.sunsetOffset : null, (1791 & 256) != 0 ? floodLightConfigT2.imgDetRriEnabled : enabled, (1791 & 512) != 0 ? floodLightConfigT2.startTime : null, (1791 & 1024) != 0 ? floodLightConfigT2.endTime : null));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel$setImageDetectionEnabled$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.a aVarO = aVarE2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.a0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoTriggerViewModel.b0(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel$setImageDetectionEnabled$2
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
                this.this$0.getImageDetectionChecked().notifyChange();
                this.this$0.I().postValue(this.this$0.getApplication().getString(R.string.general_failed));
            }
        };
        aVarO.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.b0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoTriggerViewModel.Y(lVar2, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.c0
            @Override // df0.a
            public final void run() {
                FloodLightAutoTriggerViewModel.Z();
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.d0
            @Override // df0.a
            public final void run() {
                FloodLightAutoTriggerViewModel.a0(this.f61071a);
            }
        }).C();
    }

    public final void c0(int i11, String channelEnabled) {
        kotlin.jvm.internal.j.h(channelEnabled, "channelEnabled");
        List<String> channel_enabled = this.mPirRepository.getMPirDetectionConfigCache().getChannel_enabled();
        if (channel_enabled == null || channel_enabled.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < 3; i12++) {
            if (i12 == i11) {
                arrayList.add(channelEnabled);
            } else {
                arrayList.add(this.mPirRepository.getMPirDetectionConfigCache().getChannel_enabled().get(i12));
            }
        }
        ze0.a aVarI2 = this.mPirRepository.i2(PirDetectionConfig.copy$default(this.mPirRepository.getMPirDetectionConfigCache(), null, arrayList, null, 5, null));
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel$setPitDetAreaEnabled$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.getIsLoading().set(true);
            }
        };
        ze0.a aVarL = aVarI2.o(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.k0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoTriggerViewModel.d0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.l0
            @Override // df0.a
            public final void run() {
                FloodLightAutoTriggerViewModel.e0();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel$setPitDetAreaEnabled$3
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
                this.this$0.I().postValue(this.this$0.getApplication().getString(R.string.general_failed));
                this.this$0.G().postValue(this.this$0.getMPirRepository().getMPirDetectionConfigCache().getChannel_enabled());
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.m0
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoTriggerViewModel.f0(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.x
            @Override // df0.a
            public final void run() {
                FloodLightAutoTriggerViewModel.g0(this.f61119a);
            }
        }).C();
    }

    public final void h0(final ArrayList<String> sensitivityList) {
        kotlin.jvm.internal.j.h(sensitivityList, "sensitivityList");
        ze0.a aVarL = this.mPirRepository.i2(PirDetectionConfig.copy$default(this.mPirRepository.getMPirDetectionConfigCache(), null, null, sensitivityList, 3, null)).l(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.y
            @Override // df0.a
            public final void run() {
                FloodLightAutoTriggerViewModel.i0(this.f61121a, sensitivityList);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel$setPitDetSensitivity$2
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
                this.this$0.N().setValue(this.this$0.N().getValue());
                this.this$0.I().postValue(this.this$0.getApplication().getString(R.string.general_failed));
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.z
            @Override // df0.g
            public final void accept(Object obj) {
                FloodLightAutoTriggerViewModel.j0(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0() {
    }
}
