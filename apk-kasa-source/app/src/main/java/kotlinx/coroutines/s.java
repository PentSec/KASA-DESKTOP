package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000\u001a\u0018\u0010\t\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u001a\u0018\u0010\f\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0007¨\u0006\r"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/coroutines/c;", "delegate", "Lkotlinx/coroutines/q;", "b", "Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "node", "Lpf0/j;", "c", "Lkotlinx/coroutines/w0;", "handle", "a", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class s {
    public static final void a(p<?> pVar, w0 w0Var) {
        pVar.m(new x0(w0Var));
    }

    public static final <T> q<T> b(kotlin.coroutines.c<? super T> cVar) {
        if (!(cVar instanceof kotlinx.coroutines.internal.f)) {
            return new q<>(cVar, 1);
        }
        q<T> qVarJ = ((kotlinx.coroutines.internal.f) cVar).j();
        if (qVarJ == null || !qVarJ.I()) {
            qVarJ = null;
        }
        return qVarJ == null ? new q<>(cVar, 2) : qVarJ;
    }

    public static final void c(p<?> pVar, LockFreeLinkedListNode lockFreeLinkedListNode) {
        pVar.m(new d2(lockFreeLinkedListNode));
    }
}
