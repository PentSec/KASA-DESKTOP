package com.tplink.iot.devices.iothub.viewmodel.alarm;

import android.app.Application;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bg0.d;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libtapoiotapi.repository.parent.HubRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmConfigure;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.AlarmVolume;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.params.PlayAlarmParams;
import df0.g;
import fg0.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.m;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: HubAlarmSoundSettingsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR#\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001f\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00118\u0006¢\u0006\f\n\u0004\b&\u0010\u0015\u001a\u0004\b'\u0010\u0017R'\u0010.\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)0\"8\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010-R'\u00101\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010*\u0018\u00010)0\"8\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u0010-R\u0013\u00103\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b2\u0010\u001e¨\u0006:"}, d2 = {"Lcom/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/params/PlayAlarmParams;", "alarmParams", "Lze0/a;", "C", "F", "Lpf0/j;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "s", "D", "Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "a", "Lbg0/d;", "y", "()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", "mHubRepository", "Landroidx/lifecycle/LiveData;", "", "", "b", "Landroidx/lifecycle/LiveData;", "B", "()Landroidx/lifecycle/LiveData;", "supportAlarmTypeListLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "value", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", "r", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;", ExifInterface.LONGITUDE_EAST, "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/AlarmConfigure;)V", "alarmConfigure", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "mAlarmConfigureLiveData", "e", "v", "alarmConfigureLiveData", "Lp20/a;", "", "f", "getRequestEvent", "()Landroidx/lifecycle/MutableLiveData;", "requestEvent", "g", "z", "saveEvent", "w", "cachedAlarmConfigure", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubAlarmSoundSettingsViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ j<Object>[] f40144i = {m.h(new PropertyReference1Impl(HubAlarmSoundSettingsViewModel.class, "mHubRepository", "getMHubRepository()Lcom/tplink/libtapoiotapi/repository/parent/HubRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d mHubRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<String>> supportAlarmTypeListLiveData;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private AlarmConfigure alarmConfigure;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<AlarmConfigure> mAlarmConfigureLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AlarmConfigure> alarmConfigureLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> requestEvent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> saveEvent;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/iothub/viewmodel/alarm/HubAlarmSoundSettingsViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements d<Object, HubRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final HubRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.HubRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(ThingContext thingContext) {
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
    public HubAlarmSoundSettingsViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mHubRepository = new a(iotDeviceContext);
        MutableLiveData<List<String>> mutableLiveDataL2 = y().l2();
        kotlin.jvm.internal.j.g(mutableLiveDataL2, "mHubRepository.supportAlarmTypeListLiveData");
        this.supportAlarmTypeListLiveData = mutableLiveDataL2;
        AlarmConfigure alarmConfigureF2 = y().f2();
        this.alarmConfigure = alarmConfigureF2 != null ? AlarmConfigure.copy$default(alarmConfigureF2, null, null, 0, 7, null) : null;
        MutableLiveData<AlarmConfigure> mutableLiveData = new MutableLiveData<>(this.alarmConfigure);
        this.mAlarmConfigureLiveData = mutableLiveData;
        this.alarmConfigureLiveData = mutableLiveData;
        this.requestEvent = new MutableLiveData<>();
        this.saveEvent = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(AlarmConfigure alarmConfigure) {
        this.alarmConfigure = alarmConfigure;
        this.mAlarmConfigureLiveData.postValue(alarmConfigure);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final HubRepository y() {
        return (HubRepository) this.mHubRepository.getValue(this, f40144i[0]);
    }

    public final void A() {
        y().k2().L0();
    }

    public final LiveData<List<String>> B() {
        return this.supportAlarmTypeListLiveData;
    }

    public final ze0.a C(PlayAlarmParams alarmParams) {
        kotlin.jvm.internal.j.h(alarmParams, "alarmParams");
        ze0.a aVarW2 = y().W2(alarmParams);
        kotlin.jvm.internal.j.g(aVarW2, "mHubRepository.playRingtone(alarmParams)");
        return aVarW2;
    }

    public final void D() {
        AlarmConfigure alarmConfigure = this.alarmConfigure;
        if (alarmConfigure != null) {
            y().a3(alarmConfigure).f(RxJavaTransformersKt.n(this.saveEvent)).C();
        }
    }

    public final ze0.a F() {
        ze0.a aVarD3 = y().d3();
        kotlin.jvm.internal.j.g(aVarD3, "mHubRepository.stopRingtone()");
        return aVarD3;
    }

    public final MutableLiveData<p20.a<Integer>> getRequestEvent() {
        return this.requestEvent;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final AlarmConfigure getAlarmConfigure() {
        return this.alarmConfigure;
    }

    public final void s() {
        if (this.alarmConfigure == null) {
            q<R> qVarK = y().c2().z0(1L).k(RxJavaTransformersKt.i(this.requestEvent));
            final l<AlarmConfigure, pf0.j> lVar = new l<AlarmConfigure, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.alarm.HubAlarmSoundSettingsViewModel$getAlarmConfigure$1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(AlarmConfigure alarmConfigure) {
                    invoke2(alarmConfigure);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(AlarmConfigure alarmConfigure) {
                    this.this$0.E(alarmConfigure);
                }
            };
            q qVarG = qVarK.G(new g() { // from class: com.tplink.iot.devices.iothub.viewmodel.alarm.a
                @Override // df0.g
                public final void accept(Object obj) {
                    HubAlarmSoundSettingsViewModel.t(lVar, obj);
                }
            });
            final l<Throwable, pf0.j> lVar2 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.iothub.viewmodel.alarm.HubAlarmSoundSettingsViewModel$getAlarmConfigure$2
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
                    String str;
                    HubAlarmSoundSettingsViewModel hubAlarmSoundSettingsViewModel = this.this$0;
                    List<String> value = this.this$0.B().getValue();
                    if (value == null || (str = (String) CollectionsKt___CollectionsKt.N(value)) == null) {
                        str = "";
                    }
                    hubAlarmSoundSettingsViewModel.E(new AlarmConfigure(str, AlarmVolume.NORMAL.getValue(), 300));
                }
            };
            qVarG.E(new g() { // from class: com.tplink.iot.devices.iothub.viewmodel.alarm.b
                @Override // df0.g
                public final void accept(Object obj) {
                    HubAlarmSoundSettingsViewModel.u(lVar2, obj);
                }
            }).L0();
        }
    }

    public final LiveData<AlarmConfigure> v() {
        return this.alarmConfigureLiveData;
    }

    public final AlarmConfigure w() {
        return y().f2();
    }

    public final MutableLiveData<p20.a<Integer>> z() {
        return this.saveEvent;
    }
}
