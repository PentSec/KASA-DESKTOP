package hg0;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.internal.w;
import kotlinx.coroutines.v1;
import pf0.g;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aT\u0010\u000b\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aV\u0010\u000f\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\n\u001a\u00028\u00012\"\u0010\u000e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "", "completion", "Lpf0/j;", "a", "(Lyf0/l;Lkotlin/coroutines/c;)V", "R", "Lkotlin/Function2;", "receiver", "b", "(Lyf0/p;Ljava/lang/Object;Lkotlin/coroutines/c;)V", "Lkotlinx/coroutines/internal/w;", "block", "c", "(Lkotlinx/coroutines/internal/w;Ljava/lang/Object;Lyf0/p;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class b {
    public static final <T> void a(l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) {
        c cVarA = f.a(cVar);
        try {
            CoroutineContext context = cVar.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objInvoke = ((l) q.e(lVar, 1)).invoke(cVarA);
                if (objInvoke != kotlin.coroutines.intrinsics.b.d()) {
                    cVarA.resumeWith(Result.m139constructorimpl(objInvoke));
                }
            } finally {
                ThreadContextKt.a(context, objC);
            }
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            cVarA.resumeWith(Result.m139constructorimpl(g.a(th2)));
        }
    }

    public static final <R, T> void b(p<? super R, ? super c<? super T>, ? extends Object> pVar, R r11, c<? super T> cVar) {
        c cVarA = f.a(cVar);
        try {
            CoroutineContext context = cVar.getContext();
            Object objC = ThreadContextKt.c(context, null);
            try {
                Object objMo6invoke = ((p) q.e(pVar, 2)).mo6invoke(r11, cVarA);
                if (objMo6invoke != kotlin.coroutines.intrinsics.b.d()) {
                    cVarA.resumeWith(Result.m139constructorimpl(objMo6invoke));
                }
            } finally {
                ThreadContextKt.a(context, objC);
            }
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            cVarA.resumeWith(Result.m139constructorimpl(g.a(th2)));
        }
    }

    public static final <T, R> Object c(w<? super T> wVar, R r11, p<? super R, ? super c<? super T>, ? extends Object> pVar) {
        Object a0Var;
        Object objK0;
        try {
            a0Var = ((p) q.e(pVar, 2)).mo6invoke(r11, wVar);
        } catch (Throwable th2) {
            a0Var = new a0(th2, false, 2, null);
        }
        if (a0Var != kotlin.coroutines.intrinsics.b.d() && (objK0 = wVar.k0(a0Var)) != v1.f81574b) {
            if (objK0 instanceof a0) {
                throw ((a0) objK0).cause;
            }
            return v1.h(objK0);
        }
        return kotlin.coroutines.intrinsics.b.d();
    }
}
