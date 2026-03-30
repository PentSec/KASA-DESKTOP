package net.jpountz.lz4;

import java.nio.ByteBuffer;
import java.util.Arrays;
import net.jpountz.lz4.LZ4Utils;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.UnsafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class LZ4HCJavaUnsafeCompressor extends LZ4Compressor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final LZ4Compressor INSTANCE = new LZ4HCJavaUnsafeCompressor();
    final int compressionLevel;
    private final int maxAttempts;

    LZ4HCJavaUnsafeCompressor() {
        this(9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x01fa, code lost:
    
        r3 = r16;
        r16 = r9;
        r6 = net.jpountz.lz4.LZ4UnsafeUtils.encodeSequence(r22, r3, r9.start, r9.ref, r9.len, r25, r17, r10);
        r3 = r16.end();
        r8 = r0;
        r2 = r3;
        r7 = r11;
        r9 = r16;
     */
    @Override // net.jpountz.lz4.LZ4Compressor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compress(byte[] r22, int r23, int r24, byte[] r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.jpountz.lz4.LZ4HCJavaUnsafeCompressor.compress(byte[], int, int, byte[], int, int):int");
    }

    private class HashTable {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final int MASK = 65535;
        private final int base;
        private final short[] chainTable;
        private final int[] hashTable;
        int nextToUpdate;

        HashTable(int i11) {
            this.base = i11;
            this.nextToUpdate = i11;
            int[] iArr = new int[32768];
            this.hashTable = iArr;
            Arrays.fill(iArr, -1);
            this.chainTable = new short[65536];
        }

        private void addHash(byte[] bArr, int i11) {
            addHash(UnsafeUtils.readInt(bArr, i11), i11);
        }

        private int hashPointer(byte[] bArr, int i11) {
            return hashPointer(UnsafeUtils.readInt(bArr, i11));
        }

        private int next(int i11) {
            return i11 - (this.chainTable[i11 & 65535] & 65535);
        }

        void insert(int i11, byte[] bArr) {
            while (true) {
                int i12 = this.nextToUpdate;
                if (i12 >= i11) {
                    return;
                }
                addHash(bArr, i12);
                this.nextToUpdate++;
            }
        }

        boolean insertAndFindBestMatch(byte[] bArr, int i11, int i12, LZ4Utils.Match match) {
            int i13;
            int iCommonBytes;
            int iCommonBytes2;
            match.start = i11;
            match.len = 0;
            insert(i11, bArr);
            int iHashPointer = hashPointer(bArr, i11);
            if (iHashPointer < i11 - 4 || iHashPointer > i11 || iHashPointer < this.base) {
                i13 = 0;
                iCommonBytes = 0;
            } else {
                if (LZ4UnsafeUtils.readIntEquals(bArr, iHashPointer, i11)) {
                    i13 = i11 - iHashPointer;
                    iCommonBytes = LZ4UnsafeUtils.commonBytes(bArr, iHashPointer + 4, i11 + 4, i12) + 4;
                    match.len = iCommonBytes;
                    match.ref = iHashPointer;
                } else {
                    i13 = 0;
                    iCommonBytes = 0;
                }
                iHashPointer = next(iHashPointer);
            }
            for (int i14 = 0; i14 < LZ4HCJavaUnsafeCompressor.this.maxAttempts && iHashPointer >= Math.max(this.base, (i11 - 65536) + 1) && iHashPointer <= i11; i14++) {
                if (LZ4UnsafeUtils.readIntEquals(bArr, iHashPointer, i11) && (iCommonBytes2 = LZ4UnsafeUtils.commonBytes(bArr, iHashPointer + 4, i11 + 4, i12) + 4) > match.len) {
                    match.ref = iHashPointer;
                    match.len = iCommonBytes2;
                }
                iHashPointer = next(iHashPointer);
            }
            if (iCommonBytes != 0) {
                int i15 = (iCommonBytes + i11) - 3;
                while (i11 < i15 - i13) {
                    this.chainTable[65535 & i11] = (short) i13;
                    i11++;
                }
                do {
                    this.chainTable[i11 & 65535] = (short) i13;
                    this.hashTable[LZ4Utils.hashHC(UnsafeUtils.readInt(bArr, i11))] = i11;
                    i11++;
                } while (i11 < i15);
                this.nextToUpdate = i15;
            }
            return match.len != 0;
        }

        boolean insertAndFindWiderMatch(byte[] bArr, int i11, int i12, int i13, int i14, LZ4Utils.Match match) {
            match.len = i14;
            insert(i11, bArr);
            int iHashPointer = hashPointer(bArr, i11);
            for (int i15 = 0; i15 < LZ4HCJavaUnsafeCompressor.this.maxAttempts && iHashPointer >= Math.max(this.base, (i11 - 65536) + 1) && iHashPointer <= i11; i15++) {
                if (LZ4UnsafeUtils.readIntEquals(bArr, iHashPointer, i11)) {
                    int iCommonBytes = LZ4UnsafeUtils.commonBytes(bArr, iHashPointer + 4, i11 + 4, i13) + 4;
                    int iCommonBytesBackward = LZ4UnsafeUtils.commonBytesBackward(bArr, iHashPointer, i11, this.base, i12);
                    int i16 = iCommonBytes + iCommonBytesBackward;
                    if (i16 > match.len) {
                        match.len = i16;
                        match.ref = iHashPointer - iCommonBytesBackward;
                        match.start = i11 - iCommonBytesBackward;
                    }
                }
                iHashPointer = next(iHashPointer);
            }
            return match.len > i14;
        }

        private void addHash(ByteBuffer byteBuffer, int i11) {
            addHash(ByteBufferUtils.readInt(byteBuffer, i11), i11);
        }

        private int hashPointer(ByteBuffer byteBuffer, int i11) {
            return hashPointer(ByteBufferUtils.readInt(byteBuffer, i11));
        }

        void insert(int i11, ByteBuffer byteBuffer) {
            while (true) {
                int i12 = this.nextToUpdate;
                if (i12 >= i11) {
                    return;
                }
                addHash(byteBuffer, i12);
                this.nextToUpdate++;
            }
        }

        private void addHash(int i11, int i12) {
            int iHashHC = LZ4Utils.hashHC(i11);
            int[] iArr = this.hashTable;
            int i13 = i12 - iArr[iHashHC];
            if (i13 >= 65536) {
                i13 = 65535;
            }
            this.chainTable[65535 & i12] = (short) i13;
            iArr[iHashHC] = i12;
        }

        private int hashPointer(int i11) {
            return this.hashTable[LZ4Utils.hashHC(i11)];
        }

        boolean insertAndFindWiderMatch(ByteBuffer byteBuffer, int i11, int i12, int i13, int i14, LZ4Utils.Match match) {
            match.len = i14;
            insert(i11, byteBuffer);
            int iHashPointer = hashPointer(byteBuffer, i11);
            for (int i15 = 0; i15 < LZ4HCJavaUnsafeCompressor.this.maxAttempts && iHashPointer >= Math.max(this.base, (i11 - 65536) + 1) && iHashPointer <= i11; i15++) {
                if (LZ4ByteBufferUtils.readIntEquals(byteBuffer, iHashPointer, i11)) {
                    int iCommonBytes = LZ4ByteBufferUtils.commonBytes(byteBuffer, iHashPointer + 4, i11 + 4, i13) + 4;
                    int iCommonBytesBackward = LZ4ByteBufferUtils.commonBytesBackward(byteBuffer, iHashPointer, i11, this.base, i12);
                    int i16 = iCommonBytes + iCommonBytesBackward;
                    if (i16 > match.len) {
                        match.len = i16;
                        match.ref = iHashPointer - iCommonBytesBackward;
                        match.start = i11 - iCommonBytesBackward;
                    }
                }
                iHashPointer = next(iHashPointer);
            }
            return match.len > i14;
        }

        boolean insertAndFindBestMatch(ByteBuffer byteBuffer, int i11, int i12, LZ4Utils.Match match) {
            int i13;
            int iCommonBytes;
            int iCommonBytes2;
            match.start = i11;
            match.len = 0;
            insert(i11, byteBuffer);
            int iHashPointer = hashPointer(byteBuffer, i11);
            if (iHashPointer < i11 - 4 || iHashPointer > i11 || iHashPointer < this.base) {
                i13 = 0;
                iCommonBytes = 0;
            } else {
                if (LZ4ByteBufferUtils.readIntEquals(byteBuffer, iHashPointer, i11)) {
                    i13 = i11 - iHashPointer;
                    iCommonBytes = LZ4ByteBufferUtils.commonBytes(byteBuffer, iHashPointer + 4, i11 + 4, i12) + 4;
                    match.len = iCommonBytes;
                    match.ref = iHashPointer;
                } else {
                    i13 = 0;
                    iCommonBytes = 0;
                }
                iHashPointer = next(iHashPointer);
            }
            for (int i14 = 0; i14 < LZ4HCJavaUnsafeCompressor.this.maxAttempts && iHashPointer >= Math.max(this.base, (i11 - 65536) + 1) && iHashPointer <= i11; i14++) {
                if (LZ4ByteBufferUtils.readIntEquals(byteBuffer, iHashPointer, i11) && (iCommonBytes2 = LZ4ByteBufferUtils.commonBytes(byteBuffer, iHashPointer + 4, i11 + 4, i12) + 4) > match.len) {
                    match.ref = iHashPointer;
                    match.len = iCommonBytes2;
                }
                iHashPointer = next(iHashPointer);
            }
            if (iCommonBytes != 0) {
                int i15 = (iCommonBytes + i11) - 3;
                while (i11 < i15 - i13) {
                    this.chainTable[65535 & i11] = (short) i13;
                    i11++;
                }
                do {
                    this.chainTable[i11 & 65535] = (short) i13;
                    this.hashTable[LZ4Utils.hashHC(ByteBufferUtils.readInt(byteBuffer, i11))] = i11;
                    i11++;
                } while (i11 < i15);
                this.nextToUpdate = i15;
            }
            return match.len != 0;
        }
    }

    LZ4HCJavaUnsafeCompressor(int i11) {
        this.maxAttempts = 1 << (i11 - 1);
        this.compressionLevel = i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0259, code lost:
    
        r0 = net.jpountz.lz4.LZ4ByteBufferUtils.encodeSequence(r10, r0, r1.start, r1.ref, r1.len, r11, r16, r13);
        r3 = r1.end();
     */
    @Override // net.jpountz.lz4.LZ4Compressor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compress(java.nio.ByteBuffer r22, int r23, int r24, java.nio.ByteBuffer r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.jpountz.lz4.LZ4HCJavaUnsafeCompressor.compress(java.nio.ByteBuffer, int, int, java.nio.ByteBuffer, int, int):int");
    }
}
