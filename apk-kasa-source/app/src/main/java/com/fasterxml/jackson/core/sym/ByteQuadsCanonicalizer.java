package com.fasterxml.jackson.core.sym;

import androidx.lifecycle.c;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ByteQuadsCanonicalizer {
    private int _count;
    private final boolean _failOnDoS;
    private int[] _hashArea;
    private boolean _hashShared;
    private int _hashSize;
    private boolean _intern;
    private int _longNameOffset;
    private String[] _names;
    private transient boolean _needRehash;
    private final ByteQuadsCanonicalizer _parent;
    private int _secondaryStart;
    private final int _seed;
    private int _spilloverEnd;
    private final AtomicReference<TableInfo> _tableInfo;
    private int _tertiaryShift;
    private int _tertiaryStart;

    private ByteQuadsCanonicalizer(int i11, boolean z11, int i12, boolean z12) {
        this._parent = null;
        this._seed = i12;
        this._intern = z11;
        this._failOnDoS = z12;
        int i13 = 16;
        if (i11 < 16) {
            i11 = i13;
        } else if (((i11 - 1) & i11) != 0) {
            while (i13 < i11) {
                i13 += i13;
            }
            i11 = i13;
        }
        this._tableInfo = new AtomicReference<>(TableInfo.createInitial(i11));
    }

    private int _appendLongName(int[] iArr, int i11) {
        int i12 = this._longNameOffset;
        int i13 = i12 + i11;
        int[] iArr2 = this._hashArea;
        if (i13 > iArr2.length) {
            this._hashArea = Arrays.copyOf(this._hashArea, this._hashArea.length + Math.max(i13 - iArr2.length, Math.min(4096, this._hashSize)));
        }
        System.arraycopy(iArr, 0, this._hashArea, i12, i11);
        this._longNameOffset += i11;
        return i12;
    }

    private final int _calcOffset(int i11) {
        return (i11 & (this._hashSize - 1)) << 2;
    }

    static int _calcTertiaryShift(int i11) {
        int i12 = i11 >> 2;
        if (i12 < 64) {
            return 4;
        }
        if (i12 <= 256) {
            return 5;
        }
        return i12 <= 1024 ? 6 : 7;
    }

    private int _findOffsetForAdd(int i11) {
        int i_calcOffset = _calcOffset(i11);
        int[] iArr = this._hashArea;
        if (iArr[i_calcOffset + 3] == 0) {
            return i_calcOffset;
        }
        int i12 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        if (iArr[i12 + 3] == 0) {
            return i12;
        }
        int i13 = this._tertiaryStart;
        int i14 = this._tertiaryShift;
        int i15 = i13 + ((i_calcOffset >> (i14 + 2)) << i14);
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            if (iArr[i15 + 3] == 0) {
                return i15;
            }
            i15 += 4;
        }
        int i17 = this._spilloverEnd;
        int i18 = i17 + 4;
        this._spilloverEnd = i18;
        if (i18 >= (this._hashSize << 3)) {
            if (this._failOnDoS) {
                _reportTooManyCollisions();
            }
            this._needRehash = true;
        }
        return i17;
    }

    private String _findSecondary(int i11, int i12) {
        int i13 = this._tertiaryStart;
        int i14 = this._tertiaryShift;
        int i15 = i13 + ((i11 >> (i14 + 2)) << i14);
        int[] iArr = this._hashArea;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr[i15 + 3];
            if (i12 == iArr[i15] && 1 == i17) {
                return this._names[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i12 == iArr[i_spilloverStart] && 1 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    private final int _spilloverStart() {
        int i11 = this._hashSize;
        return (i11 << 3) - i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean _verifyLongName(int[] r6, int r7, int r8) {
        /*
            r5 = this;
            int[] r0 = r5._hashArea
            r1 = 1
            r2 = 0
            switch(r7) {
                case 4: goto L42;
                case 5: goto L34;
                case 6: goto L26;
                case 7: goto L18;
                case 8: goto Lc;
                default: goto L7;
            }
        L7:
            boolean r6 = r5._verifyLongName2(r6, r7, r8)
            return r6
        Lc:
            r7 = r6[r2]
            int r3 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L15
            return r2
        L15:
            r7 = r1
            r8 = r3
            goto L19
        L18:
            r7 = r2
        L19:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L24
            return r2
        L24:
            r8 = r4
            goto L27
        L26:
            r3 = r2
        L27:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L32
            return r2
        L32:
            r8 = r4
            goto L35
        L34:
            r7 = r2
        L35:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L40
            return r2
        L40:
            r8 = r4
            goto L43
        L42:
            r3 = r2
        L43:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L4e
            return r2
        L4e:
            int r8 = r7 + 1
            r7 = r6[r7]
            int r3 = r4 + 1
            r4 = r0[r4]
            if (r7 == r4) goto L59
            return r2
        L59:
            int r7 = r8 + 1
            r8 = r6[r8]
            int r4 = r3 + 1
            r3 = r0[r3]
            if (r8 == r3) goto L64
            return r2
        L64:
            r6 = r6[r7]
            r7 = r0[r4]
            if (r6 == r7) goto L6b
            return r2
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer._verifyLongName(int[], int, int):boolean");
    }

    private boolean _verifyLongName2(int[] iArr, int i11, int i12) {
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            int i15 = i12 + 1;
            if (iArr[i13] != this._hashArea[i12]) {
                return false;
            }
            if (i14 >= i11) {
                return true;
            }
            i13 = i14;
            i12 = i15;
        }
    }

    private void _verifyNeedForRehash() {
        if (this._count > (this._hashSize >> 1)) {
            int i_spilloverStart = (this._spilloverEnd - _spilloverStart()) >> 2;
            int i11 = this._count;
            if (i_spilloverStart > ((i11 + 1) >> 7) || i11 > ((double) this._hashSize) * 0.8d) {
                this._needRehash = true;
            }
        }
    }

    private void _verifySharing() {
        if (this._hashShared) {
            int[] iArr = this._hashArea;
            this._hashArea = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this._names;
            this._names = (String[]) Arrays.copyOf(strArr, strArr.length);
            this._hashShared = false;
            _verifyNeedForRehash();
        }
        if (this._needRehash) {
            rehash();
        }
    }

    public static ByteQuadsCanonicalizer createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    private void mergeChild(TableInfo tableInfo) {
        int i11 = tableInfo.count;
        TableInfo tableInfo2 = this._tableInfo.get();
        if (i11 == tableInfo2.count) {
            return;
        }
        if (i11 > 6000) {
            tableInfo = TableInfo.createInitial(64);
        }
        c.a(this._tableInfo, tableInfo2, tableInfo);
    }

    private void nukeSymbols(boolean z11) {
        this._count = 0;
        this._spilloverEnd = _spilloverStart();
        this._longNameOffset = this._hashSize << 3;
        if (z11) {
            Arrays.fill(this._hashArea, 0);
            Arrays.fill(this._names, (Object) null);
        }
    }

    private void rehash() {
        this._needRehash = false;
        this._hashShared = false;
        int[] iArr = this._hashArea;
        String[] strArr = this._names;
        int i11 = this._hashSize;
        int i12 = this._count;
        int i13 = i11 + i11;
        int i14 = this._spilloverEnd;
        if (i13 > 65536) {
            nukeSymbols(true);
            return;
        }
        this._hashArea = new int[iArr.length + (i11 << 3)];
        this._hashSize = i13;
        int i15 = i13 << 2;
        this._secondaryStart = i15;
        this._tertiaryStart = i15 + (i15 >> 1);
        this._tertiaryShift = _calcTertiaryShift(i13);
        this._names = new String[strArr.length << 1];
        nukeSymbols(false);
        int[] iArr2 = new int[16];
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17 += 4) {
            int i18 = iArr[i17 + 3];
            if (i18 != 0) {
                i16++;
                String str = strArr[i17 >> 2];
                if (i18 == 1) {
                    iArr2[0] = iArr[i17];
                    addName(str, iArr2, 1);
                } else if (i18 == 2) {
                    iArr2[0] = iArr[i17];
                    iArr2[1] = iArr[i17 + 1];
                    addName(str, iArr2, 2);
                } else if (i18 != 3) {
                    if (i18 > iArr2.length) {
                        iArr2 = new int[i18];
                    }
                    System.arraycopy(iArr, iArr[i17 + 1], iArr2, 0, i18);
                    addName(str, iArr2, i18);
                } else {
                    iArr2[0] = iArr[i17];
                    iArr2[1] = iArr[i17 + 1];
                    iArr2[2] = iArr[i17 + 2];
                    addName(str, iArr2, 3);
                }
            }
        }
        if (i16 == i12) {
            return;
        }
        throw new IllegalStateException("Failed rehash(): old count=" + i12 + ", copyCount=" + i16);
    }

    protected void _reportTooManyCollisions() {
        if (this._hashSize <= 1024) {
            return;
        }
        throw new IllegalStateException("Spill-over slots in symbol table with " + this._count + " entries, hash area of " + this._hashSize + " slots is now full (all " + (this._hashSize >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    public String addName(String str, int[] iArr, int i11) {
        int i_findOffsetForAdd;
        _verifySharing();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        if (i11 == 1) {
            i_findOffsetForAdd = _findOffsetForAdd(calcHash(iArr[0]));
            int[] iArr2 = this._hashArea;
            iArr2[i_findOffsetForAdd] = iArr[0];
            iArr2[i_findOffsetForAdd + 3] = 1;
        } else if (i11 == 2) {
            i_findOffsetForAdd = _findOffsetForAdd(calcHash(iArr[0], iArr[1]));
            int[] iArr3 = this._hashArea;
            iArr3[i_findOffsetForAdd] = iArr[0];
            iArr3[i_findOffsetForAdd + 1] = iArr[1];
            iArr3[i_findOffsetForAdd + 3] = 2;
        } else if (i11 != 3) {
            int iCalcHash = calcHash(iArr, i11);
            i_findOffsetForAdd = _findOffsetForAdd(iCalcHash);
            this._hashArea[i_findOffsetForAdd] = iCalcHash;
            int i_appendLongName = _appendLongName(iArr, i11);
            int[] iArr4 = this._hashArea;
            iArr4[i_findOffsetForAdd + 1] = i_appendLongName;
            iArr4[i_findOffsetForAdd + 3] = i11;
        } else {
            int i_findOffsetForAdd2 = _findOffsetForAdd(calcHash(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this._hashArea;
            iArr5[i_findOffsetForAdd2] = iArr[0];
            iArr5[i_findOffsetForAdd2 + 1] = iArr[1];
            iArr5[i_findOffsetForAdd2 + 2] = iArr[2];
            iArr5[i_findOffsetForAdd2 + 3] = 3;
            i_findOffsetForAdd = i_findOffsetForAdd2;
        }
        this._names[i_findOffsetForAdd >> 2] = str;
        this._count++;
        _verifyNeedForRehash();
        return str;
    }

    public int calcHash(int i11) {
        int i12 = i11 ^ this._seed;
        int i13 = i12 + (i12 >>> 16);
        int i14 = i13 ^ (i13 << 3);
        return i14 + (i14 >>> 12);
    }

    public String findName(int i11) {
        int i_calcOffset = _calcOffset(calcHash(i11));
        int[] iArr = this._hashArea;
        int i12 = iArr[i_calcOffset + 3];
        if (i12 == 1) {
            if (iArr[i_calcOffset] == i11) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 1) {
            if (iArr[i13] == i11) {
                return this._names[i13 >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i11);
    }

    public ByteQuadsCanonicalizer makeChild(int i11) {
        return new ByteQuadsCanonicalizer(this, JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i11), this._seed, JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i11), this._tableInfo.get());
    }

    public boolean maybeDirty() {
        return !this._hashShared;
    }

    public int primaryCount() {
        int i11 = this._secondaryStart;
        int i12 = 0;
        for (int i13 = 3; i13 < i11; i13 += 4) {
            if (this._hashArea[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public void release() {
        if (this._parent == null || !maybeDirty()) {
            return;
        }
        this._parent.mergeChild(new TableInfo(this));
        this._hashShared = true;
    }

    public int secondaryCount() {
        int i11 = this._tertiaryStart;
        int i12 = 0;
        for (int i13 = this._secondaryStart + 3; i13 < i11; i13 += 4) {
            if (this._hashArea[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public int spilloverCount() {
        return (this._spilloverEnd - _spilloverStart()) >> 2;
    }

    public int tertiaryCount() {
        int i11 = this._tertiaryStart + 3;
        int i12 = this._hashSize + i11;
        int i13 = 0;
        while (i11 < i12) {
            if (this._hashArea[i11] != 0) {
                i13++;
            }
            i11 += 4;
        }
        return i13;
    }

    public String toString() {
        int iPrimaryCount = primaryCount();
        int iSecondaryCount = secondaryCount();
        int iTertiaryCount = tertiaryCount();
        int iSpilloverCount = spilloverCount();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", ByteQuadsCanonicalizer.class.getName(), Integer.valueOf(this._count), Integer.valueOf(this._hashSize), Integer.valueOf(iPrimaryCount), Integer.valueOf(iSecondaryCount), Integer.valueOf(iTertiaryCount), Integer.valueOf(iSpilloverCount), Integer.valueOf(iPrimaryCount + iSecondaryCount + iTertiaryCount + iSpilloverCount), Integer.valueOf(totalCount()));
    }

    public int totalCount() {
        int i11 = this._hashSize << 3;
        int i12 = 0;
        for (int i13 = 3; i13 < i11; i13 += 4) {
            if (this._hashArea[i13] != 0) {
                i12++;
            }
        }
        return i12;
    }

    public int calcHash(int i11, int i12) {
        int i13 = i11 + (i11 >>> 15);
        int i14 = ((i13 ^ (i13 >>> 9)) + (i12 * 33)) ^ this._seed;
        int i15 = i14 + (i14 >>> 16);
        int i16 = i15 ^ (i15 >>> 4);
        return i16 + (i16 << 3);
    }

    protected static ByteQuadsCanonicalizer createRoot(int i11) {
        return new ByteQuadsCanonicalizer(64, true, i11, true);
    }

    public int calcHash(int i11, int i12, int i13) {
        int i14 = i11 ^ this._seed;
        int i15 = (((i14 + (i14 >>> 9)) * 31) + i12) * 33;
        int i16 = (i15 + (i15 >>> 15)) ^ i13;
        int i17 = i16 + (i16 >>> 4);
        int i18 = i17 + (i17 >>> 15);
        return i18 ^ (i18 << 9);
    }

    public int calcHash(int[] iArr, int i11) {
        if (i11 >= 4) {
            int i12 = iArr[0] ^ this._seed;
            int i13 = i12 + (i12 >>> 9) + iArr[1];
            int i14 = ((i13 + (i13 >>> 15)) * 33) ^ iArr[2];
            int i15 = i14 + (i14 >>> 4);
            for (int i16 = 3; i16 < i11; i16++) {
                int i17 = iArr[i16];
                i15 += i17 ^ (i17 >> 21);
            }
            int i18 = i15 * 65599;
            int i19 = i18 + (i18 >>> 19);
            return (i19 << 5) ^ i19;
        }
        throw new IllegalArgumentException();
    }

    private ByteQuadsCanonicalizer(ByteQuadsCanonicalizer byteQuadsCanonicalizer, boolean z11, int i11, boolean z12, TableInfo tableInfo) {
        this._parent = byteQuadsCanonicalizer;
        this._seed = i11;
        this._intern = z11;
        this._failOnDoS = z12;
        this._tableInfo = null;
        this._count = tableInfo.count;
        int i12 = tableInfo.size;
        this._hashSize = i12;
        int i13 = i12 << 2;
        this._secondaryStart = i13;
        this._tertiaryStart = i13 + (i13 >> 1);
        this._tertiaryShift = tableInfo.tertiaryShift;
        this._hashArea = tableInfo.mainHash;
        this._names = tableInfo.names;
        this._spilloverEnd = tableInfo.spilloverEnd;
        this._longNameOffset = tableInfo.longNameOffset;
        this._needRehash = false;
        this._hashShared = true;
    }

    private static final class TableInfo {
        public final int count;
        public final int longNameOffset;
        public final int[] mainHash;
        public final String[] names;
        public final int size;
        public final int spilloverEnd;
        public final int tertiaryShift;

        public TableInfo(int i11, int i12, int i13, int[] iArr, String[] strArr, int i14, int i15) {
            this.size = i11;
            this.count = i12;
            this.tertiaryShift = i13;
            this.mainHash = iArr;
            this.names = strArr;
            this.spilloverEnd = i14;
            this.longNameOffset = i15;
        }

        public static TableInfo createInitial(int i11) {
            int i12 = i11 << 3;
            return new TableInfo(i11, 0, ByteQuadsCanonicalizer._calcTertiaryShift(i11), new int[i12], new String[i11 << 1], i12 - i11, i12);
        }

        public TableInfo(ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
            this.size = byteQuadsCanonicalizer._hashSize;
            this.count = byteQuadsCanonicalizer._count;
            this.tertiaryShift = byteQuadsCanonicalizer._tertiaryShift;
            this.mainHash = byteQuadsCanonicalizer._hashArea;
            this.names = byteQuadsCanonicalizer._names;
            this.spilloverEnd = byteQuadsCanonicalizer._spilloverEnd;
            this.longNameOffset = byteQuadsCanonicalizer._longNameOffset;
        }
    }

    private String _findSecondary(int i11, int i12, int i13) {
        int i14 = this._tertiaryStart;
        int i15 = this._tertiaryShift;
        int i16 = i14 + ((i11 >> (i15 + 2)) << i15);
        int[] iArr = this._hashArea;
        int i17 = (1 << i15) + i16;
        while (i16 < i17) {
            int i18 = iArr[i16 + 3];
            if (i12 == iArr[i16] && i13 == iArr[i16 + 1] && 2 == i18) {
                return this._names[i16 >> 2];
            }
            if (i18 == 0) {
                return null;
            }
            i16 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i12 == iArr[i_spilloverStart] && i13 == iArr[i_spilloverStart + 1] && 2 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String findName(int i11, int i12) {
        int i_calcOffset = _calcOffset(calcHash(i11, i12));
        int[] iArr = this._hashArea;
        int i13 = iArr[i_calcOffset + 3];
        if (i13 == 2) {
            if (i11 == iArr[i_calcOffset] && i12 == iArr[i_calcOffset + 1]) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        int i14 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i15 = iArr[i14 + 3];
        if (i15 == 2) {
            if (i11 == iArr[i14] && i12 == iArr[i14 + 1]) {
                return this._names[i14 >> 2];
            }
        } else if (i15 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i11, i12);
    }

    private String _findSecondary(int i11, int i12, int i13, int i14) {
        int i15 = this._tertiaryStart;
        int i16 = this._tertiaryShift;
        int i17 = i15 + ((i11 >> (i16 + 2)) << i16);
        int[] iArr = this._hashArea;
        int i18 = (1 << i16) + i17;
        while (i17 < i18) {
            int i19 = iArr[i17 + 3];
            if (i12 == iArr[i17] && i13 == iArr[i17 + 1] && i14 == iArr[i17 + 2] && 3 == i19) {
                return this._names[i17 >> 2];
            }
            if (i19 == 0) {
                return null;
            }
            i17 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i12 == iArr[i_spilloverStart] && i13 == iArr[i_spilloverStart + 1] && i14 == iArr[i_spilloverStart + 2] && 3 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String findName(int i11, int i12, int i13) {
        int i_calcOffset = _calcOffset(calcHash(i11, i12, i13));
        int[] iArr = this._hashArea;
        int i14 = iArr[i_calcOffset + 3];
        if (i14 == 3) {
            if (i11 == iArr[i_calcOffset] && iArr[i_calcOffset + 1] == i12 && iArr[i_calcOffset + 2] == i13) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        int i15 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i16 = iArr[i15 + 3];
        if (i16 == 3) {
            if (i11 == iArr[i15] && iArr[i15 + 1] == i12 && iArr[i15 + 2] == i13) {
                return this._names[i15 >> 2];
            }
        } else if (i16 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i11, i12, i13);
    }

    private String _findSecondary(int i11, int i12, int[] iArr, int i13) {
        int i14 = this._tertiaryStart;
        int i15 = this._tertiaryShift;
        int i16 = i14 + ((i11 >> (i15 + 2)) << i15);
        int[] iArr2 = this._hashArea;
        int i17 = (1 << i15) + i16;
        while (i16 < i17) {
            int i18 = iArr2[i16 + 3];
            if (i12 == iArr2[i16] && i13 == i18 && _verifyLongName(iArr, i13, iArr2[i16 + 1])) {
                return this._names[i16 >> 2];
            }
            if (i18 == 0) {
                return null;
            }
            i16 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i12 == iArr2[i_spilloverStart] && i13 == iArr2[i_spilloverStart + 3] && _verifyLongName(iArr, i13, iArr2[i_spilloverStart + 1])) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String findName(int[] iArr, int i11) {
        if (i11 < 4) {
            if (i11 == 1) {
                return findName(iArr[0]);
            }
            if (i11 != 2) {
                return i11 != 3 ? "" : findName(iArr[0], iArr[1], iArr[2]);
            }
            return findName(iArr[0], iArr[1]);
        }
        int iCalcHash = calcHash(iArr, i11);
        int i_calcOffset = _calcOffset(iCalcHash);
        int[] iArr2 = this._hashArea;
        int i12 = iArr2[i_calcOffset + 3];
        if (iCalcHash == iArr2[i_calcOffset] && i12 == i11 && _verifyLongName(iArr, i11, iArr2[i_calcOffset + 1])) {
            return this._names[i_calcOffset >> 2];
        }
        if (i12 == 0) {
            return null;
        }
        int i13 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i14 = iArr2[i13 + 3];
        if (iCalcHash == iArr2[i13] && i14 == i11 && _verifyLongName(iArr, i11, iArr2[i13 + 1])) {
            return this._names[i13 >> 2];
        }
        return _findSecondary(i_calcOffset, iCalcHash, iArr, i11);
    }
}
