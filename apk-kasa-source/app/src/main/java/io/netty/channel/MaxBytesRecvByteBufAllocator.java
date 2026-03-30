package io.netty.channel;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface MaxBytesRecvByteBufAllocator extends RecvByteBufAllocator {
    int maxBytesPerIndividualRead();

    MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i11);

    int maxBytesPerRead();

    MaxBytesRecvByteBufAllocator maxBytesPerRead(int i11);

    MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i11, int i12);

    Map.Entry<Integer, Integer> maxBytesPerReadPair();
}
