package com.tplink.iot.devicefeature.tss.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: TSSController.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Long;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class TSSController$startTSScanningTimer$scanDisposable$1 extends Lambda implements yf0.l<Long, t<? extends Boolean>> {
    final /* synthetic */ TSSController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TSSController$startTSScanningTimer$scanDisposable$1(TSSController tSSController) {
        super(1);
        this.this$0 = tSSController;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends Boolean> invoke(Long it) {
        kotlin.jvm.internal.j.h(it, "it");
        q qVarH0 = q.h0(Boolean.TRUE);
        final TSSController tSSController = this.this$0;
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devicefeature.tss.view.TSSController$startTSScanningTimer$scanDisposable$1.1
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
                tSSController.mTSSViewModel.A();
            }
        };
        return qVarH0.G(new df0.g() { // from class: com.tplink.iot.devicefeature.tss.view.k
            @Override // df0.g
            public final void accept(Object obj) {
                TSSController$startTSScanningTimer$scanDisposable$1.b(lVar, obj);
            }
        });
    }
}
