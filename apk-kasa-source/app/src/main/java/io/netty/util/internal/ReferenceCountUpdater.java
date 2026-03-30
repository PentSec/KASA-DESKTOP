package io.netty.util.internal;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCounted;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ReferenceCountUpdater<T extends ReferenceCounted> {
    protected ReferenceCountUpdater() {
    }

    public static long getUnsafeOffset(Class<? extends ReferenceCounted> cls, String str) {
        try {
            if (PlatformDependent.hasUnsafe()) {
                return PlatformDependent.objectFieldOffset(cls.getDeclaredField(str));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private boolean nonFinalRelease0(T t11, int i11, int i12, int i13) {
        if (i11 >= i13 || !updater().compareAndSet(t11, i12, i12 - (i11 << 1))) {
            return retryRelease0(t11, i11);
        }
        return false;
    }

    private int nonVolatileRawCnt(T t11) {
        long jUnsafeOffset = unsafeOffset();
        return jUnsafeOffset != -1 ? PlatformDependent.getInt(t11, jUnsafeOffset) : updater().get(t11);
    }

    private static int realRefCnt(int i11) {
        if (i11 == 2 || i11 == 4 || (i11 & 1) == 0) {
            return i11 >>> 1;
        }
        return 0;
    }

    private T retain0(T t11, int i11, int i12) {
        int andAdd = updater().getAndAdd(t11, i12);
        if (andAdd != 2 && andAdd != 4 && (andAdd & 1) != 0) {
            throw new IllegalReferenceCountException(0, i11);
        }
        if ((andAdd > 0 || andAdd + i12 < 0) && (andAdd < 0 || andAdd + i12 >= andAdd)) {
            return t11;
        }
        updater().getAndAdd(t11, -i12);
        throw new IllegalReferenceCountException(realRefCnt(andAdd), i11);
    }

    private boolean retryRelease0(T t11, int i11) {
        while (true) {
            int i12 = updater().get(t11);
            int liveRealRefCnt = toLiveRealRefCnt(i12, i11);
            if (i11 == liveRealRefCnt) {
                if (tryFinalRelease0(t11, i12)) {
                    return true;
                }
            } else {
                if (i11 >= liveRealRefCnt) {
                    throw new IllegalReferenceCountException(liveRealRefCnt, -i11);
                }
                if (updater().compareAndSet(t11, i12, i12 - (i11 << 1))) {
                    return false;
                }
            }
            Thread.yield();
        }
    }

    private static int toLiveRealRefCnt(int i11, int i12) {
        if (i11 == 2 || i11 == 4 || (i11 & 1) == 0) {
            return i11 >>> 1;
        }
        throw new IllegalReferenceCountException(0, -i12);
    }

    private boolean tryFinalRelease0(T t11, int i11) {
        return updater().compareAndSet(t11, i11, 1);
    }

    public final int initialValue() {
        return 2;
    }

    public final boolean isLiveNonVolatile(T t11) {
        long jUnsafeOffset = unsafeOffset();
        int i11 = jUnsafeOffset != -1 ? PlatformDependent.getInt(t11, jUnsafeOffset) : updater().get(t11);
        return i11 == 2 || i11 == 4 || i11 == 6 || i11 == 8 || (i11 & 1) == 0;
    }

    public final int refCnt(T t11) {
        return realRefCnt(updater().get(t11));
    }

    public final boolean release(T t11) {
        int iNonVolatileRawCnt = nonVolatileRawCnt(t11);
        return iNonVolatileRawCnt == 2 ? tryFinalRelease0(t11, 2) || retryRelease0(t11, 1) : nonFinalRelease0(t11, 1, iNonVolatileRawCnt, toLiveRealRefCnt(iNonVolatileRawCnt, 1));
    }

    public final void resetRefCnt(T t11) {
        updater().set(t11, initialValue());
    }

    public final T retain(T t11) {
        return (T) retain0(t11, 1, 2);
    }

    public final void setRefCnt(T t11, int i11) {
        updater().set(t11, i11 > 0 ? i11 << 1 : 1);
    }

    protected abstract long unsafeOffset();

    protected abstract AtomicIntegerFieldUpdater<T> updater();

    public final T retain(T t11, int i11) {
        return (T) retain0(t11, i11, ObjectUtil.checkPositive(i11, "increment") << 1);
    }

    public final boolean release(T t11, int i11) {
        int iNonVolatileRawCnt = nonVolatileRawCnt(t11);
        int liveRealRefCnt = toLiveRealRefCnt(iNonVolatileRawCnt, ObjectUtil.checkPositive(i11, "decrement"));
        if (i11 == liveRealRefCnt) {
            return tryFinalRelease0(t11, iNonVolatileRawCnt) || retryRelease0(t11, i11);
        }
        return nonFinalRelease0(t11, i11, iNonVolatileRawCnt, liveRealRefCnt);
    }
}
