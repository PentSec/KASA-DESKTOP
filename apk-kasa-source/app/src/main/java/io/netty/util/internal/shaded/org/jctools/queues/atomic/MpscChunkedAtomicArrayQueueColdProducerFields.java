package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;

/* JADX INFO: compiled from: MpscChunkedAtomicArrayQueue.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class MpscChunkedAtomicArrayQueueColdProducerFields<E> extends BaseMpscLinkedAtomicArrayQueue<E> {
    protected final long maxQueueCapacity;

    MpscChunkedAtomicArrayQueueColdProducerFields(int i11, int i12) {
        super(i11);
        RangeUtil.checkGreaterThanOrEqual(i12, 4, "maxCapacity");
        RangeUtil.checkLessThan(Pow2.roundToPowerOfTwo(i11), Pow2.roundToPowerOfTwo(i12), "initialCapacity");
        this.maxQueueCapacity = ((long) Pow2.roundToPowerOfTwo(i12)) << 1;
    }
}
