package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$mDisplayCleanConfigLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<RobotCleanConfig>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$mDisplayCleanConfigLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<RobotCleanConfig> invoke() {
        MediatorLiveData<RobotCleanConfig> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        mediatorLiveData.postValue(new RobotCleanConfig(0, 0, 0, null, 15, null));
        LiveData liveDataX6 = robotDetailViewModel.x6();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mDisplayCleanConfigLiveData$2$1$1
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
                robotDetailViewModel.w8();
            }
        };
        mediatorLiveData.addSource(liveDataX6, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.c3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mDisplayCleanConfigLiveData$2.d(lVar, obj);
            }
        });
        LiveData liveDataT3 = robotDetailViewModel.t3();
        final yf0.l<RobotCleanConfig, pf0.j> lVar2 = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mDisplayCleanConfigLiveData$2$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig robotCleanConfig) {
                robotDetailViewModel.w8();
            }
        };
        mediatorLiveData.addSource(liveDataT3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.d3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mDisplayCleanConfigLiveData$2.e(lVar2, obj);
            }
        });
        LiveData liveDataF5 = robotDetailViewModel.F5();
        final yf0.l<RobotCleanConfig, pf0.j> lVar3 = new yf0.l<RobotCleanConfig, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$mDisplayCleanConfigLiveData$2$1$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotCleanConfig robotCleanConfig) {
                invoke2(robotCleanConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotCleanConfig robotCleanConfig) {
                robotDetailViewModel.w8();
            }
        };
        mediatorLiveData.addSource(liveDataF5, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.e3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$mDisplayCleanConfigLiveData$2.f(lVar3, obj);
            }
        });
        return mediatorLiveData;
    }
}
