package io.netty.buffer.search;

import io.netty.util.internal.PlatformDependent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class AhoCorasicSearchProcessorFactory extends AbstractMultiSearchProcessorFactory {
    static final int ALPHABET_SIZE = 256;
    static final int BITS_PER_SYMBOL = 8;
    private final int[] jumpTable;
    private final int[] matchForNeedleId;

    private static class Context {
        int[] jumpTable;
        int[] matchForNeedleId;

        private Context() {
        }
    }

    public static class Processor implements MultiSearchProcessor {
        private long currentPosition;
        private final int[] jumpTable;
        private final int[] matchForNeedleId;

        Processor(int[] iArr, int[] iArr2) {
            this.jumpTable = iArr;
            this.matchForNeedleId = iArr2;
        }

        @Override // io.netty.buffer.search.MultiSearchProcessor
        public int getFoundNeedleId() {
            return this.matchForNeedleId[((int) this.currentPosition) >> 8];
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b11) {
            long j11 = PlatformDependent.getInt(this.jumpTable, this.currentPosition | (((long) b11) & 255));
            this.currentPosition = j11;
            if (j11 >= 0) {
                return true;
            }
            this.currentPosition = -j11;
            return false;
        }

        @Override // io.netty.buffer.search.SearchProcessor
        public void reset() {
            this.currentPosition = 0L;
        }
    }

    AhoCorasicSearchProcessorFactory(byte[]... bArr) {
        int i11 = 0;
        for (byte[] bArr2 : bArr) {
            if (bArr2.length == 0) {
                throw new IllegalArgumentException("Needle must be non empty");
            }
        }
        Context contextBuildTrie = buildTrie(bArr);
        this.jumpTable = contextBuildTrie.jumpTable;
        this.matchForNeedleId = contextBuildTrie.matchForNeedleId;
        linkSuffixes();
        while (true) {
            int[] iArr = this.jumpTable;
            if (i11 >= iArr.length) {
                return;
            }
            int[] iArr2 = this.matchForNeedleId;
            int i12 = iArr[i11];
            if (iArr2[i12 >> 8] >= 0) {
                iArr[i11] = -i12;
            }
            i11++;
        }
    }

    private static Context buildTrie(byte[][] bArr) {
        ArrayList arrayList = new ArrayList(256);
        for (int i11 = 0; i11 < 256; i11++) {
            arrayList.add(-1);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(-1);
        for (int i12 = 0; i12 < bArr.length; i12++) {
            int iIntValue = 0;
            for (byte b11 : bArr[i12]) {
                int i13 = iIntValue + (b11 & 255);
                if (((Integer) arrayList.get(i13)).intValue() == -1) {
                    arrayList.set(i13, Integer.valueOf(arrayList.size()));
                    for (int i14 = 0; i14 < 256; i14++) {
                        arrayList.add(-1);
                    }
                    arrayList2.add(-1);
                }
                iIntValue = ((Integer) arrayList.get(i13)).intValue();
            }
            arrayList2.set(iIntValue >> 8, Integer.valueOf(i12));
        }
        Context context = new Context();
        context.jumpTable = new int[arrayList.size()];
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            context.jumpTable[i15] = ((Integer) arrayList.get(i15)).intValue();
        }
        context.matchForNeedleId = new int[arrayList2.size()];
        for (int i16 = 0; i16 < arrayList2.size(); i16++) {
            context.matchForNeedleId[i16] = ((Integer) arrayList2.get(i16)).intValue();
        }
        return context;
    }

    private void linkSuffixes() {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(0);
        int[] iArr = new int[this.matchForNeedleId.length];
        Arrays.fill(iArr, -1);
        while (!arrayDeque.isEmpty()) {
            int iIntValue = ((Integer) arrayDeque.remove()).intValue();
            int i11 = iIntValue >> 8;
            int i12 = iArr[i11];
            if (i12 == -1) {
                i12 = 0;
            }
            int[] iArr2 = this.matchForNeedleId;
            if (iArr2[i11] == -1) {
                iArr2[i11] = iArr2[i12 >> 8];
            }
            for (int i13 = 0; i13 < 256; i13++) {
                int i14 = iIntValue | i13;
                int[] iArr3 = this.jumpTable;
                int i15 = iArr3[i14];
                int i16 = iArr3[i12 | i13];
                if (i15 != -1) {
                    int i17 = i15 >> 8;
                    if (iIntValue <= 0 || i16 == -1) {
                        i16 = 0;
                    }
                    iArr[i17] = i16;
                    arrayDeque.add(Integer.valueOf(i15));
                } else {
                    if (i16 == -1) {
                        i16 = 0;
                    }
                    iArr3[i14] = i16;
                }
            }
        }
    }

    @Override // io.netty.buffer.search.SearchProcessorFactory
    public Processor newSearchProcessor() {
        return new Processor(this.jumpTable, this.matchForNeedleId);
    }
}
