package com.tplink.iot.robot.tab;

import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotTabDetailViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "component", "Lze0/e;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;)Lze0/e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class RobotTabDetailViewModel$refreshTabData$2 extends Lambda implements yf0.l<RobotComponent, ze0.e> {
    final /* synthetic */ RobotTabDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RobotTabDetailViewModel$refreshTabData$2(RobotTabDetailViewModel robotTabDetailViewModel) {
        super(1);
        this.this$0 = robotTabDetailViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final ze0.e invoke(RobotComponent component) {
        ze0.a aVarE;
        kotlin.jvm.internal.j.h(component, "component");
        ze0.a aVarE5 = this.this$0.e5(true, true);
        if (component.isSupportMapManagement()) {
            ze0.q qVarP5 = this.this$0.p5();
            aVarE = qVarP5 != null ? qVarP5.b0() : null;
            if (aVarE == null) {
                aVarE = ze0.a.e();
                kotlin.jvm.internal.j.g(aVarE, "complete()");
            }
        } else {
            aVarE = ze0.a.e();
            kotlin.jvm.internal.j.g(aVarE, "{\n                      …e()\n                    }");
        }
        ze0.a aVarC = aVarE5.c(aVarE);
        final RobotTabDetailViewModel robotTabDetailViewModel = this.this$0;
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotTabDetailViewModel$refreshTabData$2.1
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
                robotTabDetailViewModel.H3().postValue(Boolean.FALSE);
            }
        };
        return aVarC.o(new df0.g() { // from class: com.tplink.iot.robot.tab.p1
            @Override // df0.g
            public final void accept(Object obj) {
                RobotTabDetailViewModel$refreshTabData$2.b(lVar, obj);
            }
        });
    }
}
