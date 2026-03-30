package com.tplink.libtpnetwork.robotnetwork.net.repo;

import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotDetailRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotDetailRepository$getRobotDetailInstantInfo$4 extends Lambda implements yf0.l<Throwable, ze0.t<? extends Boolean>> {
    final /* synthetic */ boolean $needRefreshShadow;
    final /* synthetic */ RobotDetailRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotDetailRepository$getRobotDetailInstantInfo$4(RobotDetailRepository robotDetailRepository, boolean z11) {
        super(1);
        this.this$0 = robotDetailRepository;
        this.$needRefreshShadow = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(RobotDetailRepository this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.X2(true);
    }

    @Override // yf0.l
    public final ze0.t<? extends Boolean> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        this.this$0.mIsGettingDetailInstantInfo.set(false);
        if (!this.this$0.tryRemote(throwable)) {
            qb0.a.g("RobotDetailRepository", throwable, "getRobotDetailInstantInfo() failed", new Object[0]);
            return ze0.q.L(throwable);
        }
        if (!this.$needRefreshShadow) {
            this.this$0.X2(false);
            return ze0.q.h0(Boolean.FALSE);
        }
        ze0.q qVarQ3 = this.this$0.Q3();
        final RobotDetailRepository robotDetailRepository = this.this$0;
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailInstantInfo$4.1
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
                robotDetailRepository.W2();
            }
        };
        ze0.q qVarH = qVarQ3.H(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.r0
            @Override // df0.g
            public final void accept(Object obj) {
                RobotDetailRepository$getRobotDetailInstantInfo$4.d(lVar, obj);
            }
        });
        final AnonymousClass2 anonymousClass2 = new yf0.l<ThingShadowResult, Boolean>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotDetailRepository$getRobotDetailInstantInfo$4.2
            @Override // yf0.l
            public final Boolean invoke(ThingShadowResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarH.i0(new df0.l() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.s0
            @Override // df0.l
            public final Object apply(Object obj) {
                return RobotDetailRepository$getRobotDetailInstantInfo$4.e(anonymousClass2, obj);
            }
        });
        final RobotDetailRepository robotDetailRepository2 = this.this$0;
        return qVarI0.A(new df0.a() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.t0
            @Override // df0.a
            public final void run() {
                RobotDetailRepository$getRobotDetailInstantInfo$4.f(robotDetailRepository2);
            }
        });
    }
}
