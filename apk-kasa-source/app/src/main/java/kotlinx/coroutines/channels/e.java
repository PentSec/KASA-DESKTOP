package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: ChannelCoroutine.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004B-\u0012\u0006\u0010%\u001a\u00020$\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010&\u001a\u00020\u0007\u0012\u0006\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0001J\u001f\u0010\u000b\u001a\u00020\u00032\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00030\tH\u0097\u0001J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096\u0003J\"\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096Aø\u0001\u0000ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0096\u0001ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R \u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\u00078\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Lkotlinx/coroutines/channels/e;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/a;", "Lpf0/j;", "Lkotlinx/coroutines/channels/d;", "", "cause", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lkotlin/Function1;", "handler", "v", "Lkotlinx/coroutines/channels/f;", "iterator", "Lkotlinx/coroutines/channels/h;", "n", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "element", "B", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "h", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "b", "M", "c", "Lkotlinx/coroutines/channels/d;", "L0", "()Lkotlinx/coroutines/channels/d;", "_channel", "o", "()Z", "isClosedForSend", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "initParentJob", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/channels/d;ZZ)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class e<E> extends kotlinx.coroutines.a<pf0.j> implements d<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final d<E> _channel;

    public e(CoroutineContext coroutineContext, d<E> dVar, boolean z11, boolean z12) {
        super(coroutineContext, z11, z12);
        this._channel = dVar;
    }

    @Override // kotlinx.coroutines.channels.u
    public boolean A(Throwable cause) {
        return this._channel.A(cause);
    }

    @Override // kotlinx.coroutines.channels.u
    public Object B(E e11, kotlin.coroutines.c<? super pf0.j> cVar) {
        return this._channel.B(e11, cVar);
    }

    protected final d<E> L0() {
        return this._channel;
    }

    @Override // kotlinx.coroutines.JobSupport
    public void M(Throwable th2) {
        CancellationException cancellationExceptionA0 = JobSupport.A0(this, th2, null, 1, null);
        this._channel.b(cancellationExceptionA0);
        K(cancellationExceptionA0);
    }

    @Override // kotlinx.coroutines.JobSupport, kotlinx.coroutines.o1
    public final void b(CancellationException cancellationException) {
        if (h0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(P(), null, this);
        }
        M(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.u
    public Object h(E element) {
        return this._channel.h(element);
    }

    @Override // kotlinx.coroutines.channels.q
    public f<E> iterator() {
        return this._channel.iterator();
    }

    @Override // kotlinx.coroutines.channels.q
    public Object l() {
        return this._channel.l();
    }

    @Override // kotlinx.coroutines.channels.q
    public Object n(kotlin.coroutines.c<? super h<? extends E>> cVar) {
        Object objN = this._channel.n(cVar);
        kotlin.coroutines.intrinsics.b.d();
        return objN;
    }

    @Override // kotlinx.coroutines.channels.u
    public boolean o() {
        return this._channel.o();
    }

    @Override // kotlinx.coroutines.channels.u
    public void v(yf0.l<? super Throwable, pf0.j> lVar) {
        this._channel.v(lVar);
    }
}
