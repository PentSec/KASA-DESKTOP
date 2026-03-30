package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailRepository$showRobotDoNotDisturbLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailRepository$showRobotDoNotDisturbLiveData$2(RobotDetailRepository robotDetailRepository) {
        super(0);
        this.this$0 = robotDetailRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // yf0.a
    public final MediatorLiveData<Boolean> invoke() {
        final MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        final RobotDetailRepository robotDetailRepository = this.this$0;
        MutableLiveData mutableLiveDataO3 = robotDetailRepository.o3();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$showRobotDoNotDisturbLiveData$2$1$1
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
                MediatorLiveData<Boolean> mediatorLiveData2 = mediatorLiveData;
                if (!r10.d.H0().r0(robotDetailRepository.mDeviceContext.getDeviceIdMD5())) {
                    bool = Boolean.FALSE;
                }
                mediatorLiveData2.postValue(bool);
            }
        };
        mediatorLiveData.addSource(mutableLiveDataO3, new Observer() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailRepository$showRobotDoNotDisturbLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
