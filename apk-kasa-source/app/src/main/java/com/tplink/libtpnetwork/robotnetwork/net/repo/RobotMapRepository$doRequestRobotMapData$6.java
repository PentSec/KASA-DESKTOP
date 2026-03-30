package com.tplink.libtpnetwork.robotnetwork.net.repo;

import com.tplink.libtpnetwork.robotnetwork.bean.RobotMapBundle;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotPathData;
import com.tplink.libtpnetwork.robotnetwork.exception.RobotException;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotMapRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lpf0/j;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotMapRepository$doRequestRobotMapData$6 extends Lambda implements yf0.l<Throwable, pf0.j> {
    final /* synthetic */ String $mapId;
    final /* synthetic */ int $pathStartPos;
    final /* synthetic */ RobotMapRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotMapRepository$doRequestRobotMapData$6(RobotMapRepository robotMapRepository, String str, int i11) {
        super(1);
        this.this$0 = robotMapRepository;
        this.$mapId = str;
        this.$pathStartPos = i11;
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

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) throws Throwable {
        invoke2(th2);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable it) throws Throwable {
        this.this$0.w3(this.$mapId).set(false);
        qb0.a.g("RobotMapRepository", it, "doRequestRobotMapData() failed", new Object[0]);
        if (!(it instanceof RobotException) || ((RobotException) it).getErrorCode() != -4) {
            kotlin.jvm.internal.j.g(it, "it");
            throw it;
        }
        ze0.q qVarZ2 = this.this$0.Z2(this.$pathStartPos);
        final RobotMapRepository robotMapRepository = this.this$0;
        final String str = this.$mapId;
        final yf0.l<RobotPathData, pf0.j> lVar = new yf0.l<RobotPathData, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$6.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotPathData robotPathData) {
                invoke2(robotPathData);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotPathData robotPathData) {
                robotMapRepository.q3(str).onNext(new RobotMapBundle(null, robotPathData));
            }
        };
        ze0.q qVarG = qVarZ2.G(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.m3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository$doRequestRobotMapData$6.c(lVar, obj);
            }
        });
        final AnonymousClass2 anonymousClass2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.RobotMapRepository$doRequestRobotMapData$6.2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) throws Throwable {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable throwable) throws Throwable {
                kotlin.jvm.internal.j.g(throwable, "throwable");
                throw throwable;
            }
        };
        qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.robotnetwork.net.repo.n3
            @Override // df0.g
            public final void accept(Object obj) {
                RobotMapRepository$doRequestRobotMapData$6.d(anonymousClass2, obj);
            }
        }).L0();
    }
}
