package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: loaded from: classes7.dex */
public class KmpSearchProcessorFactory extends AbstractSearchProcessorFactory {
    private final int[] jumpTable;
    private final byte[] needle;

    public static class Processor implements SearchProcessor {
        private long currentPosition;
        private final int[] jumpTable;
        private final byte[] needle;

        Processor(byte[] bArr, int[] iArr) {
            this.needle = bArr;
            this.jumpTable = iArr;
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) {
            while (true) {
                long j11 = this.currentPosition;
                if (j11 <= 0 || PlatformDependent.getByte(this.needle, j11) == b11) {
                    break;
                }
                this.currentPosition = PlatformDependent.getInt(this.jumpTable, this.currentPosition);
            }
            if (PlatformDependent.getByte(this.needle, this.currentPosition) == b11) {
                this.currentPosition++;
            }
            if (this.currentPosition != this.needle.length) {
                return true;
            }
            this.currentPosition = PlatformDependent.getInt(this.jumpTable, r0);
            return false;
        }

        @Override // io.netty.buffer.search.SearchProcessor
        public void reset() {
            this.currentPosition = 0L;
        }
    }

    KmpSearchProcessorFactory(byte[] bArr) {
        this.needle = (byte[]) bArr.clone();
        int i11 = 1;
        this.jumpTable = new int[bArr.length + 1];
        int i12 = 0;
        while (i11 < bArr.length) {
            while (i12 > 0 && bArr[i12] != bArr[i11]) {
                i12 = this.jumpTable[i12];
            }
            if (bArr[i12] == bArr[i11]) {
                i12++;
            }
            i11++;
            this.jumpTable[i11] = i12;
        }
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public Processor newSearchProcessor() {
        return new Processor(this.needle, this.jumpTable);
    }
}
