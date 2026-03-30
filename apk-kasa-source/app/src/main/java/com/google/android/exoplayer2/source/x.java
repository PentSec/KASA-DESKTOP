package com.google.android.exoplayer2.source;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: compiled from: ShuffleOrder.java */
/* JADX INFO: loaded from: classes.dex */
public interface x {

    /* JADX INFO: compiled from: ShuffleOrder.java */
    public static class a implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Random f5801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f5802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f5803c;

        public a(int length) {
            this(length, new Random());
        }

        private static int[] h(int length, Random random) {
            int[] iArr = new int[length];
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                int iNextInt = random.nextInt(i12);
                iArr[i11] = iArr[iNextInt];
                iArr[iNextInt] = i11;
                i11 = i12;
            }
            return iArr;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int a(int index) {
            int i11 = this.f5803c[index] - 1;
            if (i11 >= 0) {
                return this.f5802b[i11];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int b(int index) {
            int i11 = this.f5803c[index] + 1;
            int[] iArr = this.f5802b;
            if (i11 < iArr.length) {
                return iArr[i11];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.x
        public int c() {
            int[] iArr = this.f5802b;
            if (iArr.length > 0) {
                return iArr[iArr.length - 1];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.x
        public x d() {
            return new a(0, new Random(this.f5801a.nextLong()));
        }

        @Override // com.google.android.exoplayer2.source.x
        public int e() {
            int[] iArr = this.f5802b;
            if (iArr.length > 0) {
                return iArr[0];
            }
            return -1;
        }

        @Override // com.google.android.exoplayer2.source.x
        public x f(int indexFrom, int indexToExclusive) {
            int i11 = indexToExclusive - indexFrom;
            int[] iArr = new int[this.f5802b.length - i11];
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int[] iArr2 = this.f5802b;
                if (i12 >= iArr2.length) {
                    return new a(iArr, new Random(this.f5801a.nextLong()));
                }
                int i14 = iArr2[i12];
                if (i14 < indexFrom || i14 >= indexToExclusive) {
                    int i15 = i12 - i13;
                    if (i14 >= indexFrom) {
                        i14 -= i11;
                    }
                    iArr[i15] = i14;
                } else {
                    i13++;
                }
                i12++;
            }
        }

        @Override // com.google.android.exoplayer2.source.x
        public x g(int insertionIndex, int insertionCount) {
            int[] iArr = new int[insertionCount];
            int[] iArr2 = new int[insertionCount];
            int i11 = 0;
            int i12 = 0;
            while (i12 < insertionCount) {
                iArr[i12] = this.f5801a.nextInt(this.f5802b.length + 1);
                int i13 = i12 + 1;
                int iNextInt = this.f5801a.nextInt(i13);
                iArr2[i12] = iArr2[iNextInt];
                iArr2[iNextInt] = i12 + insertionIndex;
                i12 = i13;
            }
            Arrays.sort(iArr);
            int[] iArr3 = new int[this.f5802b.length + insertionCount];
            int i14 = 0;
            int i15 = 0;
            while (true) {
                int[] iArr4 = this.f5802b;
                if (i11 >= iArr4.length + insertionCount) {
                    return new a(iArr3, new Random(this.f5801a.nextLong()));
                }
                if (i14 >= insertionCount || i15 != iArr[i14]) {
                    int i16 = i15 + 1;
                    int i17 = iArr4[i15];
                    iArr3[i11] = i17;
                    if (i17 >= insertionIndex) {
                        iArr3[i11] = i17 + insertionCount;
                    }
                    i15 = i16;
                } else {
                    iArr3[i11] = iArr2[i14];
                    i14++;
                }
                i11++;
            }
        }

        @Override // com.google.android.exoplayer2.source.x
        public int getLength() {
            return this.f5802b.length;
        }

        private a(int length, Random random) {
            this(h(length, random), random);
        }

        private a(int[] shuffled, Random random) {
            this.f5802b = shuffled;
            this.f5801a = random;
            this.f5803c = new int[shuffled.length];
            for (int i11 = 0; i11 < shuffled.length; i11++) {
                this.f5803c[shuffled[i11]] = i11;
            }
        }
    }

    int a(int index);

    int b(int index);

    int c();

    x d();

    int e();

    x f(int indexFrom, int indexToExclusive);

    x g(int insertionIndex, int insertionCount);

    int getLength();
}
