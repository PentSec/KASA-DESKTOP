package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j11, Buffer buffer, int i11, List<ByteString> list, int i12, int i13, List<Integer> list2) {
        int iIntValue;
        int i14;
        int i15;
        int i16;
        int i17;
        Buffer buffer2;
        if (i12 >= i13) {
            throw new AssertionError();
        }
        for (int i18 = i12; i18 < i13; i18++) {
            if (list.get(i18).size() < i11) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i12);
        ByteString byteString2 = list.get(i13 - 1);
        if (i11 == byteString.size()) {
            int i19 = i12 + 1;
            i14 = i19;
            iIntValue = list2.get(i12).intValue();
            byteString = list.get(i19);
        } else {
            iIntValue = -1;
            i14 = i12;
        }
        if (byteString.getByte(i11) == byteString2.getByte(i11)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i21 = 0;
            for (int i22 = i11; i22 < iMin && byteString.getByte(i22) == byteString2.getByte(i22); i22++) {
                i21++;
            }
            long jIntCount = 1 + j11 + ((long) intCount(buffer)) + 2 + ((long) i21);
            buffer.writeInt(-i21);
            buffer.writeInt(iIntValue);
            int i23 = i11;
            while (true) {
                i15 = i11 + i21;
                if (i23 >= i15) {
                    break;
                }
                buffer.writeInt(byteString.getByte(i23) & 255);
                i23++;
            }
            if (i14 + 1 == i13) {
                if (i15 != list.get(i14).size()) {
                    throw new AssertionError();
                }
                buffer.writeInt(list2.get(i14).intValue());
                return;
            } else {
                Buffer buffer3 = new Buffer();
                buffer.writeInt((int) ((((long) intCount(buffer3)) + jIntCount) * (-1)));
                buildTrieRecursive(jIntCount, buffer3, i15, list, i14, i13, list2);
                buffer.write(buffer3, buffer3.size());
                return;
            }
        }
        int i24 = 1;
        for (int i25 = i14 + 1; i25 < i13; i25++) {
            if (list.get(i25 - 1).getByte(i11) != list.get(i25).getByte(i11)) {
                i24++;
            }
        }
        long jIntCount2 = j11 + ((long) intCount(buffer)) + 2 + ((long) (i24 * 2));
        buffer.writeInt(i24);
        buffer.writeInt(iIntValue);
        for (int i26 = i14; i26 < i13; i26++) {
            byte b11 = list.get(i26).getByte(i11);
            if (i26 == i14 || b11 != list.get(i26 - 1).getByte(i11)) {
                buffer.writeInt(b11 & 255);
            }
        }
        Buffer buffer4 = new Buffer();
        int i27 = i14;
        while (i27 < i13) {
            byte b12 = list.get(i27).getByte(i11);
            int i28 = i27 + 1;
            int i29 = i28;
            while (true) {
                if (i29 >= i13) {
                    i16 = i13;
                    break;
                } else {
                    if (b12 != list.get(i29).getByte(i11)) {
                        i16 = i29;
                        break;
                    }
                    i29++;
                }
            }
            if (i28 == i16 && i11 + 1 == list.get(i27).size()) {
                buffer.writeInt(list2.get(i27).intValue());
                i17 = i16;
                buffer2 = buffer4;
            } else {
                buffer.writeInt((int) ((((long) intCount(buffer4)) + jIntCount2) * (-1)));
                i17 = i16;
                buffer2 = buffer4;
                buildTrieRecursive(jIntCount2, buffer4, i11 + 1, list, i27, i16, list2);
            }
            buffer4 = buffer2;
            i27 = i17;
        }
        Buffer buffer5 = buffer4;
        buffer.write(buffer5, buffer5.size());
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bc, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.Options of(okio.ByteString... r10) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.of(okio.ByteString[]):okio.Options");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i11) {
        return this.byteStrings[i11];
    }
}
