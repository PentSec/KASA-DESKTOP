package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: loaded from: classes7.dex */
public class PromiseNotifier<V, F extends Future<V>> implements GenericFutureListener<F> {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) PromiseNotifier.class);
    private final boolean logNotifyFailure;
    private final Promise<? super V>[] promises;

    @SafeVarargs
    public PromiseNotifier(Promise<? super V>... promiseArr) {
        this(true, promiseArr);
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(F f11) throws Exception {
        InternalLogger internalLogger = this.logNotifyFailure ? logger : null;
        int i11 = 0;
        if (f11.isSuccess()) {
            Object obj = f11.get();
            Promise<? super V>[] promiseArr = this.promises;
            int length = promiseArr.length;
            while (i11 < length) {
                PromiseNotificationUtil.trySuccess(promiseArr[i11], obj, internalLogger);
                i11++;
            }
            return;
        }
        if (f11.isCancelled()) {
            Promise<? super V>[] promiseArr2 = this.promises;
            int length2 = promiseArr2.length;
            while (i11 < length2) {
                PromiseNotificationUtil.tryCancel(promiseArr2[i11], internalLogger);
                i11++;
            }
            return;
        }
        Throwable thCause = f11.cause();
        Promise<? super V>[] promiseArr3 = this.promises;
        int length3 = promiseArr3.length;
        while (i11 < length3) {
            PromiseNotificationUtil.tryFailure(promiseArr3[i11], thCause, internalLogger);
            i11++;
        }
    }

    @SafeVarargs
    public PromiseNotifier(boolean z11, Promise<? super V>... promiseArr) {
        ObjectUtil.checkNotNull(promiseArr, "promises");
        for (Promise<? super V> promise : promiseArr) {
            if (promise == null) {
                throw new IllegalArgumentException("promises contains null Promise");
            }
        }
        this.promises = (Promise[]) promiseArr.clone();
        this.logNotifyFailure = z11;
    }
}
