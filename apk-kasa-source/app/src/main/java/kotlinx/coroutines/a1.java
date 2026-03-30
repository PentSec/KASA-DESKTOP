package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\b \u0018\u00002\u00020\u00012\u00020\u0002:\u000356\u001cB\u0007¢\u0006\u0004\b4\u0010\rJ\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\rJ%\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\n\u0010\"\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b#\u0010$J\u001b\u0010%\u001a\u00020\u000b2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000bH\u0004¢\u0006\u0004\b)\u0010\rR$\u0010/\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00068B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u0010,R\u0014\u00103\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u001f¨\u00067"}, d2 = {"Lkotlinx/coroutines/a1;", "Lkotlinx/coroutines/b1;", "Lkotlinx/coroutines/q0;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "Q", "(Ljava/lang/Runnable;)Z", "N", "()Ljava/lang/Runnable;", "Lpf0/j;", "M", "()V", "Lkotlinx/coroutines/a1$b;", "a0", "(Lkotlinx/coroutines/a1$b;)Z", "", "now", "delayedTask", "", "X", "(JLkotlinx/coroutines/a1$b;)I", "U", EnumTRVState.TRV_SHUTDOWN, "timeMillis", "Lkotlinx/coroutines/p;", "continuation", "c", "(JLkotlinx/coroutines/p;)V", ExifInterface.LONGITUDE_EAST, "()J", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "P", "(Ljava/lang/Runnable;)V", ExifInterface.LONGITUDE_WEST, "(JLkotlinx/coroutines/a1$b;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "value", "R", "()Z", "Z", "(Z)V", "isCompleted", ExifInterface.GPS_DIRECTION_TRUE, "isEmpty", "q", "nextTime", "<init>", "a", "b", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class a1 extends b1 implements q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f81254d = AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "_queue");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f81255e = AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/a1$a;", "Lkotlinx/coroutines/a1$b;", "Lpf0/j;", "run", "", "toString", "Lkotlinx/coroutines/p;", "d", "Lkotlinx/coroutines/p;", "cont", "", "nanoTime", "<init>", "(Lkotlinx/coroutines/a1;JLkotlinx/coroutines/p;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    private final class a extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final p<pf0.j> cont;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j11, p<? super pf0.j> pVar) {
            super(j11);
            this.cont = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.z(a1.this, pf0.j.f86523a);
        }

        @Override // kotlinx.coroutines.a1.b
        public String toString() {
            return kotlin.jvm.internal.j.p(super.toString(), this.cont);
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0014H\u0016R\u0016\u0010\u0018\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R0\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010$8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010&\"\u0004\b\u0016\u0010'¨\u0006+"}, d2 = {"Lkotlinx/coroutines/a1$b;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/w0;", "Lkotlinx/coroutines/internal/d0;", "other", "", "d", "", "now", "", "g", "Lkotlinx/coroutines/a1$c;", "delayed", "Lkotlinx/coroutines/a1;", "eventLoop", "f", "Lpf0/j;", "dispose", "", "toString", "a", "J", "nanoTime", "", "b", "Ljava/lang/Object;", "_heap", "c", "I", "getIndex", "()I", "setIndex", "(I)V", FirebaseAnalytics.Param.INDEX, "Lkotlinx/coroutines/internal/c0;", "value", "()Lkotlinx/coroutines/internal/c0;", "(Lkotlinx/coroutines/internal/c0;)V", "heap", "<init>", "(J)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static abstract class b implements Runnable, Comparable<b>, w0, kotlinx.coroutines.internal.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Object _heap;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private int index = -1;

        public b(long j11) {
            this.nanoTime = j11;
        }

        @Override // kotlinx.coroutines.internal.d0
        public void a(kotlinx.coroutines.internal.c0<?> c0Var) {
            if (!(this._heap != d1.f81316a)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = c0Var;
        }

        @Override // kotlinx.coroutines.internal.d0
        public kotlinx.coroutines.internal.c0<?> c() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.c0) {
                return (kotlinx.coroutines.internal.c0) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b other) {
            long j11 = this.nanoTime - other.nanoTime;
            if (j11 > 0) {
                return 1;
            }
            return j11 < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.w0
        public final synchronized void dispose() {
            Object obj = this._heap;
            if (obj == d1.f81316a) {
                return;
            }
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                cVar.g(this);
            }
            this._heap = d1.f81316a;
        }

        public final synchronized int f(long now, c delayed, a1 eventLoop) {
            if (this._heap == d1.f81316a) {
                return 2;
            }
            synchronized (delayed) {
                b bVarB = delayed.b();
                if (eventLoop.R()) {
                    return 1;
                }
                if (bVarB == null) {
                    delayed.timeNow = now;
                } else {
                    long j11 = bVarB.nanoTime;
                    if (j11 - now < 0) {
                        now = j11;
                    }
                    if (now - delayed.timeNow > 0) {
                        delayed.timeNow = now;
                    }
                }
                long j12 = this.nanoTime;
                long j13 = delayed.timeNow;
                if (j12 - j13 < 0) {
                    this.nanoTime = j13;
                }
                delayed.a(this);
                return 0;
            }
        }

        public final boolean g(long now) {
            return now - this.nanoTime >= 0;
        }

        @Override // kotlinx.coroutines.internal.d0
        public int getIndex() {
            return this.index;
        }

        @Override // kotlinx.coroutines.internal.d0
        public void setIndex(int i11) {
            this.index = i11;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: compiled from: EventLoop.common.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/a1$c;", "Lkotlinx/coroutines/internal/c0;", "Lkotlinx/coroutines/a1$b;", "", "b", "J", "timeNow", "<init>", "(J)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
    public static final class c extends kotlinx.coroutines.internal.c0<b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        public long timeNow;

        public c(long j11) {
            this.timeNow = j11;
        }
    }

    private final void M() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f81254d, this, null, d1.f81317b)) {
                    return;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.p) {
                ((kotlinx.coroutines.internal.p) obj).d();
                return;
            } else {
                if (obj == d1.f81317b) {
                    return;
                }
                kotlinx.coroutines.internal.p pVar = new kotlinx.coroutines.internal.p(8, true);
                pVar.a((Runnable) obj);
                if (androidx.concurrent.futures.a.a(f81254d, this, obj, pVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable N() {
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (obj instanceof kotlinx.coroutines.internal.p) {
                kotlinx.coroutines.internal.p pVar = (kotlinx.coroutines.internal.p) obj;
                Object objJ = pVar.j();
                if (objJ != kotlinx.coroutines.internal.p.f81449h) {
                    return (Runnable) objJ;
                }
                androidx.concurrent.futures.a.a(f81254d, this, obj, pVar.i());
            } else {
                if (obj == d1.f81317b) {
                    return null;
                }
                if (androidx.concurrent.futures.a.a(f81254d, this, obj, null)) {
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean Q(Runnable task) {
        while (true) {
            Object obj = this._queue;
            if (R()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.a.a(f81254d, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.p) {
                kotlinx.coroutines.internal.p pVar = (kotlinx.coroutines.internal.p) obj;
                int iA = pVar.a(task);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.a.a(f81254d, this, obj, pVar.i());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == d1.f81317b) {
                    return false;
                }
                kotlinx.coroutines.internal.p pVar2 = new kotlinx.coroutines.internal.p(8, true);
                pVar2.a((Runnable) obj);
                pVar2.a(task);
                if (androidx.concurrent.futures.a.a(f81254d, this, obj, pVar2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean R() {
        return this._isCompleted;
    }

    private final void U() {
        kotlinx.coroutines.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) this._delayed;
            b bVarI = cVar == null ? null : cVar.i();
            if (bVarI == null) {
                return;
            } else {
                J(jNanoTime, bVarI);
            }
        }
    }

    private final int X(long now, b delayedTask) {
        if (R()) {
            return 1;
        }
        c cVar = (c) this._delayed;
        if (cVar == null) {
            androidx.concurrent.futures.a.a(f81255e, this, null, new c(now));
            Object obj = this._delayed;
            kotlin.jvm.internal.j.e(obj);
            cVar = (c) obj;
        }
        return delayedTask.f(now, cVar, this);
    }

    private final void Z(boolean z11) {
        this._isCompleted = z11 ? 1 : 0;
    }

    private final boolean a0(b task) {
        c cVar = (c) this._delayed;
        return (cVar == null ? null : cVar.e()) == task;
    }

    @Override // kotlinx.coroutines.z0
    public long E() {
        b bVarH;
        if (G()) {
            return 0L;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.d()) {
            kotlinx.coroutines.c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (cVar) {
                    b bVarB = cVar.b();
                    if (bVarB != null) {
                        b bVar = bVarB;
                        bVarH = bVar.g(jNanoTime) ? Q(bVar) : false ? cVar.h(0) : null;
                    }
                }
            } while (bVarH != null);
        }
        Runnable runnableN = N();
        if (runnableN == null) {
            return q();
        }
        runnableN.run();
        return 0L;
    }

    public void P(Runnable task) {
        if (Q(task)) {
            K();
        } else {
            m0.f81471f.P(task);
        }
    }

    protected boolean T() {
        if (!D()) {
            return false;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.d()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.p) {
                return ((kotlinx.coroutines.internal.p) obj).g();
            }
            if (obj != d1.f81317b) {
                return false;
            }
        }
        return true;
    }

    protected final void V() {
        this._queue = null;
        this._delayed = null;
    }

    public final void W(long now, b delayedTask) {
        int iX = X(now, delayedTask);
        if (iX == 0) {
            if (a0(delayedTask)) {
                K();
            }
        } else if (iX == 1) {
            J(now, delayedTask);
        } else if (iX != 2) {
            throw new IllegalStateException("unexpected result".toString());
        }
    }

    @Override // kotlinx.coroutines.q0
    public void c(long timeMillis, p<? super pf0.j> continuation) {
        long jC = d1.c(timeMillis);
        if (jC < 4611686018427387903L) {
            kotlinx.coroutines.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, continuation);
            s.a(continuation, aVar);
            W(jNanoTime, aVar);
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext context, Runnable block) {
        P(block);
    }

    @Override // kotlinx.coroutines.z0
    protected long q() {
        if (super.q() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!(obj instanceof kotlinx.coroutines.internal.p)) {
                if (obj == d1.f81317b) {
                    return LocationRequestCompat.PASSIVE_INTERVAL;
                }
                return 0L;
            }
            if (!((kotlinx.coroutines.internal.p) obj).g()) {
                return 0L;
            }
        }
        c cVar = (c) this._delayed;
        b bVarE = cVar == null ? null : cVar.e();
        if (bVarE == null) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        long j11 = bVarE.nanoTime;
        kotlinx.coroutines.c.a();
        return eg0.g.c(j11 - System.nanoTime(), 0L);
    }

    @Override // kotlinx.coroutines.z0
    public void shutdown() {
        l2.f81468a.c();
        Z(true);
        M();
        while (E() <= 0) {
        }
        U();
    }
}
