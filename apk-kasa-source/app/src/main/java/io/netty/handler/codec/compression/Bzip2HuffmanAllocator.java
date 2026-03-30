package io.netty.handler.codec.compression;

/* JADX INFO: loaded from: classes7.dex */
final class Bzip2HuffmanAllocator {
    private Bzip2HuffmanAllocator() {
    }

    static void allocateHuffmanCodeLengths(int[] iArr, int i11) {
        int length = iArr.length;
        if (length != 1) {
            if (length != 2) {
                setExtendedParentPointers(iArr);
                int iFindNodesToRelocate = findNodesToRelocate(iArr, i11);
                if (iArr[0] % iArr.length >= iFindNodesToRelocate) {
                    allocateNodeLengths(iArr);
                    return;
                } else {
                    allocateNodeLengthsWithRelocation(iArr, iFindNodesToRelocate, i11 - (32 - Integer.numberOfLeadingZeros(iFindNodesToRelocate - 1)));
                    return;
                }
            }
            iArr[1] = 1;
        }
        iArr[0] = 1;
    }

    private static void allocateNodeLengths(int[] iArr) {
        int i11 = 2;
        int length = iArr.length - 2;
        int i12 = 1;
        int length2 = iArr.length - 1;
        while (i11 > 0) {
            int iFirst = first(iArr, length - 1, 0);
            int i13 = length - iFirst;
            int i14 = i11 - i13;
            while (i14 > 0) {
                iArr[length2] = i12;
                i14--;
                length2--;
            }
            i11 = i13 << 1;
            i12++;
            length = iFirst;
        }
    }

    private static void allocateNodeLengthsWithRelocation(int[] iArr, int i11, int i12) {
        int iMin;
        int length = iArr.length - 2;
        int length2 = iArr.length - 1;
        int i13 = i12 != 1 ? 1 : 2;
        int i14 = i12 == 1 ? i11 - 2 : i11;
        int i15 = i13 << 1;
        while (i15 > 0) {
            int iFirst = length <= i11 ? length : first(iArr, length - 1, i11);
            if (i13 >= i12) {
                iMin = Math.min(i14, 1 << (i13 - i12));
            } else if (i13 == i12 - 1) {
                if (iArr[iFirst] == length) {
                    iFirst++;
                }
                iMin = 1;
            } else {
                iMin = 0;
            }
            int i16 = (length - iFirst) + iMin;
            int i17 = i15 - i16;
            while (i17 > 0) {
                iArr[length2] = i13;
                i17--;
                length2--;
            }
            i14 -= iMin;
            i15 = i16 << 1;
            i13++;
            length = iFirst;
        }
    }

    private static int findNodesToRelocate(int[] iArr, int i11) {
        int length = iArr.length - 2;
        for (int i12 = 1; i12 < i11 - 1 && length > 1; i12++) {
            length = first(iArr, length - 1, 0);
        }
        return length;
    }

    private static int first(int[] iArr, int i11, int i12) {
        int length = iArr.length;
        int length2 = iArr.length - 2;
        int i13 = i11;
        while (i13 >= i12 && iArr[i13] % length > i11) {
            length2 = i13;
            i13 -= (i11 - i13) + 1;
        }
        int iMax = Math.max(i12 - 1, i13);
        while (length2 > iMax + 1) {
            int i14 = (iMax + length2) >>> 1;
            if (iArr[i14] % length > i11) {
                length2 = i14;
            } else {
                iMax = i14;
            }
        }
        return length2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void setExtendedParentPointers(int[] r7) {
        /*
            int r0 = r7.length
            r1 = 0
            r2 = r7[r1]
            r3 = 1
            r4 = r7[r3]
            int r2 = r2 + r4
            r7[r1] = r2
            r2 = 2
        Lb:
            int r4 = r0 + (-1)
            if (r3 >= r4) goto L43
            if (r2 >= r0) goto L1b
            r4 = r7[r1]
            r5 = r7[r2]
            if (r4 >= r5) goto L18
            goto L1b
        L18:
            int r2 = r2 + 1
            goto L22
        L1b:
            r5 = r7[r1]
            int r4 = r1 + 1
            r7[r1] = r3
            r1 = r4
        L22:
            if (r2 >= r0) goto L34
            if (r1 >= r3) goto L2d
            r4 = r7[r1]
            r6 = r7[r2]
            if (r4 >= r6) goto L2d
            goto L34
        L2d:
            int r4 = r2 + 1
            r2 = r7[r2]
            int r5 = r5 + r2
            r2 = r4
            goto L3e
        L34:
            r4 = r7[r1]
            int r5 = r5 + r4
            int r4 = r1 + 1
            int r6 = r3 + r0
            r7[r1] = r6
            r1 = r4
        L3e:
            r7[r3] = r5
            int r3 = r3 + 1
            goto Lb
        L43:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2HuffmanAllocator.setExtendedParentPointers(int[]):void");
    }
}
