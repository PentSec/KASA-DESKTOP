package io.netty.channel;

import io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class AdaptiveRecvByteBufAllocator extends DefaultMaxMessagesRecvByteBufAllocator {

    @Deprecated
    public static final AdaptiveRecvByteBufAllocator DEFAULT;
    static final int DEFAULT_INITIAL = 1024;
    static final int DEFAULT_MAXIMUM = 65536;
    static final int DEFAULT_MINIMUM = 64;
    private static final int INDEX_DECREMENT = 1;
    private static final int INDEX_INCREMENT = 4;
    private static final int[] SIZE_TABLE;
    private final int initial;
    private final int maxIndex;
    private final int minIndex;

    private final class HandleImpl extends DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle {
        private boolean decreaseNow;
        private int index;
        private final int maxIndex;
        private final int minIndex;
        private int nextReceiveBufferSize;

        HandleImpl(int i11, int i12, int i13) {
            super();
            this.minIndex = i11;
            this.maxIndex = i12;
            this.index = AdaptiveRecvByteBufAllocator.getSizeTableIndex(i13);
            this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
        }

        private void record(int i11) {
            if (i11 > AdaptiveRecvByteBufAllocator.SIZE_TABLE[Math.max(0, this.index - 1)]) {
                if (i11 >= this.nextReceiveBufferSize) {
                    this.index = Math.min(this.index + 4, this.maxIndex);
                    this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
                    this.decreaseNow = false;
                    return;
                }
                return;
            }
            if (!this.decreaseNow) {
                this.decreaseNow = true;
                return;
            }
            this.index = Math.max(this.index - 1, this.minIndex);
            this.nextReceiveBufferSize = AdaptiveRecvByteBufAllocator.SIZE_TABLE[this.index];
            this.decreaseNow = false;
        }

        @Override // io.netty.channel.RecvByteBufAllocator.Handle
        public int guess() {
            return this.nextReceiveBufferSize;
        }

        @Override // io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle, io.netty.channel.RecvByteBufAllocator.Handle
        public void lastBytesRead(int i11) {
            if (i11 == attemptedBytesRead()) {
                record(i11);
            }
            super.lastBytesRead(i11);
        }

        @Override // io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator.MaxMessageHandle, io.netty.channel.RecvByteBufAllocator.Handle
        public void readComplete() {
            record(totalBytesRead());
        }
    }

    static {
        int i11;
        ArrayList arrayList = new ArrayList();
        int i12 = 16;
        while (true) {
            if (i12 >= 512) {
                break;
            }
            arrayList.add(Integer.valueOf(i12));
            i12 += 16;
        }
        for (i11 = 512; i11 > 0; i11 <<= 1) {
            arrayList.add(Integer.valueOf(i11));
        }
        SIZE_TABLE = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = SIZE_TABLE;
            if (i13 >= iArr.length) {
                DEFAULT = new AdaptiveRecvByteBufAllocator();
                return;
            } else {
                iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
                i13++;
            }
        }
    }

    public AdaptiveRecvByteBufAllocator() {
        this(64, 1024, 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getSizeTableIndex(int i11) {
        int length = SIZE_TABLE.length - 1;
        int i12 = 0;
        while (length >= i12) {
            if (length == i12) {
                return length;
            }
            int i13 = (i12 + length) >>> 1;
            int[] iArr = SIZE_TABLE;
            int i14 = iArr[i13];
            int i15 = i13 + 1;
            if (i11 > iArr[i15]) {
                i12 = i15;
            } else {
                if (i11 >= i14) {
                    return i11 == i14 ? i13 : i15;
                }
                length = i13 - 1;
            }
        }
        return i12;
    }

    @Override // io.netty.channel.RecvByteBufAllocator
    public RecvByteBufAllocator.Handle newHandle() {
        return new HandleImpl(this.minIndex, this.maxIndex, this.initial);
    }

    public AdaptiveRecvByteBufAllocator(int i11, int i12, int i13) {
        ObjectUtil.checkPositive(i11, "minimum");
        if (i12 < i11) {
            throw new IllegalArgumentException("initial: " + i12);
        }
        if (i13 < i12) {
            throw new IllegalArgumentException("maximum: " + i13);
        }
        int sizeTableIndex = getSizeTableIndex(i11);
        int[] iArr = SIZE_TABLE;
        if (iArr[sizeTableIndex] < i11) {
            this.minIndex = sizeTableIndex + 1;
        } else {
            this.minIndex = sizeTableIndex;
        }
        int sizeTableIndex2 = getSizeTableIndex(i13);
        if (iArr[sizeTableIndex2] > i13) {
            this.maxIndex = sizeTableIndex2 - 1;
        } else {
            this.maxIndex = sizeTableIndex2;
        }
        this.initial = i12;
    }

    @Override // io.netty.channel.DefaultMaxMessagesRecvByteBufAllocator
    public AdaptiveRecvByteBufAllocator respectMaybeMoreData(boolean z11) {
        super.respectMaybeMoreData(z11);
        return this;
    }
}
