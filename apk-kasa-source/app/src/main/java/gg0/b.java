package gg0;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.util.concurrent.l;
import com.google.common.util.concurrent.s;
import com.google.common.util.concurrent.t;
import com.tplinkra.iot.authentication.AbstractAuthentication;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.o1;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b+\u0010,J\u0019\u0010\u0005\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\r\u001a\u00020\u0007H\u0016J\u000f\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u0014J\u001c\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0017\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u001fH\u0016R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R8\u0010'\u001a&\u0012\f\u0012\n %*\u0004\u0018\u00010\u00030\u0003 %*\u0012\u0012\f\u0012\n %*\u0004\u0018\u00010\u00030\u0003\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010&R\u0016\u0010*\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lgg0/b;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/common/util/concurrent/l;", "", "result", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "a", "(Ljava/lang/Object;)Z", "", "t", "b", "isCancelled", "get", "()Ljava/lang/Object;", "", RtspHeaders.Values.TIMEOUT, "Ljava/util/concurrent/TimeUnit;", "unit", "(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Ljava/util/concurrent/Executor;", "executor", "Lpf0/j;", "addListener", "isDone", "mayInterruptIfRunning", AbstractAuthentication.cancel, "", "toString", "Lkotlinx/coroutines/o1;", "Lkotlinx/coroutines/o1;", "jobToCancel", "Lcom/google/common/util/concurrent/s;", "kotlin.jvm.PlatformType", "Lcom/google/common/util/concurrent/s;", "auxFuture", "c", "Z", "auxFutureIsFailed", "<init>", "(Lkotlinx/coroutines/o1;)V", "kotlinx-coroutines-guava"}, k = 1, mv = {1, 6, 0})
final class b<T> implements l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o1 jobToCancel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s<Object> auxFuture = s.H();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean auxFutureIsFailed;

    public b(o1 o1Var) {
        this.jobToCancel = o1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final T d(Object result) throws Throwable {
        if (result instanceof a) {
            throw new CancellationException().initCause(((a) result).exception);
        }
        return result;
    }

    public final boolean a(T result) {
        return this.auxFuture.D(result);
    }

    @Override // com.google.common.util.concurrent.l
    public void addListener(Runnable runnable, Executor executor) {
        this.auxFuture.addListener(runnable, executor);
    }

    public final boolean b(Throwable t11) {
        if (t11 instanceof CancellationException) {
            return this.auxFuture.D(new a((CancellationException) t11));
        }
        boolean zE = this.auxFuture.E(t11);
        if (!zE) {
            return zE;
        }
        this.auxFutureIsFailed = true;
        return zE;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        if (!this.auxFuture.cancel(mayInterruptIfRunning)) {
            return false;
        }
        o1.a.a(this.jobToCancel, null, 1, null);
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() {
        return d(this.auxFuture.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        boolean z11;
        if (this.auxFuture.isCancelled()) {
            return true;
        }
        if (isDone() && !this.auxFutureIsFailed) {
            try {
                z11 = t.a(this.auxFuture) instanceof a;
            } catch (CancellationException unused) {
                z11 = true;
            } catch (ExecutionException unused2) {
                this.auxFutureIsFailed = true;
                z11 = false;
            }
            if (z11) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.auxFuture.isDone();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isDone()) {
            try {
                Object objA = t.a(this.auxFuture);
                if (objA instanceof a) {
                    sb2.append("CANCELLED, cause=[" + ((a) objA).exception + ']');
                } else {
                    sb2.append("SUCCESS, result=[" + objA + ']');
                }
            } catch (CancellationException unused) {
                sb2.append("CANCELLED");
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[" + e11.getCause() + ']');
            } catch (Throwable th2) {
                sb2.append("UNKNOWN, cause=[" + th2.getClass() + " thrown from get()]");
            }
        } else {
            sb2.append("PENDING, delegate=[" + this.auxFuture + ']');
        }
        sb2.append(']');
        String string = sb2.toString();
        j.g(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // java.util.concurrent.Future
    public T get(long timeout, TimeUnit unit) {
        return d(this.auxFuture.get(timeout, unit));
    }
}
