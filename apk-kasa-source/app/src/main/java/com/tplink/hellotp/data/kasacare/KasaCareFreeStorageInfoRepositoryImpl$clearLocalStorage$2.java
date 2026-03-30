package com.tplink.hellotp.data.kasacare;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.j0;
import pf0.g;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: KasaCareFreeStorageInfoRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/j0;", "Lpf0/j;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@kotlin.coroutines.jvm.internal.d(c = "com.tplink.hellotp.data.kasacare.KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2", f = "KasaCareFreeStorageInfoRepository.kt", l = {}, m = "invokeSuspend")
final class KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2 extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super j>, Object> {
    int label;
    final /* synthetic */ KasaCareFreeStorageInfoRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2(KasaCareFreeStorageInfoRepositoryImpl kasaCareFreeStorageInfoRepositoryImpl, kotlin.coroutines.c<? super KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2> cVar) {
        super(2, cVar);
        this.this$0 = kasaCareFreeStorageInfoRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2(this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        g.b(obj);
        this.this$0.cacheStorage.b();
        return j.f86523a;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super j> cVar) {
        return ((KasaCareFreeStorageInfoRepositoryImpl$clearLocalStorage$2) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
