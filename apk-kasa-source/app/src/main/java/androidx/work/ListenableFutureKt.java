package androidx.work;

import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.l;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.q;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"R", "Lcom/google/common/util/concurrent/l;", "await", "(Lcom/google/common/util/concurrent/l;Lkotlin/coroutines/c;)Ljava/lang/Object;", "work-runtime-ktx_release"}, k = 2, mv = {1, 5, 1})
public final class ListenableFutureKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(l<R> lVar, c<? super R> cVar) throws Throwable {
        if (lVar.isDone()) {
            try {
                return lVar.get();
            } catch (ExecutionException e11) {
                Throwable cause = e11.getCause();
                if (cause == null) {
                    throw e11;
                }
                throw cause;
            }
        }
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        lVar.addListener(new ListenableFutureKt$await$2$1(qVar, lVar), DirectExecutor.INSTANCE);
        Object objV = qVar.v();
        if (objV == b.d()) {
            f.c(cVar);
        }
        return objV;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(l<R> lVar, c<? super R> cVar) throws Throwable {
        if (lVar.isDone()) {
            try {
                return lVar.get();
            } catch (ExecutionException e11) {
                Throwable cause = e11.getCause();
                if (cause == null) {
                    throw e11;
                }
                throw cause;
            }
        }
        i.c(0);
        q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.c(cVar), 1);
        qVar.A();
        lVar.addListener(new ListenableFutureKt$await$2$1(qVar, lVar), DirectExecutor.INSTANCE);
        Object objV = qVar.v();
        if (objV == b.d()) {
            f.c(cVar);
        }
        i.c(1);
        return objV;
    }
}
