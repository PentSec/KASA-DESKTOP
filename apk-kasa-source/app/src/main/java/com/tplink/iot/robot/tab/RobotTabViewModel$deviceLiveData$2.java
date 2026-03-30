package com.tplink.iot.robot.tab;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/tplink/libtpnetwork/robotnetwork/bean/ALRobotDevice;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabViewModel$deviceLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<List<? extends ALRobotDevice>>> {
    final /* synthetic */ RobotTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabViewModel$deviceLiveData$2(RobotTabViewModel robotTabViewModel) {
        super(0);
        this.this$0 = robotTabViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.a
    public final MediatorLiveData<List<? extends ALRobotDevice>> invoke() {
        final MediatorLiveData<List<? extends ALRobotDevice>> mediatorLiveData = new MediatorLiveData<>();
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataQ0 = this.this$0.tPIoTClientManager.Q0();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabViewModel$deviceLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<BaseALIoTDevice> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<BaseALIoTDevice> iotDevices) {
                ArrayList arrayList = new ArrayList();
                List<BaseALIoTDevice> list = iotDevices;
                if (!(list == null || list.isEmpty())) {
                    kotlin.jvm.internal.j.g(iotDevices, "iotDevices");
                    for (BaseALIoTDevice baseALIoTDevice : iotDevices) {
                        if (baseALIoTDevice instanceof ALRobotDevice) {
                            arrayList.add(baseALIoTDevice);
                        }
                    }
                }
                mediatorLiveData.postValue(arrayList);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataQ0, new Observer() { // from class: com.tplink.iot.robot.tab.q2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabViewModel$deviceLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
