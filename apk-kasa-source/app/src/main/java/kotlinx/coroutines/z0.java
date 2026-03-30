package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0006\u0010\u0007\u001a\u00020\u0002J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tJ\u0010\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001c\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010$\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010!¨\u0006'"}, d2 = {"Lkotlinx/coroutines/z0;", "Lkotlinx/coroutines/CoroutineDispatcher;", "", "unconfined", "", "n", ExifInterface.LONGITUDE_EAST, "G", "H", "Lkotlinx/coroutines/t0;", "task", "Lpf0/j;", "o", "s", "l", "", "parallelism", "limitedParallelism", EnumTRVState.TRV_SHUTDOWN, "a", "J", "useCount", "b", "Z", "shared", "Lkotlinx/coroutines/internal/a;", "c", "Lkotlinx/coroutines/internal/a;", "unconfinedQueue", "q", "()J", "nextTime", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "isUnconfinedLoopActive", "D", "isUnconfinedQueueEmpty", "<init>", "()V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public abstract class z0 extends CoroutineDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long useCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean shared;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private kotlinx.coroutines.internal.a<t0<?>> unconfinedQueue;

    public static /* synthetic */ void m(z0 z0Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        z0Var.l(z11);
    }

    private final long n(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    public static /* synthetic */ void z(z0 z0Var, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        z0Var.s(z11);
    }

    public final boolean A() {
        return this.useCount >= n(true);
    }

    public final boolean D() {
        kotlinx.coroutines.internal.a<t0<?>> aVar = this.unconfinedQueue;
        if (aVar == null) {
            return true;
        }
        return aVar.c();
    }

    public long E() {
        if (G()) {
            return 0L;
        }
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    public final boolean G() {
        t0<?> t0VarD;
        kotlinx.coroutines.internal.a<t0<?>> aVar = this.unconfinedQueue;
        if (aVar == null || (t0VarD = aVar.d()) == null) {
            return false;
        }
        t0VarD.run();
        return true;
    }

    public boolean H() {
        return false;
    }

    public final void l(boolean z11) {
        long jN = this.useCount - n(z11);
        this.useCount = jN;
        if (jN <= 0 && this.shared) {
            shutdown();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final CoroutineDispatcher limitedParallelism(int parallelism) {
        kotlinx.coroutines.internal.l.a(parallelism);
        return this;
    }

    public final void o(t0<?> t0Var) {
        kotlinx.coroutines.internal.a<t0<?>> aVar = this.unconfinedQueue;
        if (aVar == null) {
            aVar = new kotlinx.coroutines.internal.a<>();
            this.unconfinedQueue = aVar;
        }
        aVar.a(t0Var);
    }

    protected long q() {
        kotlinx.coroutines.internal.a<t0<?>> aVar = this.unconfinedQueue;
        if (aVar == null || aVar.c()) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return 0L;
    }

    public final void s(boolean z11) {
        this.useCount += n(z11);
        if (z11) {
            return;
        }
        this.shared = true;
    }

    public void shutdown() {
    }
}
