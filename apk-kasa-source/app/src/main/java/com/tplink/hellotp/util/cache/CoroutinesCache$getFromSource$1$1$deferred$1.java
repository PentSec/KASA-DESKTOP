package com.tplink.hellotp.util.cache;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.d;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o0;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: CoroutinesCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "Lkotlinx/coroutines/o0;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@d(c = "com.tplink.hellotp.util.cache.CoroutinesCache$getFromSource$1$1$deferred$1", f = "CoroutinesCache.kt", l = {113}, m = "invokeSuspend")
final class CoroutinesCache$getFromSource$1$1$deferred$1<T> extends SuspendLambda implements p<j0, kotlin.coroutines.c<? super o0<? extends T>>, Object> {
    final /* synthetic */ l<kotlin.coroutines.c<? super o0<? extends T>>, Object> $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CoroutinesCache$getFromSource$1$1$deferred$1(l<? super kotlin.coroutines.c<? super o0<? extends T>>, ? extends Object> lVar, kotlin.coroutines.c<? super CoroutinesCache$getFromSource$1$1$deferred$1> cVar) {
        super(2, cVar);
        this.$source = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<j> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new CoroutinesCache$getFromSource$1$1$deferred$1(this.$source, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i11 = this.label;
        if (i11 == 0) {
            g.b(obj);
            l<kotlin.coroutines.c<? super o0<? extends T>>, Object> lVar = this.$source;
            this.label = 1;
            obj = lVar.invoke(this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g.b(obj);
        }
        return obj;
    }

    @Override // yf0.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo6invoke(j0 j0Var, kotlin.coroutines.c<? super o0<? extends T>> cVar) {
        return ((CoroutinesCache$getFromSource$1$1$deferred$1) create(j0Var, cVar)).invokeSuspend(j.f86523a);
    }
}
