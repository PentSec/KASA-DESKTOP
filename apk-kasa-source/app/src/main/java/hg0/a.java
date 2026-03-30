package hg0;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.c;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import pf0.g;
import pf0.j;
import yf0.l;
import yf0.p;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u001a@\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001al\u0010\r\u001a\u00020\u0005\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0000*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t2\u0006\u0010\n\u001a\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0001H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001e\u0010\u0010\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00022\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a\u001c\u0010\u0012\u001a\u00020\u00052\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u000bH\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "Lkotlin/coroutines/c;", "", "completion", "Lpf0/j;", "c", "(Lyf0/l;Lkotlin/coroutines/c;)V", "R", "Lkotlin/Function2;", "receiver", "", "onCancellation", "d", "(Lyf0/p;Ljava/lang/Object;Lkotlin/coroutines/c;Lyf0/l;)V", "fatalCompletion", "b", "e", "a", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class a {
    private static final void a(c<?> cVar, Throwable th2) throws Throwable {
        Result.Companion companion = Result.INSTANCE;
        cVar.resumeWith(Result.m139constructorimpl(g.a(th2)));
        throw th2;
    }

    public static final void b(c<? super j> cVar, c<?> cVar2) throws Throwable {
        try {
            c cVarC = IntrinsicsKt__IntrinsicsJvmKt.c(cVar);
            Result.Companion companion = Result.INSTANCE;
            kotlinx.coroutines.internal.g.c(cVarC, Result.m139constructorimpl(j.f86523a), null, 2, null);
        } catch (Throwable th2) {
            a(cVar2, th2);
        }
    }

    public static final <T> void c(l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) throws Throwable {
        try {
            c cVarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.a(lVar, cVar));
            Result.Companion companion = Result.INSTANCE;
            kotlinx.coroutines.internal.g.c(cVarC, Result.m139constructorimpl(j.f86523a), null, 2, null);
        } catch (Throwable th2) {
            a(cVar, th2);
        }
    }

    public static final <R, T> void d(p<? super R, ? super c<? super T>, ? extends Object> pVar, R r11, c<? super T> cVar, l<? super Throwable, j> lVar) throws Throwable {
        try {
            c cVarC = IntrinsicsKt__IntrinsicsJvmKt.c(IntrinsicsKt__IntrinsicsJvmKt.b(pVar, r11, cVar));
            Result.Companion companion = Result.INSTANCE;
            kotlinx.coroutines.internal.g.b(cVarC, Result.m139constructorimpl(j.f86523a), lVar);
        } catch (Throwable th2) {
            a(cVar, th2);
        }
    }

    public static /* synthetic */ void e(p pVar, Object obj, c cVar, l lVar, int i11, Object obj2) throws Throwable {
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        d(pVar, obj, cVar, lVar);
    }
}
