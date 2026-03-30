package com.tplink.hellotp.features.accountmanagement.logout.postlogout;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: PostLogoutTasksRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.features.accountmanagement.logout.postlogout.PostLogoutTasksRegistry$Companion$getTasks$1$1", f = "PostLogoutTasksRegistry.kt", l = {35}, m = "invokeSuspend")
final class PostLogoutTasksRegistry$Companion$getTasks$1$1 extends SuspendLambda implements p<j0, c<? super j>, Object> {
    final /* synthetic */ com.tplink.hellotp.data.lightingeffects.b $lightingEffectsRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PostLogoutTasksRegistry$Companion$getTasks$1$1(com.tplink.hellotp.data.lightingeffects.b bVar, c<? super PostLogoutTasksRegistry$Companion$getTasks$1$1> cVar) {
        super(2, cVar);
        this.$lightingEffectsRepository = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final c<j> create(Object obj, c<?> cVar) {
        return new PostLogoutTasksRegistry$Companion$getTasks$1$1(this.$lightingEffectsRepository, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            com.tplink.hellotp.data.lightingeffects.b bVar = this.$lightingEffectsRepository;
            this.label = 1;
            if (bVar.a(this) == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, c<? super j> cVar) {
        return ((PostLogoutTasksRegistry$Companion$getTasks$1$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
