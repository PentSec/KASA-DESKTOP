package io.netty.util.concurrent;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class DefaultFutureListeners {
    private GenericFutureListener<? extends Future<?>>[] listeners;
    private int progressiveSize;
    private int size = 2;

    DefaultFutureListeners(GenericFutureListener<? extends Future<?>> genericFutureListener, GenericFutureListener<? extends Future<?>> genericFutureListener2) {
        this.listeners = new GenericFutureListener[]{genericFutureListener, genericFutureListener2};
        if (genericFutureListener instanceof GenericProgressiveFutureListener) {
            this.progressiveSize++;
        }
        if (genericFutureListener2 instanceof GenericProgressiveFutureListener) {
            this.progressiveSize++;
        }
    }

    public void add(GenericFutureListener<? extends Future<?>> genericFutureListener) {
        GenericFutureListener<? extends Future<?>>[] genericFutureListenerArr = this.listeners;
        int i11 = this.size;
        if (i11 == genericFutureListenerArr.length) {
            genericFutureListenerArr = (GenericFutureListener[]) Arrays.copyOf(genericFutureListenerArr, i11 << 1);
            this.listeners = genericFutureListenerArr;
        }
        genericFutureListenerArr[i11] = genericFutureListener;
        this.size = i11 + 1;
        if (genericFutureListener instanceof GenericProgressiveFutureListener) {
            this.progressiveSize++;
        }
    }

    public GenericFutureListener<? extends Future<?>>[] listeners() {
        return this.listeners;
    }

    public int progressiveSize() {
        return this.progressiveSize;
    }

    public void remove(GenericFutureListener<? extends Future<?>> genericFutureListener) {
        GenericFutureListener<? extends Future<?>>[] genericFutureListenerArr = this.listeners;
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (genericFutureListenerArr[i12] == genericFutureListener) {
                int i13 = (i11 - i12) - 1;
                if (i13 > 0) {
                    System.arraycopy(genericFutureListenerArr, i12 + 1, genericFutureListenerArr, i12, i13);
                }
                int i14 = i11 - 1;
                genericFutureListenerArr[i14] = null;
                this.size = i14;
                if (genericFutureListener instanceof GenericProgressiveFutureListener) {
                    this.progressiveSize--;
                    return;
                }
                return;
            }
        }
    }

    public int size() {
        return this.size;
    }
}
