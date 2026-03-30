package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.n1;
import com.google.android.exoplayer2.o1;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.w;
import java.util.Arrays;
import r3.h;
import r3.i;

/* JADX INFO: compiled from: MappingTrackSelector.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private a f5961c;

    /* JADX INFO: compiled from: MappingTrackSelector.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f5962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f5963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f5964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TrackGroupArray[] f5965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f5966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f5967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final TrackGroupArray f5968g;

        a(String[] rendererNames, int[] rendererTrackTypes, TrackGroupArray[] rendererTrackGroups, int[] rendererMixedMimeTypeAdaptiveSupports, int[][][] rendererFormatSupports, TrackGroupArray unmappedTrackGroups) {
            this.f5963b = rendererNames;
            this.f5964c = rendererTrackTypes;
            this.f5965d = rendererTrackGroups;
            this.f5967f = rendererFormatSupports;
            this.f5966e = rendererMixedMimeTypeAdaptiveSupports;
            this.f5968g = unmappedTrackGroups;
            this.f5962a = rendererTrackTypes.length;
        }

        public int a(int rendererIndex, int groupIndex, boolean includeCapabilitiesExceededTracks) {
            int i11 = this.f5965d[rendererIndex].a(groupIndex).f5265a;
            int[] iArr = new int[i11];
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                int iG = g(rendererIndex, groupIndex, i13);
                if (iG == 4 || (includeCapabilitiesExceededTracks && iG == 3)) {
                    iArr[i12] = i13;
                    i12++;
                }
            }
            return b(rendererIndex, groupIndex, Arrays.copyOf(iArr, i12));
        }

        public int b(int rendererIndex, int groupIndex, int[] trackIndices) {
            int i11 = 0;
            int iMin = 16;
            String str = null;
            boolean z11 = false;
            int i12 = 0;
            while (i11 < trackIndices.length) {
                String str2 = this.f5965d[rendererIndex].a(groupIndex).a(trackIndices[i11]).f4038q;
                int i13 = i12 + 1;
                if (i12 == 0) {
                    str = str2;
                } else {
                    z11 |= !s0.c(str, str2);
                }
                iMin = Math.min(iMin, n1.i(this.f5967f[rendererIndex][groupIndex][i11]));
                i11++;
                i12 = i13;
            }
            return z11 ? Math.min(iMin, this.f5966e[rendererIndex]) : iMin;
        }

        public int c() {
            return this.f5962a;
        }

        public String d(int rendererIndex) {
            return this.f5963b[rendererIndex];
        }

        public int e(int rendererIndex) {
            return this.f5964c[rendererIndex];
        }

        public TrackGroupArray f(int rendererIndex) {
            return this.f5965d[rendererIndex];
        }

        public int g(int rendererIndex, int groupIndex, int trackIndex) {
            return n1.q(this.f5967f[rendererIndex][groupIndex][trackIndex]);
        }

        public TrackGroupArray h() {
            return this.f5968g;
        }
    }

    private static int f(n1[] rendererCapabilities, TrackGroup group, int[] rendererTrackGroupCounts, boolean preferUnassociatedRenderer) throws ExoPlaybackException {
        int length = rendererCapabilities.length;
        int i11 = 0;
        boolean z11 = true;
        for (int i12 = 0; i12 < rendererCapabilities.length; i12++) {
            n1 n1Var = rendererCapabilities[i12];
            int iMax = 0;
            for (int i13 = 0; i13 < group.f5265a; i13++) {
                iMax = Math.max(iMax, n1.q(n1Var.a(group.a(i13))));
            }
            boolean z12 = rendererTrackGroupCounts[i12] == 0;
            if (iMax > i11 || (iMax == i11 && preferUnassociatedRenderer && !z11 && z12)) {
                length = i12;
                z11 = z12;
                i11 = iMax;
            }
        }
        return length;
    }

    private static int[] h(n1 rendererCapabilities, TrackGroup group) throws ExoPlaybackException {
        int[] iArr = new int[group.f5265a];
        for (int i11 = 0; i11 < group.f5265a; i11++) {
            iArr[i11] = rendererCapabilities.a(group.a(i11));
        }
        return iArr;
    }

    private static int[] i(n1[] rendererCapabilities) throws ExoPlaybackException {
        int length = rendererCapabilities.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = rendererCapabilities[i11].z();
        }
        return iArr;
    }

    @Override // r3.h
    public final void d(@Nullable Object info) {
        this.f5961c = (a) info;
    }

    @Override // r3.h
    public final i e(n1[] rendererCapabilities, TrackGroupArray trackGroups, k.a periodId, u1 timeline) throws ExoPlaybackException {
        int[] iArr = new int[rendererCapabilities.length + 1];
        int length = rendererCapabilities.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilities.length + 1][][];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = trackGroups.f5269a;
            trackGroupArr[i11] = new TrackGroup[i12];
            iArr2[i11] = new int[i12][];
        }
        int[] iArrI = i(rendererCapabilities);
        for (int i13 = 0; i13 < trackGroups.f5269a; i13++) {
            TrackGroup trackGroupA = trackGroups.a(i13);
            int iF = f(rendererCapabilities, trackGroupA, iArr, w.k(trackGroupA.a(0).f4038q) == 5);
            int[] iArrH = iF == rendererCapabilities.length ? new int[trackGroupA.f5265a] : h(rendererCapabilities[iF], trackGroupA);
            int i14 = iArr[iF];
            trackGroupArr[iF][i14] = trackGroupA;
            iArr2[iF][i14] = iArrH;
            iArr[iF] = i14 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilities.length];
        String[] strArr = new String[rendererCapabilities.length];
        int[] iArr3 = new int[rendererCapabilities.length];
        for (int i15 = 0; i15 < rendererCapabilities.length; i15++) {
            int i16 = iArr[i15];
            trackGroupArrayArr[i15] = new TrackGroupArray((TrackGroup[]) s0.y0(trackGroupArr[i15], i16));
            iArr2[i15] = (int[][]) s0.y0(iArr2[i15], i16);
            strArr[i15] = rendererCapabilities[i15].getName();
            iArr3[i15] = rendererCapabilities[i15].f();
        }
        a aVar = new a(strArr, iArr3, trackGroupArrayArr, iArrI, iArr2, new TrackGroupArray((TrackGroup[]) s0.y0(trackGroupArr[rendererCapabilities.length], iArr[rendererCapabilities.length])));
        Pair<o1[], b[]> pairJ = j(aVar, iArr2, iArrI, periodId, timeline);
        return new i((o1[]) pairJ.first, (b[]) pairJ.second, aVar);
    }

    @Nullable
    public final a g() {
        return this.f5961c;
    }

    protected abstract Pair<o1[], b[]> j(a mappedTrackInfo, int[][][] rendererFormatSupports, int[] rendererMixedMimeTypeAdaptationSupport, k.a mediaPeriodId, u1 timeline) throws ExoPlaybackException;
}
