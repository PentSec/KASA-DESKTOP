package com.tplink.iot.robot.setting.viewmodel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAutoUpdateViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001f\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\u001e¨\u0006)"}, d2 = {"Lcom/tplink/iot/robot/setting/viewmodel/RobotAutoUpdateViewModel;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Lpf0/j;", "r1", "", "isEnable", "", "time", "v1", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "p0", "Lcom/tplink/libcloud/utils/SingleLiveEvent;", "mSetResultEvent", "b1", "_isLoading", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/AutoUpdateBean;", "i1", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/AutoUpdateBean;", "q1", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/AutoUpdateBean;", "A1", "(Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/AutoUpdateBean;)V", "autoUpdateCache", "Landroidx/lifecycle/LiveData;", "p1", "Landroidx/lifecycle/LiveData;", "s1", "()Landroidx/lifecycle/LiveData;", "autoUpdateInfoLiveData", "t1", "()Lcom/tplink/libcloud/utils/SingleLiveEvent;", "setResultEvent", "x1", "u1", "isLoadingLiveEvent", "Landroid/app/Application;", "application", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAutoUpdateViewModel extends RobotSettingViewModel {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> _isLoading;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateBean autoUpdateCache;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> mSetResultEvent;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final LiveData<AutoUpdateBean> autoUpdateInfoLiveData;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Integer> setResultEvent;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final SingleLiveEvent<Boolean> isLoadingLiveEvent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotAutoUpdateViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application, iotDeviceContext);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        SingleLiveEvent<Integer> singleLiveEvent = new SingleLiveEvent<>();
        this.mSetResultEvent = singleLiveEvent;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this._isLoading = singleLiveEvent2;
        LiveData<AutoUpdateBean> autoUpdateInfoLiveData = w0().getAutoUpdateInfoLiveData();
        kotlin.jvm.internal.j.g(autoUpdateInfoLiveData, "repository.autoUpdateInfoLiveData");
        this.autoUpdateInfoLiveData = autoUpdateInfoLiveData;
        this.setResultEvent = singleLiveEvent;
        this.isLoadingLiveEvent = singleLiveEvent2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(RobotAutoUpdateViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0._isLoading.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(RobotAutoUpdateViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mSetResultEvent.postValue(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void A1(AutoUpdateBean autoUpdateBean) {
        this.autoUpdateCache = autoUpdateBean;
    }

    /* JADX INFO: renamed from: q1, reason: from getter */
    public final AutoUpdateBean getAutoUpdateCache() {
        return this.autoUpdateCache;
    }

    public final void r1() {
        io.reactivex.disposables.b bVarL0 = w0().getThingAutoUpdateInfo().L0();
        kotlin.jvm.internal.j.g(bVarL0, "repository.thingAutoUpdateInfo.subscribe()");
        ku.a.a(bVarL0, getCompositeDisposable());
    }

    public final LiveData<AutoUpdateBean> s1() {
        return this.autoUpdateInfoLiveData;
    }

    public final SingleLiveEvent<Integer> t1() {
        return this.setResultEvent;
    }

    public final SingleLiveEvent<Boolean> u1() {
        return this.isLoadingLiveEvent;
    }

    public final void v1(boolean z11, int i11) {
        ze0.a aVarU = w0().setThingAutoUpdateInfo(new AutoUpdateBean(z11, i11, 120)).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotAutoUpdateViewModel$saveAutoUpdateConfig$1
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
                this.this$0._isLoading.postValue(Boolean.TRUE);
            }
        };
        ze0.a aVarK = aVarU.o(new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.a
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAutoUpdateViewModel.w1(lVar, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.b
            @Override // df0.a
            public final void run() {
                RobotAutoUpdateViewModel.x1(this.f48507a);
            }
        });
        df0.a aVar = new df0.a() { // from class: com.tplink.iot.robot.setting.viewmodel.c
            @Override // df0.a
            public final void run() {
                RobotAutoUpdateViewModel.y1(this.f48513a);
            }
        };
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.viewmodel.RobotAutoUpdateViewModel$saveAutoUpdateConfig$4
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
                this.this$0.mSetResultEvent.postValue(-1);
            }
        };
        io.reactivex.disposables.b bVarE = aVarK.E(aVar, new df0.g() { // from class: com.tplink.iot.robot.setting.viewmodel.d
            @Override // df0.g
            public final void accept(Object obj) {
                RobotAutoUpdateViewModel.z1(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(bVarE, "fun saveAutoUpdateConfig…ompositeDisposable)\n    }");
        ku.a.a(bVarE, getCompositeDisposable());
    }
}
