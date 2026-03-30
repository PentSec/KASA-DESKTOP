package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\n\u001a\u00020\tJ\u0012\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0014R*\u0010\u0011\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lkotlinx/coroutines/n2;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/internal/w;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "oldValue", "Lpf0/j;", "N0", "", "M0", DefaultStatesBean.KEY_STATE, "H0", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "d", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "Lkotlin/coroutines/c;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/c;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public final class n2<T> extends kotlinx.coroutines.internal.w<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ThreadLocal<Pair<CoroutineContext, Object>> threadStateToRecover;

    /* JADX WARN: Illegal instructions before constructor call */
    public n2(CoroutineContext coroutineContext, kotlin.coroutines.c<? super T> cVar) {
        o2 o2Var = o2.f81482a;
        super(coroutineContext.get(o2Var) == null ? coroutineContext.plus(o2Var) : coroutineContext, cVar);
        this.threadStateToRecover = new ThreadLocal<>();
    }

    @Override // kotlinx.coroutines.internal.w, kotlinx.coroutines.a
    protected void H0(Object obj) {
        Pair<CoroutineContext, Object> pair = this.threadStateToRecover.get();
        if (pair != null) {
            ThreadContextKt.a(pair.component1(), pair.component2());
            this.threadStateToRecover.set(null);
        }
        Object objA = d0.a(obj, this.uCont);
        kotlin.coroutines.c<T> cVar = this.uCont;
        CoroutineContext context = cVar.getContext();
        Object objC = ThreadContextKt.c(context, null);
        n2<?> n2VarG = objC != ThreadContextKt.f81411a ? CoroutineContextKt.g(cVar, context, objC) : null;
        try {
            this.uCont.resumeWith(objA);
            pf0.j jVar = pf0.j.f86523a;
        } finally {
            if (n2VarG == null || n2VarG.M0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }

    public final boolean M0() {
        if (this.threadStateToRecover.get() == null) {
            return false;
        }
        this.threadStateToRecover.set(null);
        return true;
    }

    public final void N0(CoroutineContext coroutineContext, Object obj) {
        this.threadStateToRecover.set(pf0.h.a(coroutineContext, obj));
    }
}
