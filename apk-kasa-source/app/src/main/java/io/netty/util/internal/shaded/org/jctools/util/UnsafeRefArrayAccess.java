package io.netty.util.internal.shaded.org.jctools.util;

/* JADX INFO: loaded from: classes7.dex */
public final class UnsafeRefArrayAccess {
    public static final long REF_ARRAY_BASE;
    public static final int REF_ELEMENT_SHIFT;

    static {
        int iArrayIndexScale = UnsafeAccess.UNSAFE.arrayIndexScale(Object[].class);
        if (4 == iArrayIndexScale) {
            REF_ELEMENT_SHIFT = 2;
        } else {
            if (8 != iArrayIndexScale) {
                throw new IllegalStateException("Unknown pointer size: " + iArrayIndexScale);
            }
            REF_ELEMENT_SHIFT = 3;
        }
        REF_ARRAY_BASE = r0.arrayBaseOffset(Object[].class);
    }

    public static <E> E[] allocateRefArray(int i11) {
        return (E[]) new Object[i11];
    }

    public static long calcCircularRefElementOffset(long j11, long j12) {
        return REF_ARRAY_BASE + ((j11 & j12) << REF_ELEMENT_SHIFT);
    }

    public static long calcRefElementOffset(long j11) {
        return REF_ARRAY_BASE + (j11 << REF_ELEMENT_SHIFT);
    }

    public static <E> E lpRefElement(E[] eArr, long j11) {
        return (E) UnsafeAccess.UNSAFE.getObject(eArr, j11);
    }

    public static <E> E lvRefElement(E[] eArr, long j11) {
        return (E) UnsafeAccess.UNSAFE.getObjectVolatile(eArr, j11);
    }

    public static <E> void soRefElement(E[] eArr, long j11, E e11) {
        UnsafeAccess.UNSAFE.putOrderedObject(eArr, j11, e11);
    }

    public static <E> void spRefElement(E[] eArr, long j11, E e11) {
        UnsafeAccess.UNSAFE.putObject(eArr, j11, e11);
    }
}
