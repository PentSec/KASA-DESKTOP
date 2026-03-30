package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapoiotnetwork.exception.IoTTransportException;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecordExtraInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotGeneralSettingsRepository;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotReportViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0004R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001c8\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 R\"\u00101\u001a\u0010\u0012\f\u0012\n /*\u0004\u0018\u00010\u00020\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0013R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00020\u001c8\u0006¢\u0006\f\n\u0004\b2\u0010\u001e\u001a\u0004\b3\u0010 R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R#\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\r\u001a\u0004\b9\u0010 ¨\u0006A"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotReportViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "", "mapNotEmpty", "Lpf0/j;", "L1", "C1", "", "recordIndex", "w1", "B1", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository;", "p0", "Lpf0/f;", "I1", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotGeneralSettingsRepository;", "generalRepository", "Landroidx/lifecycle/MutableLiveData;", "b1", "Landroidx/lifecycle/MutableLiveData;", "_removeReportResultLiveData", "Landroidx/lifecycle/MediatorLiveData;", "i1", "Landroidx/lifecycle/MediatorLiveData;", "_dismissDialogEvent", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecordExtraInfo;", "p1", "_cleanRecordExtraInfoLiveData", "Landroidx/lifecycle/LiveData;", "v1", "Landroidx/lifecycle/LiveData;", "J1", "()Landroidx/lifecycle/LiveData;", "removeReportResultLiveData", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "x1", "getCleaningReportLiveData", "cleaningReportLiveData", "y1", "H1", "dismissDialogEvent", "M1", "getCleanRecordExtraInfoLiveData", "cleanRecordExtraInfoLiveData", "V1", "getAreaUnitLiveData", "areaUnitLiveData", "kotlin.jvm.PlatformType", "b2", "mIsMapNotEmpty", "i2", "K1", "isMapNotEmpty", "p2", "I", "currentAreaUnit", "v2", "G1", "cleanRecordsLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotReportViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final LiveData<CleanRecordExtraInfo> cleanRecordExtraInfoLiveData;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final LiveData<Integer> areaUnitLiveData;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> _removeReportResultLiveData;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> mIsMapNotEmpty;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final MediatorLiveData<Boolean> _dismissDialogEvent;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> isMapNotEmpty;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final pf0.f generalRepository;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<CleanRecordExtraInfo> _cleanRecordExtraInfoLiveData;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private int currentAreaUnit;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> removeReportResultLiveData;

    /* JADX INFO: renamed from: v2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cleanRecordsLiveData;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<CleanRecords> cleaningReportLiveData;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<Boolean> dismissDialogEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotReportViewModel(Application application, final TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.generalRepository = kotlin.b.b(new yf0.a<RobotGeneralSettingsRepository>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$generalRepository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotGeneralSettingsRepository invoke() {
                return (RobotGeneralSettingsRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.d(iotDeviceContext, RobotGeneralSettingsRepository.class);
            }
        });
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._removeReportResultLiveData = mutableLiveData;
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this._dismissDialogEvent = mediatorLiveData;
        MutableLiveData<CleanRecordExtraInfo> mutableLiveData2 = new MutableLiveData<>();
        this._cleanRecordExtraInfoLiveData = mutableLiveData2;
        this.removeReportResultLiveData = mutableLiveData;
        this.cleaningReportLiveData = w0().u3();
        this.dismissDialogEvent = mediatorLiveData;
        this.cleanRecordExtraInfoLiveData = mutableLiveData2;
        this.areaUnitLiveData = I1().S2();
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>(Boolean.FALSE);
        this.mIsMapNotEmpty = mutableLiveData3;
        this.isMapNotEmpty = mutableLiveData3;
        Integer areaUnitCache = h0().getAreaUnitCache();
        this.currentAreaUnit = areaUnitCache != null ? areaUnitCache.intValue() : -1;
        this.cleanRecordsLiveData = kotlin.b.b(new RobotReportViewModel$cleanRecordsLiveData$2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(RobotReportViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
        this$0.B1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RobotGeneralSettingsRepository I1() {
        Object value = this.generalRepository.getValue();
        kotlin.jvm.internal.j.g(value, "<get-generalRepository>(...)");
        return (RobotGeneralSettingsRepository) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(RobotReportViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void B1() {
        if (this.currentAreaUnit == -1) {
            io.reactivex.disposables.b bVarL0 = I1().Q2().L0();
            kotlin.jvm.internal.j.g(bVarL0, "generalRepository.getAreaUnit().subscribe()");
            ku.a.a(bVarL0, getCompositeDisposable());
        }
    }

    public final void C1() {
        ze0.q<CleanRecords> qVarY2 = w0().Y2();
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$getCleanRecords$1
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
        ze0.q<CleanRecords> qVarA = qVarY2.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.x2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportViewModel.D1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.y2
            @Override // df0.a
            public final void run() {
                RobotReportViewModel.E1(this.f48635a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$getCleanRecords$3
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
                if (IoTTransportException.isCancelException(th2)) {
                    return;
                }
                this.this$0._dismissDialogEvent.setValue(Boolean.TRUE);
            }
        };
        io.reactivex.disposables.b bVarL0 = qVarA.E(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.z2
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportViewModel.F1(lVar2, obj);
            }
        }).L0();
        kotlin.jvm.internal.j.g(bVarL0, "fun getCleanRecords() {\n…ompositeDisposable)\n    }");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final LiveData<CleanRecords> G1() {
        return (LiveData) this.cleanRecordsLiveData.getValue();
    }

    public final LiveData<Boolean> H1() {
        return this.dismissDialogEvent;
    }

    public final LiveData<Boolean> J1() {
        return this.removeReportResultLiveData;
    }

    public final LiveData<Boolean> K1() {
        return this.isMapNotEmpty;
    }

    public final void L1(boolean z11) {
        this.mIsMapNotEmpty.postValue(Boolean.valueOf(z11));
    }

    public final void w1(int i11) {
        ze0.q<Boolean> qVarP2 = w0().P2(i11);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$deleteCleanRecord$1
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
        ze0.q<Boolean> qVarA = qVarP2.H(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportViewModel.x1(lVar, obj);
            }
        }).A(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.b3
            @Override // df0.a
            public final void run() {
                RobotReportViewModel.y1(this.f48511a);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$deleteCleanRecord$3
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
                this.this$0.C1();
                this.this$0._removeReportResultLiveData.setValue(Boolean.TRUE);
            }
        };
        df0.g<? super Boolean> gVar = new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.c3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportViewModel.z1(lVar2, obj);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel$deleteCleanRecord$4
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
                this.this$0._removeReportResultLiveData.setValue(Boolean.FALSE);
            }
        };
        io.reactivex.disposables.b bVarN0 = qVarA.N0(gVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportViewModel.A1(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarN0, "fun deleteCleanRecord(re…ompositeDisposable)\n    }");
        ku.a.a(bVarN0, getCompositeDisposable());
    }
}
