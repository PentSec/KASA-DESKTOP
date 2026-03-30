package com.tplink.libtpnetwork.robotnetwork.net.repo;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/lifecycle/MediatorLiveData;", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2 extends Lambda implements yf0.a<MediatorLiveData<Boolean>> {
    final /* synthetic */ RobotDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2(RobotDetailRepository robotDetailRepository) {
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
        MutableLiveData mutableLiveDataI3 = robotDetailRepository.i3();
        final yf0.l<DoNotDisturb, pf0.j> lVar = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb r7) {
                /*
                    r6 = this;
                    androidx.lifecycle.MediatorLiveData<java.lang.Boolean> r0 = r1
                    boolean r1 = r7.getDoNotDisturb()
                    r2 = 0
                    if (r1 != 0) goto La
                    goto L35
                La:
                    com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository r1 = r2
                    int r1 = com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository.w2(r1)
                    int r3 = r7.getStartMin()
                    int r4 = r7.getEndMin()
                    r5 = 1
                    if (r3 >= r4) goto L28
                    int r3 = r7.getStartMin()
                    int r7 = r7.getEndMin()
                    if (r1 > r7) goto L35
                    if (r3 > r1) goto L35
                    goto L34
                L28:
                    int r3 = r7.getStartMin()
                    if (r1 >= r3) goto L34
                    int r7 = r7.getEndMin()
                    if (r1 > r7) goto L35
                L34:
                    r2 = r5
                L35:
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
                    r0.postValue(r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2$1$1.invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb):void");
            }
        };
        mediatorLiveData.addSource(mutableLiveDataI3, new Observer() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDetailRepository$mShowRobotDoNotDisturbLiveData$2.b(lVar, obj);
            }
        });
        return mediatorLiveData;
    }
}
