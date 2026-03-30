package com.tplink.iot.viewmodel.ipcamera.setting.floodlight;

import android.app.Application;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.libtapocameraapi.repo.AlarmSettingRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.SetMsgAlarmInfo;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: compiled from: AlarmDurationViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0002J2\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\tR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R'\u0010\u0017\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00140\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001b\u0010\u001d\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006,"}, d2 = {"Lcom/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmDurationViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lpf0/j;", "v", "", "homeAwayStatus", "u", "y", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lkotlin/Function0;", "onSuccess", "onFailure", "z", "Landroidx/lifecycle/MutableLiveData;", "", "a", "Landroidx/lifecycle/MutableLiveData;", "s", "()Landroidx/lifecycle/MutableLiveData;", "alarmInfoLiveData", "Lp20/a;", "b", "getRequestEvent", "requestEvent", "Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "c", "Lbg0/d;", "t", "()Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", "mRepository", "d", "I", "getMHomeAwayStatus$annotations", "()V", "mHomeAwayStatus", "e", "Ljava/lang/String;", "mDeviceIdMD5", "Landroid/app/Application;", "application", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlarmDurationViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f60988f = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(AlarmDurationViewModel.class, "mRepository", "getMRepository()Lcom/tplink/libtapocameraapi/repo/AlarmSettingRepository;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> alarmInfoLiveData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> requestEvent;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mHomeAwayStatus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/viewmodel/ipcamera/setting/floodlight/AlarmDurationViewModel$a", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements bg0.d<Object, AlarmSettingRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final AlarmSettingRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapocameraapi.repo.AlarmSettingRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public a(TPCameraDeviceContext tPCameraDeviceContext) {
            ?? B = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.b(tPCameraDeviceContext, AlarmSettingRepository.class);
            kotlin.jvm.internal.j.g(B, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = B;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public AlarmSettingRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlarmDurationViewModel(Application application, TPCameraDeviceContext deviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.alarmInfoLiveData = new MutableLiveData<>();
        this.requestEvent = new MutableLiveData<>();
        this.mRepository = new a(deviceContext);
        String deviceIdMD5 = deviceContext.getDeviceIdMD5();
        kotlin.jvm.internal.j.g(deviceIdMD5, "deviceContext.deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(yf0.a aVar) {
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(int i11, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(info, "info");
        info.p0(i11);
    }

    private final void v() {
        z70.o.s(this.mDeviceIdMD5, this.mHomeAwayStatus == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.d
            @Override // h80.b
            public final void a(Object obj) {
                AlarmDurationViewModel.w(this.f61070a, (com.tplink.libtpmediaother.database.model.e) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(AlarmDurationViewModel this$0, com.tplink.libtpmediaother.database.model.e info) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(info, "info");
        if (info.e() == -1) {
            this$0.alarmInfoLiveData.postValue(this$0.t().E().b());
        } else {
            this$0.alarmInfoLiveData.postValue(String.valueOf(info.e()));
        }
    }

    public final MutableLiveData<p20.a<Integer>> getRequestEvent() {
        return this.requestEvent;
    }

    public final MutableLiveData<String> s() {
        return this.alarmInfoLiveData;
    }

    public final AlarmSettingRepository t() {
        return (AlarmSettingRepository) this.mRepository.getValue(this, f60988f[0]);
    }

    public final void u(int i11) {
        this.mHomeAwayStatus = i11;
        if (i11 == 3) {
            y();
        } else {
            v();
        }
    }

    public final void y() {
        n20.c cVarE = t().E();
        if (cVarE != null) {
            this.alarmInfoLiveData.postValue(cVarE.b());
        }
    }

    public final void z(final int i11, final yf0.a<pf0.j> aVar, final yf0.a<pf0.j> aVar2) {
        int i12 = this.mHomeAwayStatus;
        if (i12 == 3) {
            ze0.q qVarB = t().h1(new SetMsgAlarmInfo(null, null, null, null, null, null, null, String.valueOf(i11), BR.liveTagVisible, null)).k(RxJavaTransformersKt.i(this.requestEvent)).B(new df0.a() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.a
                @Override // df0.a
                public final void run() {
                    AlarmDurationViewModel.A(aVar);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmDurationViewModel$setAlarmDuration$2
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
                    this.s().postValue(this.s().getValue());
                }
            };
            qVarB.E(new df0.g() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.b
                @Override // df0.g
                public final void accept(Object obj) {
                    AlarmDurationViewModel.B(lVar, obj);
                }
            }).L0();
        } else {
            z70.o.H(this.mDeviceIdMD5, i12 == 1, new h80.b() { // from class: com.tplink.iot.viewmodel.ipcamera.setting.floodlight.c
                @Override // h80.b
                public final void a(Object obj) {
                    AlarmDurationViewModel.C(i11, (com.tplink.libtpmediaother.database.model.e) obj);
                }
            });
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
