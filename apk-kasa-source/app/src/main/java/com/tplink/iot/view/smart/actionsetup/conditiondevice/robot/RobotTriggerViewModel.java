package com.tplink.iot.view.smart.actionsetup.conditiondevice.robot;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.robot.setting.base.RobotSettingsBaseViewModel;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotRepository;
import df0.g;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: RobotTriggerViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0014R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/robot/RobotTriggerViewModel;", "Lcom/tplink/iot/robot/setting/base/RobotSettingsBaseViewModel;", "Lze0/q;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "t", "Lpf0/j;", "onCleared", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "a", "Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "q", "()Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;", "iotDeviceContext", "Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "b", "Lpf0/f;", "r", "()Lcom/tplink/libtpnetwork/robotnetwork/net/repo/RobotRepository;", "repository", "Lio/reactivex/disposables/a;", "c", "Lio/reactivex/disposables/a;", "compositeDisposable", "Landroidx/lifecycle/MutableLiveData;", "d", "Landroidx/lifecycle/MutableLiveData;", "_robotComponentLiveData", "Landroidx/lifecycle/LiveData;", "e", "Landroidx/lifecycle/LiveData;", "s", "()Landroidx/lifecycle/LiveData;", "robotComponentLiveData", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;Lcom/tplink/libtpnetwork/robotnetwork/TPRobotDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotTriggerViewModel extends RobotSettingsBaseViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final TPRobotDeviceContext iotDeviceContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f repository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final io.reactivex.disposables.a compositeDisposable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<RobotComponent> _robotComponentLiveData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LiveData<RobotComponent> robotComponentLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotTriggerViewModel(Application application, TPRobotDeviceContext iotDeviceContext) {
        super(application);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
        this.iotDeviceContext = iotDeviceContext;
        this.repository = kotlin.b.b(new yf0.a<RobotRepository>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerViewModel$repository$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final RobotRepository invoke() {
                return (RobotRepository) d.d(this.this$0.getIotDeviceContext(), RobotRepository.class);
            }
        });
        io.reactivex.disposables.a aVar = new io.reactivex.disposables.a();
        this.compositeDisposable = aVar;
        MutableLiveData<RobotComponent> mutableLiveData = new MutableLiveData<>();
        this._robotComponentLiveData = mutableLiveData;
        this.robotComponentLiveData = mutableLiveData;
        io.reactivex.disposables.b bVarL0 = t().L0();
        j.g(bVarL0, "loadRobotComponent().subscribe()");
        ku.a.a(bVarL0, aVar);
    }

    private final RobotRepository r() {
        Object value = this.repository.getValue();
        j.g(value, "<get-repository>(...)");
        return (RobotRepository) value;
    }

    private final q<RobotComponent> t() {
        q<RobotComponent> componentNegotiation;
        RobotComponent robotComponent = this.iotDeviceContext.getRobotComponent();
        if (robotComponent == null || (componentNegotiation = q.h0(robotComponent)) == null) {
            componentNegotiation = r().getComponentNegotiation();
        }
        final l<RobotComponent, pf0.j> lVar = new l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.RobotTriggerViewModel$loadRobotComponent$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent2) {
                invoke2(robotComponent2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent2) {
                this.this$0._robotComponentLiveData.postValue(robotComponent2);
            }
        };
        q<RobotComponent> qVarG = componentNegotiation.G(new g() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.robot.b
            @Override // df0.g
            public final void accept(Object obj) {
                RobotTriggerViewModel.u(lVar, obj);
            }
        });
        j.g(qVarG, "private fun loadRobotCom…Value(it)\n        }\n    }");
        return qVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        this.compositeDisposable.dispose();
        super.onCleared();
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final TPRobotDeviceContext getIotDeviceContext() {
        return this.iotDeviceContext;
    }

    public final LiveData<RobotComponent> s() {
        return this.robotComponentLiveData;
    }
}
