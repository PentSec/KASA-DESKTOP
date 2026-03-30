package io.netty.channel;

import io.netty.util.concurrent.PromiseNotifier;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelPromiseNotifier extends PromiseNotifier<Void, ChannelFuture> implements ChannelFutureListener {
    public ChannelPromiseNotifier(ChannelPromise... channelPromiseArr) {
        super(channelPromiseArr);
    }

    public ChannelPromiseNotifier(boolean z11, ChannelPromise... channelPromiseArr) {
        super(z11, channelPromiseArr);
    }
}
