package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\u0007\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\u000b\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Result;", "Lkotlin/Function1;", "", "Lpf0/j;", "onCancellation", "", "c", "(Ljava/lang/Object;Lyf0/l;)Ljava/lang/Object;", "Lkotlinx/coroutines/p;", "caller", "b", "(Ljava/lang/Object;Lkotlinx/coroutines/p;)Ljava/lang/Object;", DefaultStatesBean.KEY_STATE, "Lkotlin/coroutines/c;", "uCont", "a", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0})
public final class d0 {
    public static final <T> Object a(Object obj, kotlin.coroutines.c<? super T> cVar) {
        if (!(obj instanceof a0)) {
            return Result.m139constructorimpl(obj);
        }
        Result.Companion companion = Result.INSTANCE;
        return Result.m139constructorimpl(pf0.g.a(((a0) obj).cause));
    }

    public static final <T> Object b(Object obj, p<?> pVar) {
        Throwable thM142exceptionOrNullimpl = Result.m142exceptionOrNullimpl(obj);
        if (thM142exceptionOrNullimpl == null) {
            return obj;
        }
        return new a0(thM142exceptionOrNullimpl, false, 2, null);
    }

    public static final <T> Object c(Object obj, yf0.l<? super Throwable, pf0.j> lVar) {
        Throwable thM142exceptionOrNullimpl = Result.m142exceptionOrNullimpl(obj);
        if (thM142exceptionOrNullimpl == null) {
            return lVar != null ? new CompletedWithCancellation(obj, lVar) : obj;
        }
        return new a0(thM142exceptionOrNullimpl, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, yf0.l lVar, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            lVar = null;
        }
        return c(obj, lVar);
    }
}
