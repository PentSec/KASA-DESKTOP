package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes7.dex */
final class AtomicQueueUtil {
    AtomicQueueUtil() {
    }

    static AtomicLongArray allocateLongArray(int i11) {
        return new AtomicLongArray(i11);
    }

    static <E> AtomicReferenceArray<E> allocateRefArray(int i11) {
        return new AtomicReferenceArray<>(i11);
    }

    static int calcCircularLongElementOffset(long j11, int i11) {
        return (int) (j11 & ((long) i11));
    }

    static int calcCircularRefElementOffset(long j11, long j12) {
        return (int) (j11 & j12);
    }

    static int calcLongElementOffset(long j11) {
        return (int) j11;
    }

    static int calcRefElementOffset(long j11) {
        return (int) j11;
    }

    static int length(AtomicReferenceArray<?> atomicReferenceArray) {
        return atomicReferenceArray.length();
    }

    static long lpLongElement(AtomicLongArray atomicLongArray, int i11) {
        return atomicLongArray.get(i11);
    }

    static <E> E lpRefElement(AtomicReferenceArray<E> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    static long lvLongElement(AtomicLongArray atomicLongArray, int i11) {
        return atomicLongArray.get(i11);
    }

    static <E> E lvRefElement(AtomicReferenceArray<E> atomicReferenceArray, int i11) {
        return atomicReferenceArray.get(i11);
    }

    static int modifiedCalcCircularRefElementOffset(long j11, long j12) {
        return ((int) (j11 & j12)) >> 1;
    }

    static int nextArrayOffset(AtomicReferenceArray<?> atomicReferenceArray) {
        return length(atomicReferenceArray) - 1;
    }

    static void soLongElement(AtomicLongArray atomicLongArray, int i11, long j11) {
        atomicLongArray.lazySet(i11, j11);
    }

    static void soRefElement(AtomicReferenceArray atomicReferenceArray, int i11, Object obj) {
        atomicReferenceArray.lazySet(i11, obj);
    }

    static void spLongElement(AtomicLongArray atomicLongArray, int i11, long j11) {
        atomicLongArray.lazySet(i11, j11);
    }

    static <E> void spRefElement(AtomicReferenceArray<E> atomicReferenceArray, int i11, E e11) {
        atomicReferenceArray.lazySet(i11, e11);
    }

    static <E> void svRefElement(AtomicReferenceArray<E> atomicReferenceArray, int i11, E e11) {
        atomicReferenceArray.set(i11, e11);
    }
}
