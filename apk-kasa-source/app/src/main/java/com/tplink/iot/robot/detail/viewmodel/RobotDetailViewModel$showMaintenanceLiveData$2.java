package com.tplink.iot.robot.detail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libcloud.utils.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailViewModel$showMaintenanceLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailViewModel$showMaintenanceLiveData$2(RobotDetailViewModel robotDetailViewModel) {
        super(0);
        this.this$0 = robotDetailViewModel;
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
        final RobotDetailViewModel robotDetailViewModel = this.this$0;
        LiveData liveDataN5 = robotDetailViewModel.n5();
        final yf0.l<String, pf0.j> lVar = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$showMaintenanceLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                if (r10.d.H0().s0(robotDetailViewModel.getDeviceContext().getDeviceIdMD5())) {
                    robotDetailViewModel.W3().q4(true);
                    mediatorLiveData.postValue(Boolean.valueOf(!(str == null || str.length() == 0)));
                } else {
                    robotDetailViewModel.W3().q4(false);
                    mediatorLiveData.postValue(Boolean.FALSE);
                }
            }
        };
        mediatorLiveData.addSource(liveDataN5, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.d6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$showMaintenanceLiveData$2.c(lVar, obj);
            }
        });
        SingleLiveEvent<Boolean> singleLiveEventM3 = robotDetailViewModel.W3().M3();
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel$showMaintenanceLiveData$2$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                if (!r10.d.H0().s0(robotDetailViewModel.getDeviceContext().getDeviceIdMD5())) {
                    mediatorLiveData.postValue(Boolean.FALSE);
                    return;
                }
                MediatorLiveData<Boolean> mediatorLiveData2 = mediatorLiveData;
                String value = robotDetailViewModel.n5().getValue();
                mediatorLiveData2.postValue(Boolean.valueOf(!(value == null || value.length() == 0)));
            }
        };
        mediatorLiveData.addSource(singleLiveEventM3, new Observer() { // from class: com.tplink.iot.robot.detail.viewmodel.e6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailViewModel$showMaintenanceLiveData$2.d(lVar2, obj);
            }
        });
        return mediatorLiveData;
    }
}
