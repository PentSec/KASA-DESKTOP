package io.netty.handler.codec.compression;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes7.dex */
final class Bzip2HuffmanStageDecoder {
    final int alphabetSize;
    private final int[][] codeBases;
    private final int[][] codeLimits;
    private final int[][] codeSymbols;
    int currentAlpha;
    int currentGroup;
    int currentSelector;
    private int currentTable;
    private final int[] minimumLengths;
    boolean modifyLength;
    private final Bzip2BitReader reader;
    byte[] selectors;
    final byte[][] tableCodeLengths;
    final int totalTables;
    private int groupIndex = -1;
    private int groupPosition = -1;
    final Bzip2MoveToFrontTable tableMTF = new Bzip2MoveToFrontTable();
    int currentLength = -1;

    Bzip2HuffmanStageDecoder(Bzip2BitReader bzip2BitReader, int i11, int i12) {
        this.reader = bzip2BitReader;
        this.totalTables = i11;
        this.alphabetSize = i12;
        this.minimumLengths = new int[i11];
        Class cls = Integer.TYPE;
        this.codeBases = (int[][]) Array.newInstance((Class<?>) cls, i11, 25);
        this.codeLimits = (int[][]) Array.newInstance((Class<?>) cls, i11, 24);
        this.codeSymbols = (int[][]) Array.newInstance((Class<?>) cls, i11, 258);
        this.tableCodeLengths = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, 258);
    }

    void createHuffmanDecodingTables() {
        int i11 = this.alphabetSize;
        int i12 = 0;
        while (true) {
            byte[][] bArr = this.tableCodeLengths;
            if (i12 >= bArr.length) {
                this.currentTable = this.selectors[0];
                return;
            }
            int[] iArr = this.codeBases[i12];
            int[] iArr2 = this.codeLimits[i12];
            int[] iArr3 = this.codeSymbols[i12];
            byte[] bArr2 = bArr[i12];
            int iMin = 23;
            int iMax = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                byte b11 = bArr2[i13];
                iMax = Math.max((int) b11, iMax);
                iMin = Math.min((int) b11, iMin);
            }
            this.minimumLengths[i12] = iMin;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = bArr2[i14] + 1;
                iArr[i15] = iArr[i15] + 1;
            }
            int i16 = iArr[0];
            for (int i17 = 1; i17 < 25; i17++) {
                i16 += iArr[i17];
                iArr[i17] = i16;
            }
            int i18 = 0;
            int i19 = iMin;
            while (i19 <= iMax) {
                int i21 = i19 + 1;
                int i22 = iArr[i21];
                int i23 = iArr[i19];
                int i24 = (i22 - i23) + i18;
                iArr[i19] = i18 - i23;
                iArr2[i19] = i24 - 1;
                i18 = i24 << 1;
                i19 = i21;
            }
            int i25 = 0;
            while (iMin <= iMax) {
                for (int i26 = 0; i26 < i11; i26++) {
                    if (bArr2[i26] == iMin) {
                        iArr3[i25] = i26;
                        i25++;
                    }
                }
                iMin++;
            }
            i12++;
        }
    }

    int nextSymbol() {
        int i11 = this.groupPosition + 1;
        this.groupPosition = i11;
        if (i11 % 50 == 0) {
            int i12 = this.groupIndex + 1;
            this.groupIndex = i12;
            byte[] bArr = this.selectors;
            if (i12 == bArr.length) {
                throw new DecompressionException("error decoding block");
            }
            this.currentTable = bArr[i12] & 255;
        }
        Bzip2BitReader bzip2BitReader = this.reader;
        int i13 = this.currentTable;
        int[] iArr = this.codeLimits[i13];
        int[] iArr2 = this.codeBases[i13];
        int[] iArr3 = this.codeSymbols[i13];
        int i14 = this.minimumLengths[i13];
        int bits = bzip2BitReader.readBits(i14);
        while (i14 <= 23) {
            if (bits <= iArr[i14]) {
                return iArr3[bits - iArr2[i14]];
            }
            bits = (bits << 1) | bzip2BitReader.readBits(1);
            i14++;
        }
        throw new DecompressionException("a valid code was not recognised");
    }
}
