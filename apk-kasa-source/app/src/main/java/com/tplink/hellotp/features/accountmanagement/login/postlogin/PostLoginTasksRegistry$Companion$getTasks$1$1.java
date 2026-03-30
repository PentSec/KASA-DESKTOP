package com.tplink.hellotp.features.accountmanagement.login.postlogin;

import com.tplink.hellotp.domain.lightingeffects.d;
import com.tplink.hellotp.util.r;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PostLoginTasksRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.features.accountmanagement.login.postlogin.PostLoginTasksRegistry$Companion$getTasks$1$1", f = "PostLoginTasksRegistry.kt", l = {44}, m = "invokeSuspend")
final class PostLoginTasksRegistry$Companion$getTasks$1$1 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    final /* synthetic */ com.tplink.hellotp.domain.lightingeffects.d $syncDownInteractor;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PostLoginTasksRegistry$Companion$getTasks$1$1(com.tplink.hellotp.domain.lightingeffects.d dVar, kotlin.coroutines.c<? super PostLoginTasksRegistry$Companion$getTasks$1$1> cVar) {
        super(2, cVar);
        this.$syncDownInteractor = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new PostLoginTasksRegistry$Companion$getTasks$1$1(this.$syncDownInteractor, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                g.b(obj);
                com.tplink.hellotp.domain.lightingeffects.d syncDownInteractor = this.$syncDownInteractor;
                kotlin.jvm.internal.j.g(syncDownInteractor, "syncDownInteractor");
                this.label = 1;
                if (d.b.a(syncDownInteractor, false, this, 1, null) == objD) {
                    return objD;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g.b(obj);
            }
        } catch (Exception e11) {
            r.b(PostLoginTasksRegistry.INSTANCE.e(), r.d(e11));
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((PostLoginTasksRegistry$Companion$getTasks$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
