package r2;

import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
/* JADX INFO: loaded from: classes.dex */
final class d {

    /* JADX INFO: compiled from: FixedSampleSizeRechunker.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f87475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f87476b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f87477c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long[] f87478d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f87479e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f87480f;

        private b(long[] offsets, int[] sizes, int maximumSize, long[] timestamps, int[] flags, long duration) {
            this.f87475a = offsets;
            this.f87476b = sizes;
            this.f87477c = maximumSize;
            this.f87478d = timestamps;
            this.f87479e = flags;
            this.f87480f = duration;
        }
    }

    public static b a(int fixedSampleSize, long[] chunkOffsets, int[] chunkSampleCounts, long timestampDeltaInTimeUnits) {
        int i11 = 8192 / fixedSampleSize;
        int iL = 0;
        for (int i12 : chunkSampleCounts) {
            iL += s0.l(i12, i11);
        }
        long[] jArr = new long[iL];
        int[] iArr = new int[iL];
        long[] jArr2 = new long[iL];
        int[] iArr2 = new int[iL];
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < chunkSampleCounts.length; i15++) {
            int i16 = chunkSampleCounts[i15];
            long j11 = chunkOffsets[i15];
            while (i16 > 0) {
                int iMin = Math.min(i11, i16);
                jArr[i14] = j11;
                int i17 = fixedSampleSize * iMin;
                iArr[i14] = i17;
                iMax = Math.max(iMax, i17);
                jArr2[i14] = ((long) i13) * timestampDeltaInTimeUnits;
                iArr2[i14] = 1;
                j11 += (long) iArr[i14];
                i13 += iMin;
                i16 -= iMin;
                i14++;
            }
        }
        return new b(jArr, iArr, iMax, jArr2, iArr2, timestampDeltaInTimeUnits * ((long) i13));
    }
}
