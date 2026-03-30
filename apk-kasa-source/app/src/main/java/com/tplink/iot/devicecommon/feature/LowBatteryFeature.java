package com.tplink.iot.devicecommon.feature;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.BatteryDetectInfoResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import hq.LowBatteryStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: LowBatteryFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 ,2\u00020\u0001:\u0002\u000f\u0013B!\b\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+J'\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0005H\u0002J\u0006\u0010\t\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\u0005J\b\u0010\r\u001a\u00020\u0005H\u0007R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001f\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "Landroidx/lifecycle/LifecycleObserver;", "", "isLow", "isDisallowUpgrade", "Lpf0/j;", "o", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "m", "n", "Lhq/b;", "j", "h", "onResume", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "mLifecycleOwner", "", "b", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "c", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "mHelper", "d", "Lhq/b;", "mLowBatteryStatus", "Landroidx/lifecycle/MediatorLiveData;", "e", "Landroidx/lifecycle/MediatorLiveData;", "mLowBatteryStatusLiveData", "Landroidx/lifecycle/LiveData;", "f", "Landroidx/lifecycle/LiveData;", "k", "()Landroidx/lifecycle/LiveData;", "lowBatteryStatusLiveData", "l", "()Z", "mIsSupportBatteryDetect", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;)V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LowBatteryFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner mLifecycleOwner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String mDeviceIdMD5;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final b mHelper;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LowBatteryStatus mLowBatteryStatus;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<LowBatteryStatus> mLowBatteryStatusLiveData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final LiveData<LowBatteryStatus> lowBatteryStatusLiveData;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.LowBatteryFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LowBatteryFeature.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "deviceIdMD5", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "helper", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LowBatteryFeature a(LifecycleOwner owner, String deviceIdMD5, b helper) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(helper, "helper");
            return new LowBatteryFeature(owner, deviceIdMD5, helper, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LowBatteryFeature.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H&J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H&J\u0010\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature$b;", "", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "b", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/BatteryDetectInfoResult;", "c", "", "a", "d", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        LiveData<Boolean> a();

        ze0.q<RealTimeBatteryInfoResult> b();

        LiveData<BatteryDetectInfoResult> c();

        LiveData<RealTimeBatteryInfoResult> d();
    }

    public /* synthetic */ LowBatteryFeature(LifecycleOwner lifecycleOwner, String str, b bVar, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final boolean l() {
        return so.a.h(this.mDeviceIdMD5, EnumIoTComponent.BATTERY_DETECT);
    }

    private final void m() {
        if (l()) {
            qb0.a.q("LowBatteryFeature", "Support getRealTimeBatteryInfo");
            this.mHelper.b().R0(jf0.a.c()).L0();
        }
    }

    private final void o(Boolean isLow, Boolean isDisallowUpgrade) {
        qb0.a.q("LowBatteryFeature", "updateLowBatteryStatus isLow = " + isLow + ", isDisallowUpgrade = " + isDisallowUpgrade);
        if (isLow != null) {
            this.mLowBatteryStatus.e(isLow.booleanValue());
        }
        if (isDisallowUpgrade != null) {
            this.mLowBatteryStatus.d(isDisallowUpgrade.booleanValue());
        }
        this.mLowBatteryStatusLiveData.postValue(this.mLowBatteryStatus);
        qb0.a.q("LowBatteryFeature", "updateLowBatteryStatus currentLowBatteryStatus: " + this.mLowBatteryStatus);
    }

    static /* synthetic */ void p(LowBatteryFeature lowBatteryFeature, Boolean bool, Boolean bool2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = null;
        }
        if ((i11 & 2) != 0) {
            bool2 = null;
        }
        lowBatteryFeature.o(bool, bool2);
    }

    public final void h() {
        LiveData<LowBatteryStatus> liveData = this.lowBatteryStatusLiveData;
        LifecycleOwner lifecycleOwner = this.mLifecycleOwner;
        final yf0.l<LowBatteryStatus, pf0.j> lVar = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LowBatteryFeature$addDefaultObserver$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LowBatteryStatus lowBatteryStatus) {
                invoke2(lowBatteryStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LowBatteryStatus lowBatteryStatus) {
                qb0.a.q("LowBatteryFeature", "LowBatteryFeature addDefaultObserver update");
            }
        };
        liveData.observe(lifecycleOwner, new Observer() { // from class: com.tplink.iot.devicecommon.feature.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LowBatteryFeature.i(lVar, obj);
            }
        });
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final LowBatteryStatus getMLowBatteryStatus() {
        return this.mLowBatteryStatus;
    }

    public final LiveData<LowBatteryStatus> k() {
        return this.lowBatteryStatusLiveData;
    }

    public final boolean n() {
        return this.mLowBatteryStatus.a();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        m();
    }

    private LowBatteryFeature(LifecycleOwner lifecycleOwner, String str, b bVar) {
        this.mLifecycleOwner = lifecycleOwner;
        this.mDeviceIdMD5 = str;
        this.mHelper = bVar;
        this.mLowBatteryStatus = new LowBatteryStatus(false, false, 3, null);
        MediatorLiveData<LowBatteryStatus> mediatorLiveData = new MediatorLiveData<>();
        this.mLowBatteryStatusLiveData = mediatorLiveData;
        this.lowBatteryStatusLiveData = mediatorLiveData;
        if (l()) {
            lifecycleOwner.getLifecycle().addObserver(this);
            LiveData<Boolean> liveDataA = bVar.a();
            final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LowBatteryFeature.1
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke2(bool);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean bool) {
                    qb0.a.q("LowBatteryFeature", "updateLowBatteryStatus from deviceInfoIsLowBattery");
                    LowBatteryFeature.p(LowBatteryFeature.this, bool, null, 2, null);
                }
            };
            mediatorLiveData.addSource(liveDataA, new Observer() { // from class: com.tplink.iot.devicecommon.feature.s
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LowBatteryFeature.e(lVar, obj);
                }
            });
            LiveData<BatteryDetectInfoResult> liveDataC = bVar.c();
            final yf0.l<BatteryDetectInfoResult, pf0.j> lVar2 = new yf0.l<BatteryDetectInfoResult, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LowBatteryFeature.2
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(BatteryDetectInfoResult batteryDetectInfoResult) {
                    invoke2(batteryDetectInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(BatteryDetectInfoResult batteryDetectInfoResult) {
                    qb0.a.q("LowBatteryFeature", "updateLowBatteryStatus from batteryDetectInfo");
                    LowBatteryFeature.p(LowBatteryFeature.this, batteryDetectInfoResult != null ? Boolean.valueOf(batteryDetectInfoResult.isLow()) : null, null, 2, null);
                }
            };
            mediatorLiveData.addSource(liveDataC, new Observer() { // from class: com.tplink.iot.devicecommon.feature.t
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LowBatteryFeature.f(lVar2, obj);
                }
            });
            LiveData<RealTimeBatteryInfoResult> liveDataD = bVar.d();
            final yf0.l<RealTimeBatteryInfoResult, pf0.j> lVar3 = new yf0.l<RealTimeBatteryInfoResult, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LowBatteryFeature.3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(RealTimeBatteryInfoResult realTimeBatteryInfoResult) {
                    invoke2(realTimeBatteryInfoResult);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(RealTimeBatteryInfoResult realTimeBatteryInfoResult) {
                    qb0.a.q("LowBatteryFeature", "updateLowBatteryStatus from isDisallowUpgrade");
                    LowBatteryFeature lowBatteryFeature = LowBatteryFeature.this;
                    boolean z11 = false;
                    if (realTimeBatteryInfoResult != null && !realTimeBatteryInfoResult.getAllowUpgrade()) {
                        z11 = true;
                    }
                    LowBatteryFeature.p(lowBatteryFeature, null, Boolean.valueOf(z11), 1, null);
                }
            };
            mediatorLiveData.addSource(liveDataD, new Observer() { // from class: com.tplink.iot.devicecommon.feature.u
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    LowBatteryFeature.g(lVar3, obj);
                }
            });
        }
    }
}
