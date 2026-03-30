package io.netty.channel;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelMetadata {
    private final int defaultMaxMessagesPerRead;
    private final boolean hasDisconnect;

    public ChannelMetadata(boolean z11) {
        this(z11, 1);
    }

    public int defaultMaxMessagesPerRead() {
        return this.defaultMaxMessagesPerRead;
    }

    public boolean hasDisconnect() {
        return this.hasDisconnect;
    }

    public ChannelMetadata(boolean z11, int i11) {
        ObjectUtil.checkPositive(i11, "defaultMaxMessagesPerRead");
        this.hasDisconnect = z11;
        this.defaultMaxMessagesPerRead = i11;
    }
}
