package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u001d2\u00020\u0001:\u0001\tJ\f\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H'J\b\u0010\u0006\u001a\u00020\u0005H&J\u001a\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003H&J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH'J\"\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\b0\u000ej\u0002`\u0010H&J6\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\u0018\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\b0\u000ej\u0002`\u0010H'R\u0014\u0010\u0017\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/o1;", "Lkotlin/coroutines/CoroutineContext$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "t", "", "start", "cause", "Lpf0/j;", "b", "Lkotlinx/coroutines/x;", "child", "Lkotlinx/coroutines/v;", "p", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/w0;", "r", "onCancelling", "invokeImmediately", "y", "isActive", "()Z", "Lkotlin/sequences/g;", "a", "()Lkotlin/sequences/g;", "children", "h4", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public interface o1 extends CoroutineContext.a {

    /* JADX INFO: renamed from: h4, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f81481a;

    /* JADX INFO: compiled from: Job.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ void a(o1 o1Var, CancellationException cancellationException, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                cancellationException = null;
            }
            o1Var.b(cancellationException);
        }

        public static <R> R b(o1 o1Var, R r11, yf0.p<? super R, ? super CoroutineContext.a, ? extends R> pVar) {
            return (R) CoroutineContext.a.C0587a.a(o1Var, r11, pVar);
        }

        public static <E extends CoroutineContext.a> E c(o1 o1Var, CoroutineContext.b<E> bVar) {
            return (E) CoroutineContext.a.C0587a.b(o1Var, bVar);
        }

        public static /* synthetic */ w0 d(o1 o1Var, boolean z11, boolean z12, yf0.l lVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i11 & 1) != 0) {
                z11 = false;
            }
            if ((i11 & 2) != 0) {
                z12 = true;
            }
            return o1Var.y(z11, z12, lVar);
        }

        public static CoroutineContext e(o1 o1Var, CoroutineContext.b<?> bVar) {
            return CoroutineContext.a.C0587a.c(o1Var, bVar);
        }

        public static CoroutineContext f(o1 o1Var, CoroutineContext coroutineContext) {
            return CoroutineContext.a.C0587a.d(o1Var, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.o1$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Job.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlinx/coroutines/o1$b;", "Lkotlin/coroutines/CoroutineContext$b;", "Lkotlinx/coroutines/o1;", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class Companion implements CoroutineContext.b<o1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f81481a = new Companion();

        private Companion() {
        }
    }

    kotlin.sequences.g<o1> a();

    void b(CancellationException cancellationException);

    boolean isActive();

    v p(x child);

    w0 r(yf0.l<? super Throwable, pf0.j> lVar);

    boolean start();

    CancellationException t();

    w0 y(boolean z11, boolean z12, yf0.l<? super Throwable, pf0.j> lVar);
}
