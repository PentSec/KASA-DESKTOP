package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0014J\r\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/h;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/a;", "", DefaultStatesBean.KEY_STATE, "Lpf0/j;", "H", "L0", "()Ljava/lang/Object;", "Ljava/lang/Thread;", "c", "Ljava/lang/Thread;", "blockedThread", "Lkotlinx/coroutines/z0;", "d", "Lkotlinx/coroutines/z0;", "eventLoop", "", "i0", "()Z", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/z0;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
final class h<T> extends a<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z0 eventLoop;

    public h(CoroutineContext coroutineContext, Thread thread, z0 z0Var) {
        super(coroutineContext, true, true);
        this.blockedThread = thread;
        this.eventLoop = z0Var;
    }

    @Override // kotlinx.coroutines.JobSupport
    protected void H(Object obj) {
        if (kotlin.jvm.internal.j.c(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        c.a();
        LockSupport.unpark(thread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T L0() throws Throwable {
        c.a();
        try {
            z0 z0Var = this.eventLoop;
            if (z0Var != null) {
                z0.z(z0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    z0 z0Var2 = this.eventLoop;
                    long jE = z0Var2 == null ? LocationRequestCompat.PASSIVE_INTERVAL : z0Var2.E();
                    if (isCompleted()) {
                        z0 z0Var3 = this.eventLoop;
                        if (z0Var3 != null) {
                            z0.m(z0Var3, false, 1, null);
                        }
                        c.a();
                        T t11 = (T) v1.h(d0());
                        a0 a0Var = t11 instanceof a0 ? (a0) t11 : null;
                        if (a0Var == null) {
                            return t11;
                        }
                        throw a0Var.cause;
                    }
                    c.a();
                    LockSupport.parkNanos(this, jE);
                } catch (Throwable th2) {
                    z0 z0Var4 = this.eventLoop;
                    if (z0Var4 != null) {
                        z0.m(z0Var4, false, 1, null);
                    }
                    throw th2;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            K(interruptedException);
            throw interruptedException;
        } catch (Throwable th3) {
            c.a();
            throw th3;
        }
    }

    @Override // kotlinx.coroutines.JobSupport
    protected boolean i0() {
        return true;
    }
}
