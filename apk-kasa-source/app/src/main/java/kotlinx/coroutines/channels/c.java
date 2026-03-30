package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.devices.lock.AbstractLock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.y;

/* JADX INFO: compiled from: ArrayChannel.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B9\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020!\u0012 \u0010?\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010=j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`>¢\u0006\u0004\b@\u0010AJ\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0018\u0010(\u001a\u00060$j\u0002`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001aR\u0014\u00101\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00105\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b4\u00100R\u0014\u00107\u001a\u00020\u00198DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b6\u00100R\u0014\u00109\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00100R\u0014\u0010<\u001a\u00020:8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b&\u0010;¨\u0006B"}, d2 = {"Lkotlinx/coroutines/channels/c;", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/AbstractChannel;", "", "currentSize", "Lkotlinx/coroutines/internal/y;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(I)Lkotlinx/coroutines/internal/y;", "element", "Lpf0/j;", ExifInterface.GPS_DIRECTION_TRUE, "(ILjava/lang/Object;)V", "U", "(I)V", "", "w", "(Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/t;", "send", "e", "(Lkotlinx/coroutines/channels/t;)Ljava/lang/Object;", "Q", "()Ljava/lang/Object;", "Lkotlinx/coroutines/channels/p;", "receive", "", "I", "(Lkotlinx/coroutines/channels/p;)Z", "wasClosed", "M", "(Z)V", "d", "capacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "Ljava/util/concurrent/locks/ReentrantLock;", "Lkotlinx/coroutines/internal/ReentrantLock;", "f", "Ljava/util/concurrent/locks/ReentrantLock;", AbstractLock.MODULE, "", "g", "[Ljava/lang/Object;", "buffer", "i", "head", "J", "()Z", "isBufferAlwaysEmpty", "K", "isBufferEmpty", "s", "isBufferAlwaysFull", "t", "isBufferFull", "L", "isClosedForReceive", "", "()Ljava/lang/String;", "bufferDebugString", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;Lyf0/l;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0})
public class c<E> extends AbstractChannel<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int capacity;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final BufferOverflow onBufferOverflow;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ReentrantLock lock;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int head;
    private volatile /* synthetic */ int size;

    /* JADX INFO: compiled from: ArrayChannel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f81300a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            f81300a = iArr;
        }
    }

    public c(int i11, BufferOverflow bufferOverflow, yf0.l<? super E, pf0.j> lVar) {
        super(lVar);
        this.capacity = i11;
        this.onBufferOverflow = bufferOverflow;
        if (!(i11 >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i11 + " was specified").toString());
        }
        this.lock = new ReentrantLock();
        Object[] objArr = new Object[Math.min(i11, 8)];
        kotlin.collections.l.i(objArr, kotlinx.coroutines.channels.a.f81283a, 0, 0, 6, null);
        this.buffer = objArr;
        this.size = 0;
    }

    private final void T(int currentSize, E element) {
        if (currentSize < this.capacity) {
            U(currentSize);
            Object[] objArr = this.buffer;
            objArr[(this.head + currentSize) % objArr.length] = element;
        } else {
            Object[] objArr2 = this.buffer;
            int i11 = this.head;
            objArr2[i11 % objArr2.length] = null;
            objArr2[(currentSize + i11) % objArr2.length] = element;
            this.head = (i11 + 1) % objArr2.length;
        }
    }

    private final void U(int currentSize) {
        Object[] objArr = this.buffer;
        if (currentSize >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.capacity);
            Object[] objArr2 = new Object[iMin];
            for (int i11 = 0; i11 < currentSize; i11++) {
                Object[] objArr3 = this.buffer;
                objArr2[i11] = objArr3[(this.head + i11) % objArr3.length];
            }
            kotlin.collections.l.h(objArr2, kotlinx.coroutines.channels.a.f81283a, currentSize, iMin);
            this.buffer = objArr2;
            this.head = 0;
        }
    }

    private final y V(int currentSize) {
        if (currentSize < this.capacity) {
            this.size = currentSize + 1;
            return null;
        }
        int i11 = a.f81300a[this.onBufferOverflow.ordinal()];
        if (i11 == 1) {
            return kotlinx.coroutines.channels.a.f81285c;
        }
        if (i11 == 2) {
            return kotlinx.coroutines.channels.a.f81284b;
        }
        if (i11 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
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
        return this.size == 0;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    public boolean L() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return super.L();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void M(boolean wasClosed) {
        yf0.l<E, pf0.j> lVar = this.onUndeliveredElement;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i11 = this.size;
            UndeliveredElementException undeliveredElementExceptionC = null;
            int i12 = 0;
            while (i12 < i11) {
                i12++;
                Object obj = this.buffer[this.head];
                if (lVar != null && obj != kotlinx.coroutines.channels.a.f81283a) {
                    undeliveredElementExceptionC = OnUndeliveredElementKt.c(lVar, obj, undeliveredElementExceptionC);
                }
                Object[] objArr = this.buffer;
                int i13 = this.head;
                objArr[i13] = kotlinx.coroutines.channels.a.f81283a;
                this.head = (i13 + 1) % objArr.length;
            }
            this.size = 0;
            pf0.j jVar = pf0.j.f86523a;
            reentrantLock.unlock();
            super.M(wasClosed);
            if (undeliveredElementExceptionC != null) {
                throw undeliveredElementExceptionC;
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
            int i11 = this.size;
            if (i11 == 0) {
                Object objI = i();
                if (objI == null) {
                    objI = kotlinx.coroutines.channels.a.f81286d;
                }
                return objI;
            }
            Object[] objArr = this.buffer;
            int i12 = this.head;
            Object obj = objArr[i12];
            t tVar = null;
            objArr[i12] = null;
            this.size = i11 - 1;
            Object element = kotlinx.coroutines.channels.a.f81286d;
            boolean z11 = false;
            if (i11 == this.capacity) {
                t tVar2 = null;
                while (true) {
                    t tVarD = D();
                    if (tVarD == null) {
                        tVar = tVar2;
                        break;
                    }
                    if (tVarD.A(null) != null) {
                        element = tVarD.getElement();
                        z11 = true;
                        tVar = tVarD;
                        break;
                    }
                    tVarD.B();
                    tVar2 = tVarD;
                }
            }
            if (element != kotlinx.coroutines.channels.a.f81286d && !(element instanceof k)) {
                this.size = i11;
                Object[] objArr2 = this.buffer;
                objArr2[(this.head + i11) % objArr2.length] = element;
            }
            this.head = (this.head + 1) % this.buffer.length;
            pf0.j jVar = pf0.j.f86523a;
            if (z11) {
                kotlin.jvm.internal.j.e(tVar);
                tVar.x();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.b
    protected Object e(t send) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return super.e(send);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.b
    protected String f() {
        return "(buffer:capacity=" + this.capacity + ",size=" + this.size + ')';
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.b
    protected final boolean t() {
        return this.size == this.capacity && this.onBufferOverflow == BufferOverflow.SUSPEND;
    }

    @Override // kotlinx.coroutines.channels.b
    protected Object w(E element) {
        r<E> rVarC;
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i11 = this.size;
            k<?> kVarI = i();
            if (kVarI != null) {
                return kVarI;
            }
            y yVarV = V(i11);
            if (yVarV != null) {
                return yVarV;
            }
            if (i11 == 0) {
                do {
                    rVarC = C();
                    if (rVarC != null) {
                        if (rVarC instanceof k) {
                            this.size = i11;
                            return rVarC;
                        }
                    }
                } while (rVarC.e(element, null) == null);
                this.size = i11;
                pf0.j jVar = pf0.j.f86523a;
                reentrantLock.unlock();
                rVarC.d(element);
                return rVarC.a();
            }
            T(i11, element);
            return kotlinx.coroutines.channels.a.f81284b;
        } finally {
            reentrantLock.unlock();
        }
    }
}
