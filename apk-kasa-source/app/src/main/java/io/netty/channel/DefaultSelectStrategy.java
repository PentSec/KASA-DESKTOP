package io.netty.channel;

import io.netty.util.IntSupplier;

/* JADX INFO: loaded from: classes7.dex */
final class DefaultSelectStrategy implements SelectStrategy {
    static final SelectStrategy INSTANCE = new DefaultSelectStrategy();

    private DefaultSelectStrategy() {
    }

    @Override // io.netty.channel.SelectStrategy
    public int calculateStrategy(IntSupplier intSupplier, boolean z11) throws Exception {
        if (z11) {
            return intSupplier.get();
        }
        return -1;
    }
}
