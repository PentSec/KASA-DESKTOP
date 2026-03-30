package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
public class BitapSearchProcessorFactory extends AbstractSearchProcessorFactory {
    private final long[] bitMasks = new long[256];
    private final long successBit;

    public static class Processor implements SearchProcessor {
        private final long[] bitMasks;
        private long currentMask;
        private final long successBit;

        Processor(long[] jArr, long j11) {
            this.bitMasks = jArr;
            this.successBit = j11;
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) {
            long j11 = ((this.currentMask << 1) | 1) & PlatformDependent.getLong(this.bitMasks, ((long) b11) & 255);
            this.currentMask = j11;
            return (j11 & this.successBit) == 0;
        }

        @Override // io.netty.buffer.search.SearchProcessor
        public void reset() {
            this.currentMask = 0L;
        }
    }

    BitapSearchProcessorFactory(byte[] bArr) {
        if (bArr.length > 64) {
            throw new IllegalArgumentException("Maximum supported search pattern length is 64, got " + bArr.length);
        }
        long j11 = 1;
        for (byte b11 : bArr) {
            long[] jArr = this.bitMasks;
            int i11 = b11 & 255;
            jArr[i11] = jArr[i11] | j11;
            j11 <<= 1;
        }
        this.successBit = 1 << (bArr.length - 1);
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public Processor newSearchProcessor() {
        return new Processor(this.bitMasks, this.successBit);
    }
}
