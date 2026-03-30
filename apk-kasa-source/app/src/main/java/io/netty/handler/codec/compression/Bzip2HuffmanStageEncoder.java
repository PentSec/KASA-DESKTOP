package io.netty.handler.codec.compression;

import androidx.core.app.FrameMetricsAggregator;
import io.netty.buffer.ByteBuf;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
final class Bzip2HuffmanStageEncoder {
    private static final int HUFFMAN_HIGH_SYMBOL_COST = 15;
    private final int[][] huffmanCodeLengths;
    private final int[][] huffmanMergedCodeSymbols;
    private final int mtfAlphabetSize;
    private final char[] mtfBlock;
    private final int mtfLength;
    private final int[] mtfSymbolFrequencies;
    private final byte[] selectors;
    private final Bzip2BitWriter writer;

    Bzip2HuffmanStageEncoder(Bzip2BitWriter bzip2BitWriter, char[] cArr, int i11, int i12, int[] iArr) {
        this.writer = bzip2BitWriter;
        this.mtfBlock = cArr;
        this.mtfLength = i11;
        this.mtfAlphabetSize = i12;
        this.mtfSymbolFrequencies = iArr;
        int iSelectTableCount = selectTableCount(i11);
        Class cls = Integer.TYPE;
        this.huffmanCodeLengths = (int[][]) Array.newInstance((Class<?>) cls, iSelectTableCount, i12);
        this.huffmanMergedCodeSymbols = (int[][]) Array.newInstance((Class<?>) cls, iSelectTableCount, i12);
        this.selectors = new byte[((i11 + 50) - 1) / 50];
    }

    private void assignHuffmanCodeSymbols() {
        int[][] iArr = this.huffmanMergedCodeSymbols;
        int[][] iArr2 = this.huffmanCodeLengths;
        int i11 = this.mtfAlphabetSize;
        int length = iArr2.length;
        for (int i12 = 0; i12 < length; i12++) {
            int[] iArr3 = iArr2[i12];
            int i13 = 32;
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                int i16 = iArr3[i15];
                if (i16 > i14) {
                    i14 = i16;
                }
                if (i16 < i13) {
                    i13 = i16;
                }
            }
            int i17 = 0;
            while (i13 <= i14) {
                for (int i18 = 0; i18 < i11; i18++) {
                    if ((iArr2[i12][i18] & 255) == i13) {
                        iArr[i12][i18] = (i13 << 24) | i17;
                        i17++;
                    }
                }
                i17 <<= 1;
                i13++;
            }
        }
    }

    private static void generateHuffmanCodeLengths(int i11, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[i11];
        int[] iArr4 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            iArr3[i12] = (iArr[i12] << 9) | i12;
        }
        Arrays.sort(iArr3);
        for (int i13 = 0; i13 < i11; i13++) {
            iArr4[i13] = iArr3[i13] >>> 9;
        }
        Bzip2HuffmanAllocator.allocateHuffmanCodeLengths(iArr4, 20);
        for (int i14 = 0; i14 < i11; i14++) {
            iArr2[iArr3[i14] & FrameMetricsAggregator.EVERY_DURATION] = iArr4[i14];
        }
    }

    private void generateHuffmanOptimisationSeeds() {
        int[][] iArr = this.huffmanCodeLengths;
        int[] iArr2 = this.mtfSymbolFrequencies;
        int i11 = this.mtfAlphabetSize;
        int length = iArr.length;
        int i12 = this.mtfLength;
        int i13 = -1;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = length - i14;
            int i16 = i12 / i15;
            int i17 = i13 + 1;
            int i18 = 0;
            while (i18 < i16 && i13 < i11 - 1) {
                i13++;
                i18 += iArr2[i13];
            }
            if (i13 > i17 && i14 != 0 && i14 != length - 1 && (i15 & 1) == 0) {
                i18 -= iArr2[i13];
                i13--;
            }
            int[] iArr3 = iArr[i14];
            for (int i19 = 0; i19 < i11; i19++) {
                if (i19 < i17 || i19 > i13) {
                    iArr3[i19] = 15;
                }
            }
            i12 -= i18;
        }
    }

    private void optimiseSelectorsAndHuffmanTables(boolean z11) {
        char[] cArr = this.mtfBlock;
        byte[] bArr = this.selectors;
        int[][] iArr = this.huffmanCodeLengths;
        int i11 = this.mtfLength;
        int i12 = this.mtfAlphabetSize;
        int length = iArr.length;
        int i13 = 1;
        byte b11 = 0;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, length, i12);
        int i14 = 0;
        int i15 = 0;
        while (i14 < i11) {
            int iMin = Math.min(i14 + 50, i11) - i13;
            short[] sArr = new short[length];
            int i16 = i14;
            while (i16 <= iMin) {
                char c11 = cArr[i16];
                for (int i17 = b11; i17 < length; i17++) {
                    sArr[i17] = (short) (sArr[i17] + iArr[i17][c11]);
                }
                i16++;
                b11 = 0;
            }
            byte b12 = b11;
            short s11 = sArr[b12];
            byte b13 = b12;
            for (byte b14 = 1; b14 < length; b14 = (byte) (b14 + 1)) {
                short s12 = sArr[b14];
                if (s12 < s11) {
                    s11 = s12;
                    b13 = b14;
                }
            }
            int[] iArr3 = iArr2[b13];
            while (i14 <= iMin) {
                char c12 = cArr[i14];
                iArr3[c12] = iArr3[c12] + 1;
                i14++;
            }
            if (z11) {
                bArr[i15] = b13;
                i15++;
            }
            i14 = iMin + 1;
            i13 = 1;
            b11 = 0;
        }
        for (int i18 = 0; i18 < length; i18++) {
            generateHuffmanCodeLengths(i12, iArr2[i18], iArr[i18]);
        }
    }

    private static int selectTableCount(int i11) {
        if (i11 >= 2400) {
            return 6;
        }
        if (i11 >= 1200) {
            return 5;
        }
        if (i11 >= 600) {
            return 4;
        }
        return i11 >= 200 ? 3 : 2;
    }

    private void writeBlockData(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        int[][] iArr = this.huffmanMergedCodeSymbols;
        byte[] bArr = this.selectors;
        char[] cArr = this.mtfBlock;
        int i11 = this.mtfLength;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int iMin = Math.min(i12 + 50, i11) - 1;
            int i14 = i13 + 1;
            int[] iArr2 = iArr[bArr[i13]];
            while (i12 <= iMin) {
                int i15 = i12 + 1;
                int i16 = iArr2[cArr[i12]];
                bzip2BitWriter.writeBits(byteBuf, i16 >>> 24, i16);
                i12 = i15;
            }
            i13 = i14;
        }
    }

    private void writeSelectorsAndHuffmanTables(ByteBuf byteBuf) {
        Bzip2BitWriter bzip2BitWriter = this.writer;
        byte[] bArr = this.selectors;
        int length = bArr.length;
        int[][] iArr = this.huffmanCodeLengths;
        int length2 = iArr.length;
        int i11 = this.mtfAlphabetSize;
        long j11 = length2;
        int i12 = 3;
        bzip2BitWriter.writeBits(byteBuf, 3, j11);
        bzip2BitWriter.writeBits(byteBuf, 15, length);
        Bzip2MoveToFrontTable bzip2MoveToFrontTable = new Bzip2MoveToFrontTable();
        for (byte b11 : bArr) {
            bzip2BitWriter.writeUnary(byteBuf, bzip2MoveToFrontTable.valueToFront(b11));
        }
        int length3 = iArr.length;
        int i13 = 0;
        while (i13 < length3) {
            int[] iArr2 = iArr[i13];
            int i14 = iArr2[0];
            bzip2BitWriter.writeBits(byteBuf, 5, i14);
            int i15 = 0;
            while (i15 < i11) {
                int i16 = iArr2[i15];
                int i17 = i14 < i16 ? 2 : i12;
                int iAbs = Math.abs(i16 - i14);
                while (true) {
                    int i18 = iAbs - 1;
                    if (iAbs > 0) {
                        bzip2BitWriter.writeBits(byteBuf, 2, i17);
                        i11 = i11;
                        iAbs = i18;
                    }
                }
                bzip2BitWriter.writeBoolean(byteBuf, false);
                i15++;
                i14 = i16;
                i12 = 3;
            }
            i13++;
            i12 = 3;
        }
    }

    void encode(ByteBuf byteBuf) {
        generateHuffmanOptimisationSeeds();
        int i11 = 3;
        while (i11 >= 0) {
            optimiseSelectorsAndHuffmanTables(i11 == 0);
            i11--;
        }
        assignHuffmanCodeSymbols();
        writeSelectorsAndHuffmanTables(byteBuf);
        writeBlockData(byteBuf);
    }
}
