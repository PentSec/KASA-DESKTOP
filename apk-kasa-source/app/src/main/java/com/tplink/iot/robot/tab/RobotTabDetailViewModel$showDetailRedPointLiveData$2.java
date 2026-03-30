package com.tplink.iot.robot.tab;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotMapInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$showDetailRedPointLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$showDetailRedPointLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        LiveData firmwareLatestInfoData = robotTabDetailViewModel.W3().getFirmwareLatestInfoData();
        final yf0.l<ThingFirmware, pf0.j> lVar = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showDetailRedPointLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.iot.cloud.bean.thing.common.ThingFirmware r3) {
                /*
                    r2 = this;
                    androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r0 = r1
                    boolean r3 = r3.isNeedToUpgrade()
                    if (r3 != 0) goto L1d
                    com.tplink.iot.robot.tab.RobotTabDetailViewModel r3 = r2
                    androidx.lifecycle.LiveData r1 = r3.o5()
                    java.lang.Object r1 = r1.getValue()
                    java.util.List r1 = (java.util.List) r1
                    boolean r3 = com.tplink.iot.robot.tab.RobotTabDetailViewModel.F8(r3, r1)
                    if (r3 == 0) goto L1b
                    goto L1d
                L1b:
                    r3 = 0
                    goto L1e
                L1d:
                    r3 = 1
                L1e:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                    r0.postValue(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showDetailRedPointLiveData$2$1$1.invoke2(com.tplink.iot.cloud.bean.thing.common.ThingFirmware):void");
            }
        };
        mediatorLiveData.addSource(firmwareLatestInfoData, new Observer() { // from class: com.tplink.iot.robot.tab.x1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$showDetailRedPointLiveData$2.c(lVar, obj);
            }
        });
        LiveData liveDataO5 = robotTabDetailViewModel.o5();
        final yf0.l<List<? extends RobotMapInfo>, pf0.j> lVar2 = new yf0.l<List<? extends RobotMapInfo>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$showDetailRedPointLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends RobotMapInfo> list) {
                invoke2((List<RobotMapInfo>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RobotMapInfo> list) {
                ThingFirmware value = robotTabDetailViewModel.W3().getFirmwareLatestInfoData().getValue();
                boolean z11 = true;
                boolean z12 = value != null && value.isNeedToUpgrade();
                MediatorLiveData<Boolean> mediatorLiveData2 = mediatorLiveData;
                if (!z12 && !robotTabDetailViewModel.h9(list)) {
                    z11 = false;
                }
                mediatorLiveData2.postValue(Boolean.valueOf(z11));
            }
        };
        mediatorLiveData.addSource(liveDataO5, new Observer() { // from class: com.tplink.iot.robot.tab.y1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$showDetailRedPointLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
