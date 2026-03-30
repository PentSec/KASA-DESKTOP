package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.y;

/* JADX INFO: compiled from: ConflatedChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012 \u0010(\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f\u0018\u00010&j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`'¢\u0006\u0004\b)\u0010*J\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0014J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014J\u0016\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0014R\u0018\u0010\u0015\u001a\u00060\u0011j\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001aR\u0014\u0010!\u001a\u00020\n8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001aR\u0014\u0010%\u001a\u00020\"8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006+"}, d2 = {"Lkotlinx/coroutines/channels/l;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/AbstractChannel;", "", "element", "Lkotlinx/coroutines/internal/UndeliveredElementException;", ExifInterface.GPS_DIRECTION_TRUE, "w", "(Ljava/lang/Object;)Ljava/lang/Object;", "Q", "", "wasClosed", "Lpf0/j;", "M", "Lkotlinx/coroutines/channels/p;", "receive", "I", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "d", "Ljava/util/concurrent/locks/ReentrantLock;", AbstractLock.MODULE, "e", "Ljava/lang/Object;", "value", "J", "()Z", "isBufferAlwaysEmpty", "K", "isBufferEmpty", "s", "isBufferAlwaysFull", "t", "isBufferFull", "", "f", "()Ljava/lang/String;", "bufferDebugString", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class l<E> extends AbstractChannel<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ReentrantLock lock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Object value;

    public l(yf0.l<? super E, pf0.j> lVar) {
        super(lVar);
        this.lock = new ReentrantLock();
        this.value = a.f81283a;
    }

    private final UndeliveredElementException T(Object element) {
        yf0.l<E, pf0.j> lVar;
        Object obj = this.value;
        UndeliveredElementException undeliveredElementExceptionD = null;
        if (obj != a.f81283a && (lVar = this.onUndeliveredElement) != null) {
            undeliveredElementExceptionD = OnUndeliveredElementKt.d(lVar, obj, null, 2, null);
        }
        this.value = element;
        return undeliveredElementExceptionD;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected boolean I(p<? super E> receive) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return super.I(receive);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean J() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean K() {
        return this.value == a.f81283a;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void M(boolean z11) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            UndeliveredElementException undeliveredElementExceptionT = T(a.f81283a);
            pf0.j jVar = pf0.j.f86523a;
            reentrantLock.unlock();
            super.M(z11);
            if (undeliveredElementExceptionT != null) {
                throw undeliveredElementExceptionT;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected Object Q() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object obj = this.value;
            y yVar = a.f81283a;
            if (obj != yVar) {
                this.value = yVar;
                pf0.j jVar = pf0.j.f86523a;
                return obj;
            }
            Object objI = i();
            if (objI == null) {
                objI = a.f81286d;
            }
            return objI;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.b
    protected String f() {
        return "(value=" + this.value + ')';
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean t() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.b
    protected Object w(E element) {
        r<E> rVarC;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            k<?> kVarI = i();
            if (kVarI != null) {
                return kVarI;
            }
            if (this.value == a.f81283a) {
                do {
                    rVarC = C();
                    if (rVarC != null) {
                        if (rVarC instanceof k) {
                            return rVarC;
                        }
                    }
                } while (rVarC.e(element, null) == null);
                pf0.j jVar = pf0.j.f86523a;
                reentrantLock.unlock();
                rVarC.d(element);
                return rVarC.a();
            }
            UndeliveredElementException undeliveredElementExceptionT = T(element);
            if (undeliveredElementExceptionT == null) {
                return a.f81284b;
            }
            throw undeliveredElementExceptionT;
        } finally {
            reentrantLock.unlock();
        }
    }
}
