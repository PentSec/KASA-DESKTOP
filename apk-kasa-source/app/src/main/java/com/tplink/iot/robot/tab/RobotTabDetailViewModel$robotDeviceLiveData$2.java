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

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "Lcom/tplink/libtpnetwork/robotnetwork/bean/ALRobotDevice;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotTabDetailViewModel$robotDeviceLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<ALRobotDevice>> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$robotDeviceLiveData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(0);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<ALRobotDevice> invoke() {
        final MediatorLiveData<ALRobotDevice> mediatorLiveData = new MediatorLiveData<>();
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        MutableLiveData<List<BaseALIoTDevice>> mutableLiveDataO1 = robotTabDetailViewModel.tPIoTClientManager.o1();
        final yf0.l<List<BaseALIoTDevice>, pf0.j> lVar = new yf0.l<List<BaseALIoTDevice>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$robotDeviceLiveData$2$1$1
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
            public final void invoke2(List<BaseALIoTDevice> list) {
                ArrayList arrayList;
                boolean z11 = true;
                if (list != null) {
                    RobotTabDetailViewModel robotTabDetailViewModel2 = robotTabDetailViewModel;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        BaseALIoTDevice baseALIoTDevice = (BaseALIoTDevice) obj;
                        if ((baseALIoTDevice instanceof ALRobotDevice) && kotlin.jvm.internal.j.c(((ALRobotDevice) baseALIoTDevice).getDeviceIdMD5(), robotTabDetailViewModel2.tPRobotDeviceContext.getDeviceIdMD5())) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z11 = false;
                }
                if (z11) {
                    mediatorLiveData.postValue(null);
                    return;
                }
                MediatorLiveData<ALRobotDevice> mediatorLiveData2 = mediatorLiveData;
                Object obj2 = arrayList.get(0);
                kotlin.jvm.internal.j.f(obj2, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.bean.ALRobotDevice");
                mediatorLiveData2.postValue((ALRobotDevice) obj2);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataO1, new Observer() { // from class: com.tplink.iot.robot.tab.q1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotTabDetailViewModel$robotDeviceLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
