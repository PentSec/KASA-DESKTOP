package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.o1;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005B\u001d\u0012\f\u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000e\u0012\u0006\u0010'\u001a\u00020!¢\u0006\u0004\by\u0010zJ\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\bJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001c\u001a\u00020\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\u001e2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$JK\u0010*\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020!2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b*\u0010+J9\u0010,\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020!2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b,\u0010-J;\u0010/\u001a\u0004\u0018\u00010.2\b\u0010&\u001a\u0004\u0018\u00010\u001a2\b\u0010)\u001a\u0004\u0018\u00010\u001a2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0002012\b\u0010&\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u0010\u0019J\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u0019J\u000f\u00106\u001a\u00020\u0006H\u0001¢\u0006\u0004\b6\u0010\bJ\u0011\u00107\u001a\u0004\u0018\u00010\u001aH\u0010¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u000e2\b\u00109\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\n\u001a\u00020\tH\u0010¢\u0006\u0004\b:\u0010;J\u0019\u0010<\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b<\u0010\fJ\u0017\u0010=\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u001e2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b?\u0010@J)\u0010A\u001a\u00020\u000e2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bA\u0010\u0012J\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010F\u001a\u0004\u0018\u00010\u001aH\u0001¢\u0006\u0004\bF\u00108J \u0010I\u001a\u00020\u000e2\f\u0010H\u001a\b\u0012\u0004\u0012\u00028\u00000GH\u0016ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ-\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00028\u00002\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\bL\u0010MJ)\u0010N\u001a\u00020\u000e2\u0018\u0010\u0010\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\rj\u0002`\u000fH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u000eH\u0000¢\u0006\u0004\bP\u0010\u0019J#\u0010Q\u001a\u0004\u0018\u00010\u001a2\u0006\u0010K\u001a\u00028\u00002\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bQ\u0010RJ9\u0010S\u001a\u0004\u0018\u00010\u001a2\u0006\u0010K\u001a\u00028\u00002\b\u0010)\u001a\u0004\u0018\u00010\u001a2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u0004\u0018\u00010\u001a2\u0006\u0010U\u001a\u00020\tH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u001aH\u0016¢\u0006\u0004\bY\u0010JJ\u001b\u0010[\u001a\u00020\u000e*\u00020Z2\u0006\u0010K\u001a\u00028\u0000H\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0010¢\u0006\u0004\b]\u0010^J\u001b\u0010_\u001a\u0004\u0018\u00010\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0010¢\u0006\u0004\b_\u0010`J\u000f\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020aH\u0014¢\u0006\u0004\bd\u0010cR \u0010i\u001a\b\u0012\u0004\u0012\u00028\u00000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010n\u001a\u00020j8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b]\u0010k\u001a\u0004\bl\u0010mR\u0018\u0010p\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010oR\u0014\u0010r\u001a\u00020a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010cR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bs\u00108R\u0014\u0010t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\bR\u0014\u0010u\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\bR\u001c\u0010x\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010w\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006{"}, d2 = {"Lkotlinx/coroutines/q;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/t0;", "Lkotlinx/coroutines/p;", "Lkotlin/coroutines/jvm/internal/c;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "", "C", "()Z", "", "cause", "n", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lpf0/j;", "Lkotlinx/coroutines/CompletionHandler;", "handler", "k", "(Lyf0/l;Ljava/lang/Throwable;)V", "O", "M", "Lkotlinx/coroutines/w0;", "B", "()Lkotlinx/coroutines/w0;", "H", "()V", "", DefaultStatesBean.KEY_STATE, ExifInterface.LONGITUDE_EAST, "(Lyf0/l;Ljava/lang/Object;)V", "Lkotlinx/coroutines/n;", "D", "(Lyf0/l;)Lkotlinx/coroutines/n;", "", RtspHeaders.Values.MODE, "r", "(I)V", "Lkotlinx/coroutines/b2;", "proposedUpdate", "resumeMode", "onCancellation", "idempotent", "L", "(Lkotlinx/coroutines/b2;Ljava/lang/Object;ILyf0/l;Ljava/lang/Object;)Ljava/lang/Object;", "J", "(Ljava/lang/Object;ILyf0/l;)V", "Lkotlinx/coroutines/internal/y;", "N", "(Ljava/lang/Object;Ljava/lang/Object;Lyf0/l;)Lkotlinx/coroutines/internal/y;", "", "i", "(Ljava/lang/Object;)Ljava/lang/Void;", "p", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "I", "h", "()Ljava/lang/Object;", "takenState", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "f", "G", "(Ljava/lang/Throwable;)V", "j", "(Lkotlinx/coroutines/n;Ljava/lang/Throwable;)V", "l", "Lkotlinx/coroutines/o1;", "parent", "t", "(Lkotlinx/coroutines/o1;)Ljava/lang/Throwable;", "v", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "value", "x", "(Ljava/lang/Object;Lyf0/l;)V", "m", "(Lyf0/l;)V", "o", "s", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "c", "(Ljava/lang/Object;Ljava/lang/Object;Lyf0/l;)Ljava/lang/Object;", "exception", "u", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "q", "Lkotlinx/coroutines/CoroutineDispatcher;", "z", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "F", "Lkotlin/coroutines/c;", "Lkotlin/coroutines/c;", "b", "()Lkotlin/coroutines/c;", "delegate", "Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/w0;", "parentHandle", "y", "stateDebugRepresentation", "w", "isActive", "isCompleted", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/c;", "callerFrame", "<init>", "(Lkotlin/coroutines/c;I)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class q<T> extends t0<T> implements p<T>, kotlin.coroutines.jvm.internal.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f81485g = AtomicIntegerFieldUpdater.newUpdater(q.class, "_decision");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f81486i = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final kotlin.coroutines.c<T> delegate;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final CoroutineContext context;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private w0 parentHandle;

    /* JADX WARN: Multi-variable type inference failed */
    public q(kotlin.coroutines.c<? super T> cVar, int i11) {
        super(i11);
        this.delegate = cVar;
        this.context = cVar.getContext();
        this._decision = 0;
        this._state = d.f81315a;
    }

    private final w0 B() {
        o1 o1Var = (o1) getContext().get(o1.INSTANCE);
        if (o1Var == null) {
            return null;
        }
        w0 w0VarD = o1.a.d(o1Var, true, false, new u(this), 2, null);
        this.parentHandle = w0VarD;
        return w0VarD;
    }

    private final boolean C() {
        return u0.c(this.resumeMode) && ((kotlinx.coroutines.internal.f) this.delegate).n();
    }

    private final n D(yf0.l<? super Throwable, pf0.j> handler) {
        return handler instanceof n ? (n) handler : new l1(handler);
    }

    private final void E(yf0.l<? super Throwable, pf0.j> handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    private final void H() {
        kotlin.coroutines.c<T> cVar = this.delegate;
        kotlinx.coroutines.internal.f fVar = cVar instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) cVar : null;
        Throwable thR = fVar != null ? fVar.r(this) : null;
        if (thR == null) {
            return;
        }
        o();
        f(thR);
    }

    private final void J(Object proposedUpdate, int resumeMode, yf0.l<? super Throwable, pf0.j> onCancellation) {
        Object obj;
        do {
            obj = this._state;
            if (!(obj instanceof b2)) {
                if (obj instanceof t) {
                    t tVar = (t) obj;
                    if (tVar.c()) {
                        if (onCancellation == null) {
                            return;
                        }
                        l(onCancellation, tVar.cause);
                        return;
                    }
                }
                i(proposedUpdate);
                throw new KotlinNothingValueException();
            }
        } while (!androidx.concurrent.futures.a.a(f81486i, this, obj, L((b2) obj, proposedUpdate, resumeMode, onCancellation, null)));
        p();
        r(resumeMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void K(q qVar, Object obj, int i11, yf0.l lVar, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i12 & 4) != 0) {
            lVar = null;
        }
        qVar.J(obj, i11, lVar);
    }

    private final Object L(b2 state, Object proposedUpdate, int resumeMode, yf0.l<? super Throwable, pf0.j> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof a0) {
            return proposedUpdate;
        }
        if (!u0.b(resumeMode) && idempotent == null) {
            return proposedUpdate;
        }
        if (onCancellation != null || (((state instanceof n) && !(state instanceof g)) || idempotent != null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof n ? (n) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    private final boolean M() {
        do {
            int i11 = this._decision;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f81485g.compareAndSet(this, 0, 2));
        return true;
    }

    private final kotlinx.coroutines.internal.y N(Object proposedUpdate, Object idempotent, yf0.l<? super Throwable, pf0.j> onCancellation) {
        Object obj;
        do {
            obj = this._state;
            if (!(obj instanceof b2)) {
                if ((obj instanceof CompletedContinuation) && idempotent != null && ((CompletedContinuation) obj).idempotentResume == idempotent) {
                    return r.f81491a;
                }
                return null;
            }
        } while (!androidx.concurrent.futures.a.a(f81486i, this, obj, L((b2) obj, proposedUpdate, this.resumeMode, onCancellation, idempotent)));
        p();
        return r.f81491a;
    }

    private final boolean O() {
        do {
            int i11 = this._decision;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f81485g.compareAndSet(this, 0, 1));
        return true;
    }

    private final Void i(Object proposedUpdate) {
        throw new IllegalStateException(kotlin.jvm.internal.j.p("Already resumed, but proposed with update ", proposedUpdate).toString());
    }

    private final void k(yf0.l<? super Throwable, pf0.j> handler, Throwable cause) {
        try {
            handler.invoke(cause);
        } catch (Throwable th2) {
            g0.a(getContext(), new CompletionHandlerException(kotlin.jvm.internal.j.p("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    private final boolean n(Throwable cause) {
        if (C()) {
            return ((kotlinx.coroutines.internal.f) this.delegate).o(cause);
        }
        return false;
    }

    private final void p() {
        if (C()) {
            return;
        }
        o();
    }

    private final void r(int mode) {
        if (M()) {
            return;
        }
        u0.a(this, mode);
    }

    private final String y() {
        Object obj = get_state();
        return obj instanceof b2 ? "Active" : obj instanceof t ? "Cancelled" : "Completed";
    }

    public void A() {
        w0 w0VarB = B();
        if (w0VarB != null && isCompleted()) {
            w0VarB.dispose();
            this.parentHandle = a2.f81262a;
        }
    }

    protected String F() {
        return "CancellableContinuation";
    }

    public final void G(Throwable cause) {
        if (n(cause)) {
            return;
        }
        f(cause);
        p();
    }

    public final boolean I() {
        Object obj = this._state;
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            o();
            return false;
        }
        this._decision = 0;
        this._state = d.f81315a;
        return true;
    }

    @Override // kotlinx.coroutines.t0
    public void a(Object takenState, Throwable cause) {
        while (true) {
            Object obj = this._state;
            if (obj instanceof b2) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj instanceof a0) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (!(!completedContinuation.c())) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                if (androidx.concurrent.futures.a.a(f81486i, this, obj, CompletedContinuation.b(completedContinuation, null, null, null, null, cause, 15, null))) {
                    completedContinuation.d(this, cause);
                    return;
                }
            } else if (androidx.concurrent.futures.a.a(f81486i, this, obj, new CompletedContinuation(obj, null, null, null, cause, 14, null))) {
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.t0
    public final kotlin.coroutines.c<T> b() {
        return this.delegate;
    }

    @Override // kotlinx.coroutines.p
    public Object c(T value, Object idempotent, yf0.l<? super Throwable, pf0.j> onCancellation) {
        return N(value, idempotent, onCancellation);
    }

    @Override // kotlinx.coroutines.t0
    public Throwable d(Object state) {
        Throwable thD = super.d(state);
        if (thD == null) {
            return null;
        }
        b();
        return thD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.t0
    public <T> T e(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // kotlinx.coroutines.p
    public boolean f(Throwable cause) {
        Object obj;
        boolean z11;
        do {
            obj = this._state;
            if (!(obj instanceof b2)) {
                return false;
            }
            z11 = obj instanceof n;
        } while (!androidx.concurrent.futures.a.a(f81486i, this, obj, new t(this, cause, z11)));
        n nVar = z11 ? (n) obj : null;
        if (nVar != null) {
            j(nVar, cause);
        }
        p();
        r(this.resumeMode);
        return true;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        kotlin.coroutines.c<T> cVar = this.delegate;
        if (cVar instanceof kotlin.coroutines.jvm.internal.c) {
            return (kotlin.coroutines.jvm.internal.c) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.c
    public CoroutineContext getContext() {
        return this.context;
    }

    @Override // kotlinx.coroutines.t0
    public Object h() {
        return get_state();
    }

    @Override // kotlinx.coroutines.p
    public boolean isActive() {
        return get_state() instanceof b2;
    }

    @Override // kotlinx.coroutines.p
    public boolean isCompleted() {
        return !(get_state() instanceof b2);
    }

    public final void j(n handler, Throwable cause) {
        try {
            handler.a(cause);
        } catch (Throwable th2) {
            g0.a(getContext(), new CompletionHandlerException(kotlin.jvm.internal.j.p("Exception in invokeOnCancellation handler for ", this), th2));
        }
    }

    public final void l(yf0.l<? super Throwable, pf0.j> onCancellation, Throwable cause) {
        try {
            onCancellation.invoke(cause);
        } catch (Throwable th2) {
            g0.a(getContext(), new CompletionHandlerException(kotlin.jvm.internal.j.p("Exception in resume onCancellation handler for ", this), th2));
        }
    }

    @Override // kotlinx.coroutines.p
    public void m(yf0.l<? super Throwable, pf0.j> handler) {
        n nVarD = D(handler);
        while (true) {
            Object obj = this._state;
            if (obj instanceof d) {
                if (androidx.concurrent.futures.a.a(f81486i, this, obj, nVarD)) {
                    return;
                }
            } else if (obj instanceof n) {
                E(handler, obj);
            } else {
                boolean z11 = obj instanceof a0;
                if (z11) {
                    a0 a0Var = (a0) obj;
                    if (!a0Var.b()) {
                        E(handler, obj);
                    }
                    if (obj instanceof t) {
                        if (!z11) {
                            a0Var = null;
                        }
                        k(handler, a0Var != null ? a0Var.cause : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        E(handler, obj);
                    }
                    if (nVarD instanceof g) {
                        return;
                    }
                    if (completedContinuation.c()) {
                        k(handler, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (androidx.concurrent.futures.a.a(f81486i, this, obj, CompletedContinuation.b(completedContinuation, null, nVarD, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (nVarD instanceof g) {
                        return;
                    }
                    if (androidx.concurrent.futures.a.a(f81486i, this, obj, new CompletedContinuation(obj, nVarD, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    public final void o() {
        w0 w0Var = this.parentHandle;
        if (w0Var == null) {
            return;
        }
        w0Var.dispose();
        this.parentHandle = a2.f81262a;
    }

    @Override // kotlinx.coroutines.p
    public void q(Object token) {
        r(this.resumeMode);
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(Object result) {
        K(this, d0.b(result, this), this.resumeMode, null, 4, null);
    }

    @Override // kotlinx.coroutines.p
    public Object s(T value, Object idempotent) {
        return N(value, idempotent, null);
    }

    public Throwable t(o1 parent) {
        return parent.t();
    }

    public String toString() {
        return F() + '(' + l0.c(this.delegate) + "){" + y() + "}@" + l0.b(this);
    }

    @Override // kotlinx.coroutines.p
    public Object u(Throwable exception) {
        return N(new a0(exception, false, 2, null), null, null);
    }

    public final Object v() {
        o1 o1Var;
        boolean zC = C();
        if (O()) {
            if (this.parentHandle == null) {
                B();
            }
            if (zC) {
                H();
            }
            return kotlin.coroutines.intrinsics.b.d();
        }
        if (zC) {
            H();
        }
        Object obj = get_state();
        if (obj instanceof a0) {
            throw ((a0) obj).cause;
        }
        if (!u0.b(this.resumeMode) || (o1Var = (o1) getContext().get(o1.INSTANCE)) == null || o1Var.isActive()) {
            return e(obj);
        }
        CancellationException cancellationExceptionT = o1Var.t();
        a(obj, cancellationExceptionT);
        throw cancellationExceptionT;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Object get_state() {
        return this._state;
    }

    @Override // kotlinx.coroutines.p
    public void x(T value, yf0.l<? super Throwable, pf0.j> onCancellation) {
        J(value, this.resumeMode, onCancellation);
    }

    @Override // kotlinx.coroutines.p
    public void z(CoroutineDispatcher coroutineDispatcher, T t11) {
        kotlin.coroutines.c<T> cVar = this.delegate;
        kotlinx.coroutines.internal.f fVar = cVar instanceof kotlinx.coroutines.internal.f ? (kotlinx.coroutines.internal.f) cVar : null;
        K(this, t11, (fVar != null ? fVar.dispatcher : null) == coroutineDispatcher ? 4 : this.resumeMode, null, 4, null);
    }
}
