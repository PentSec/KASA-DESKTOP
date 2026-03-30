package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;

/* JADX INFO: loaded from: classes7.dex */
public interface ChannelPoolMap<K, P extends ChannelPool> {
    boolean contains(K k11);

    P get(K k11);
}
