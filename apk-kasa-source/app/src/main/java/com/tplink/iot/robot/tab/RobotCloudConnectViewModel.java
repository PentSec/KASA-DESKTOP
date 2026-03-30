package com.tplink.iot.robot.tab;

import android.app.Application;
import androidx.databinding.ObservableBoolean;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotCloudConnectRepository;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCloudConnectViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010F\u001a\u00020E\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\bG\u0010HJ\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0019\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR#\u0010\"\u001a\n \u0014*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00030)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010,R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020.0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00030\u00028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020.0\u00028\u0006¢\u0006\f\n\u0004\b8\u00104\u001a\u0004\b9\u00106R\u001d\u0010=\u001a\b\u0012\u0004\u0012\u00020.0\u00028\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b<\u00106R\u0017\u0010A\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR&\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010,¨\u0006I"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectViewModel;", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "Landroidx/lifecycle/LiveData;", "Lzy/n;", "", "Lcom/tplink/libiotcloud/bean/ThingDevice;", "L", "Lpf0/j;", ExifInterface.LATITUDE_SOUTH, "D", "G", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "O", "P", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "a", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "tPRobotDeviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCloudConnectRepository;", "kotlin.jvm.PlatformType", "b", "Lpf0/f;", "M", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotCloudConnectRepository;", "repository", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/TPIoTClientManager;", "tPIoTClientManager", "Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "d", "N", "()Lcom/tplink/libiotcloud/repository/ThingCloudRepository;", "thingCloudRepository", "Lio/reactivex/disposables/b;", "e", "Lio/reactivex/disposables/b;", "startConnectCloudDisposable", "f", "cloudConnectStatesRepeatDisposable", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "g", "Landroidx/lifecycle/MutableLiveData;", "_cloudConnectStateResultLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStatus;", "i", "_cloudConnectStatusRepeatLiveData", "k", "_cloudConnectStatusLiveData", "o", "Landroidx/lifecycle/LiveData;", "C", "()Landroidx/lifecycle/LiveData;", "cloudConnectStateResultLiveData", "p", "K", "cloudConnectStatusRepeatLiveData", "q", "J", "cloudConnectStatusLiveData", "Landroidx/databinding/ObservableBoolean;", "r", "Landroidx/databinding/ObservableBoolean;", "isLoading", "()Landroidx/databinding/ObservableBoolean;", "s", "refreshIoTThingListResultLiveData", "Landroid/app/Application;", "mApplication", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectViewModel extends RobotSettingsBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext tPRobotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f repository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TPIoTClientManager tPIoTClientManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f thingCloudRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b startConnectCloudDisposable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b cloudConnectStatesRepeatDisposable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<CloudConnectStateResult>> _cloudConnectStateResultLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CloudConnectStatus> _cloudConnectStatusRepeatLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CloudConnectStatus> _cloudConnectStatusLiveData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final LiveData<zy.n<CloudConnectStateResult>> cloudConnectStateResultLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<CloudConnectStatus> cloudConnectStatusRepeatLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final LiveData<CloudConnectStatus> cloudConnectStatusLiveData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean isLoading;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<zy.n<List<ThingDevice>>> refreshIoTThingListResultLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotCloudConnectViewModel(Application mApplication, TPRobotDeviceContext tPRobotDeviceContext) {
        super(mApplication);
        kotlin.jvm.internal.j.h(mApplication, "mApplication");
        kotlin.jvm.internal.j.h(tPRobotDeviceContext, "tPRobotDeviceContext");
        this.tPRobotDeviceContext = tPRobotDeviceContext;
        this.repository = kotlin.b.b(new yf0.a<RobotCloudConnectRepository>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$repository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotCloudConnectRepository invoke() {
                return (RobotCloudConnectRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(this.this$0.tPRobotDeviceContext, RobotCloudConnectRepository.class);
            }
        });
        s7.a aVarA = s7.b.a(u10.a.g(), TPIoTClientManager.class);
        kotlin.jvm.internal.j.g(aVarA, "create(\n        TPAppClo…Manager::class.java\n    )");
        this.tPIoTClientManager = (TPIoTClientManager) aVarA;
        this.thingCloudRepository = kotlin.b.b(new yf0.a<ThingCloudRepository>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$thingCloudRepository$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ThingCloudRepository invoke() {
                return (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
            }
        });
        MutableLiveData<zy.n<CloudConnectStateResult>> mutableLiveData = new MutableLiveData<>();
        this._cloudConnectStateResultLiveData = mutableLiveData;
        MutableLiveData<CloudConnectStatus> mutableLiveData2 = new MutableLiveData<>();
        this._cloudConnectStatusRepeatLiveData = mutableLiveData2;
        MutableLiveData<CloudConnectStatus> mutableLiveData3 = new MutableLiveData<>();
        this._cloudConnectStatusLiveData = mutableLiveData3;
        this.cloudConnectStateResultLiveData = mutableLiveData;
        this.cloudConnectStatusRepeatLiveData = mutableLiveData2;
        this.cloudConnectStatusLiveData = mutableLiveData3;
        this.isLoading = new ObservableBoolean(false);
        this.refreshIoTThingListResultLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final RobotCloudConnectRepository M() {
        return (RobotCloudConnectRepository) this.repository.getValue();
    }

    private final ThingCloudRepository N() {
        return (ThingCloudRepository) this.thingCloudRepository.getValue();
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
    public static final void T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LiveData<zy.n<CloudConnectStateResult>> C() {
        return this.cloudConnectStateResultLiveData;
    }

    public final void D() {
        ze0.q<CloudConnectStateResult> qVarG2 = M().g2();
        final yf0.l<CloudConnectStateResult, pf0.j> lVar = new yf0.l<CloudConnectStateResult, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$getCloudConnectStates$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStateResult cloudConnectStateResult) {
                invoke2(cloudConnectStateResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStateResult cloudConnectStateResult) {
                this.this$0._cloudConnectStateResultLiveData.postValue(new zy.n(0, cloudConnectStateResult));
            }
        };
        ze0.q<CloudConnectStateResult> qVarG = qVarG2.G(new df0.g() { // from class: com.tplink.iot.robot.tab.l
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.E(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$getCloudConnectStates$2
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
                this.this$0._cloudConnectStateResultLiveData.postValue(new zy.n(1, null));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.tab.m
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.F(lVar2, obj);
            }
        }).L0();
    }

    public final void G() {
        ze0.q<CloudConnectStatus> qVarM2 = M().m2();
        final yf0.l<CloudConnectStatus, pf0.j> lVar = new yf0.l<CloudConnectStatus, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$getCloudConnectStatesRepeat$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStatus cloudConnectStatus) {
                invoke2(cloudConnectStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStatus cloudConnectStatus) {
                this.this$0._cloudConnectStatusRepeatLiveData.postValue(cloudConnectStatus);
            }
        };
        ze0.q<CloudConnectStatus> qVarG = qVarM2.G(new df0.g() { // from class: com.tplink.iot.robot.tab.n
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.H(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$getCloudConnectStatesRepeat$2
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
                this.this$0._cloudConnectStatusRepeatLiveData.postValue(new CloudConnectStatus(1, null));
            }
        };
        this.cloudConnectStatesRepeatDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.tab.o
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.I(lVar2, obj);
            }
        }).L0();
    }

    public final LiveData<CloudConnectStatus> J() {
        return this.cloudConnectStatusLiveData;
    }

    public final LiveData<CloudConnectStatus> K() {
        return this.cloudConnectStatusRepeatLiveData;
    }

    public final LiveData<zy.n<List<ThingDevice>>> L() {
        return this.refreshIoTThingListResultLiveData;
    }

    public final void O() {
        M().r2();
    }

    public final void P() {
        ze0.q<List<ThingDevice>> qVarR0 = N().U().R0(jf0.a.c());
        final yf0.l<List<? extends ThingDevice>, pf0.j> lVar = new yf0.l<List<? extends ThingDevice>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$refreshIoTCloudThingList$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends ThingDevice> thingDevices) {
                kotlin.jvm.internal.j.h(thingDevices, "thingDevices");
                this.this$0.refreshIoTThingListResultLiveData.postValue(new zy.n(0, thingDevices));
            }
        };
        ze0.q<List<ThingDevice>> qVarG = qVarR0.G(new df0.g() { // from class: com.tplink.iot.robot.tab.r
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.Q(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$refreshIoTCloudThingList$2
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
                this.this$0.refreshIoTThingListResultLiveData.postValue(new zy.n(1, null));
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.tab.s
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.R(lVar2, obj);
            }
        }).L0();
    }

    public final void S() {
        ze0.q<CloudConnectStatus> qVarS2 = M().s2();
        final yf0.l<CloudConnectStatus, pf0.j> lVar = new yf0.l<CloudConnectStatus, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$startConnectCloud$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStatus cloudConnectStatus) {
                invoke2(cloudConnectStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStatus cloudConnectStatus) {
                this.this$0._cloudConnectStatusLiveData.postValue(cloudConnectStatus);
            }
        };
        ze0.q<CloudConnectStatus> qVarG = qVarS2.G(new df0.g() { // from class: com.tplink.iot.robot.tab.p
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.T(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectViewModel$startConnectCloud$2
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
                this.this$0._cloudConnectStatusLiveData.postValue(new CloudConnectStatus(1, null));
            }
        };
        this.startConnectCloudDisposable = qVarG.E(new df0.g() { // from class: com.tplink.iot.robot.tab.q
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectViewModel.U(lVar2, obj);
            }
        }).L0();
    }

    public final void V() {
        io.reactivex.disposables.b bVar = this.cloudConnectStatesRepeatDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.cloudConnectStatesRepeatDisposable = null;
        M().u2();
    }

    public final void W() {
        io.reactivex.disposables.b bVar = this.startConnectCloudDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        this.startConnectCloudDisposable = null;
        M().u2();
    }
}
