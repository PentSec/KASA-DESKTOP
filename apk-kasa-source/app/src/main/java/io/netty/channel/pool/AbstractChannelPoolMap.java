package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.GlobalEventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReadOnlyIterator;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractChannelPoolMap<K, P extends ChannelPool> implements ChannelPoolMap<K, P>, Iterable<Map.Entry<K, P>>, Closeable {
    private final ConcurrentMap<K, P> map = PlatformDependent.newConcurrentHashMap();

    private static Future<Void> poolCloseAsyncIfSupported(ChannelPool channelPool) {
        if (channelPool instanceof SimpleChannelPool) {
            return ((SimpleChannelPool) channelPool).closeAsync();
        }
        try {
            channelPool.close();
            return GlobalEventExecutor.INSTANCE.newSucceededFuture(null);
        } catch (Exception e11) {
            return GlobalEventExecutor.INSTANCE.newFailedFuture(e11);
        }
    }

    private Future<Boolean> removeAsyncIfSupported(K k11) {
        P pRemove = this.map.remove(ObjectUtil.checkNotNull(k11, "key"));
        if (pRemove == null) {
            return GlobalEventExecutor.INSTANCE.newSucceededFuture(Boolean.FALSE);
        }
        final Promise promiseNewPromise = GlobalEventExecutor.INSTANCE.newPromise();
        poolCloseAsyncIfSupported(pRemove).addListener(new GenericFutureListener<Future<? super Void>>() { // from class: io.netty.channel.pool.AbstractChannelPoolMap.1
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(Future<? super Void> future) throws Exception {
                if (future.isSuccess()) {
                    promiseNewPromise.setSuccess(Boolean.TRUE);
                } else {
                    promiseNewPromise.setFailure(future.cause());
                }
            }
        });
        return promiseNewPromise;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator<K> it = this.map.keySet().iterator();
        while (it.hasNext()) {
            removeAsyncIfSupported(it.next()).syncUninterruptibly();
        }
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final boolean contains(K k11) {
        return this.map.containsKey(ObjectUtil.checkNotNull(k11, "key"));
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final P get(K k11) {
        P p11 = this.map.get(ObjectUtil.checkNotNull(k11, "key"));
        if (p11 != null) {
            return p11;
        }
        P p12 = (P) newPool(k11);
        P pPutIfAbsent = this.map.putIfAbsent(k11, p12);
        if (pPutIfAbsent == null) {
            return p12;
        }
        poolCloseAsyncIfSupported(p12);
        return pPutIfAbsent;
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, P>> iterator() {
        return new ReadOnlyIterator(this.map.entrySet().iterator());
    }

    protected abstract P newPool(K k11);

    public final boolean remove(K k11) {
        P pRemove = this.map.remove(ObjectUtil.checkNotNull(k11, "key"));
        if (pRemove == null) {
            return false;
        }
        poolCloseAsyncIfSupported(pRemove);
        return true;
    }

    public final int size() {
        return this.map.size();
    }
}
