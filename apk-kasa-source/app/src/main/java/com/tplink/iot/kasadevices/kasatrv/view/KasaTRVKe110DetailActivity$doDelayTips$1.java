package com.tplink.iot.kasadevices.kasatrv.view;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: KasaTRVKe110DetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelayTips$1", f = "KasaTRVKe110DetailActivity.kt", l = {272}, m = "invokeSuspend")
final class KasaTRVKe110DetailActivity$doDelayTips$1 extends SuspendLambda implements yf0.p<kotlinx.coroutines.j0, kotlin.coroutines.c<? super pf0.j>, Object> {
    final /* synthetic */ yf0.a<Long> $delayTimeProvider;
    final /* synthetic */ yf0.a<pf0.j> $onComplete;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaTRVKe110DetailActivity$doDelayTips$1(yf0.a<Long> aVar, yf0.a<pf0.j> aVar2, kotlin.coroutines.c<? super KasaTRVKe110DetailActivity$doDelayTips$1> cVar) {
        super(2, cVar);
        this.$delayTimeProvider = aVar;
        this.$onComplete = aVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<pf0.j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaTRVKe110DetailActivity$doDelayTips$1(this.$delayTimeProvider, this.$onComplete, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0063  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x004e -> B:12:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            pf0.g.b(r8)
            r8 = r7
            goto L51
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            pf0.g.b(r8)
            r8 = r7
        L1c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "ke110 debug: doDelayTips delay: "
            r1.append(r3)
            yf0.a<java.lang.Long> r3 = r8.$delayTimeProvider
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            long r3 = r3.longValue()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            qb0.a.b(r1)
            yf0.a<java.lang.Long> r1 = r8.$delayTimeProvider
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            long r3 = r1.longValue()
            r8.label = r2
            java.lang.Object r1 = kotlinx.coroutines.r0.a(r3, r8)
            if (r1 != r0) goto L51
            return r0
        L51:
            yf0.a<java.lang.Long> r1 = r8.$delayTimeProvider
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            long r3 = r1.longValue()
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L1c
            yf0.a<pf0.j> r8 = r8.$onComplete
            r8.invoke()
            pf0.j r8 = pf0.j.f86523a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity$doDelayTips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(kotlinx.coroutines.j0 j0Var, kotlin.coroutines.c<? super pf0.j> cVar) {
        return ((KasaTRVKe110DetailActivity$doDelayTips$1) create(j0Var, cVar)).invokeSuspend(pf0.j.f86523a);
    }
}
