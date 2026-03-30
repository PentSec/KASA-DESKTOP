package gg0;

import androidx.exifinterface.media.ExifInterface;
import com.google.common.util.concurrent.l;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.j0;
import yf0.p;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/j0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/CoroutineStart;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/c;", "", "block", "Lcom/google/common/util/concurrent/l;", "a", "(Lkotlinx/coroutines/j0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lyf0/p;)Lcom/google/common/util/concurrent/l;", "kotlinx-coroutines-guava"}, k = 2, mv = {1, 6, 0})
public final class d {
    public static final <T> l<T> a(j0 j0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, p<? super j0, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar) {
        if (!coroutineStart.isLazy()) {
            c cVar = new c(CoroutineContextKt.e(j0Var, coroutineContext));
            cVar.K0(coroutineStart, cVar, pVar);
            return cVar.future;
        }
        throw new IllegalArgumentException((coroutineStart + " start is not supported").toString());
    }
}
