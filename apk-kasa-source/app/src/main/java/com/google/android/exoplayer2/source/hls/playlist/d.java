package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMediaPlaylist.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g3.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f5605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f5607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f5610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f5612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f5613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f5615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final DrmInitData f5616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<C0081d> f5617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<b> f5618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Map<Uri, c> f5619t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f5620u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final f f5621v;

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class b extends e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f5622q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f5623r;

        public b(String url, @Nullable C0081d initializationSegment, long durationUs, int relativeDiscontinuitySequence, long relativeStartTimeUs, @Nullable DrmInitData drmInitData, @Nullable String fullSegmentEncryptionKeyUri, @Nullable String encryptionIV, long byteRangeOffset, long byteRangeLength, boolean hasGapTag, boolean isIndependent, boolean isPreload) {
            super(url, initializationSegment, durationUs, relativeDiscontinuitySequence, relativeStartTimeUs, drmInitData, fullSegmentEncryptionKeyUri, encryptionIV, byteRangeOffset, byteRangeLength, hasGapTag);
            this.f5622q = isIndependent;
            this.f5623r = isPreload;
        }

        public b b(long relativeStartTimeUs, int relativeDiscontinuitySequence) {
            return new b(this.f5629a, this.f5630b, this.f5631c, relativeDiscontinuitySequence, relativeStartTimeUs, this.f5634f, this.f5635g, this.f5636i, this.f5637k, this.f5638o, this.f5639p, this.f5622q, this.f5623r);
        }
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f5624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5626c;

        public c(Uri playlistUri, long lastMediaSequence, int lastPartIndex) {
            this.f5624a = playlistUri;
            this.f5625b = lastMediaSequence;
            this.f5626c = lastPartIndex;
        }
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static class e implements Comparable<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final C0081d f5630b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5631c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f5632d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f5633e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        public final DrmInitData f5634f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public final String f5635g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public final String f5636i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f5637k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final long f5638o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f5639p;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long relativeStartTimeUs) {
            if (this.f5633e > relativeStartTimeUs.longValue()) {
                return 1;
            }
            return this.f5633e < relativeStartTimeUs.longValue() ? -1 : 0;
        }

        private e(String url, @Nullable C0081d initializationSegment, long durationUs, int relativeDiscontinuitySequence, long relativeStartTimeUs, @Nullable DrmInitData drmInitData, @Nullable String fullSegmentEncryptionKeyUri, @Nullable String encryptionIV, long byteRangeOffset, long byteRangeLength, boolean hasGapTag) {
            this.f5629a = url;
            this.f5630b = initializationSegment;
            this.f5631c = durationUs;
            this.f5632d = relativeDiscontinuitySequence;
            this.f5633e = relativeStartTimeUs;
            this.f5634f = drmInitData;
            this.f5635g = fullSegmentEncryptionKeyUri;
            this.f5636i = encryptionIV;
            this.f5637k = byteRangeOffset;
            this.f5638o = byteRangeLength;
            this.f5639p = hasGapTag;
        }
    }

    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f5642c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f5643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f5644e;

        public f(long skipUntilUs, boolean canSkipDateRanges, long holdBackUs, long partHoldBackUs, boolean canBlockReload) {
            this.f5640a = skipUntilUs;
            this.f5641b = canSkipDateRanges;
            this.f5642c = holdBackUs;
            this.f5643d = partHoldBackUs;
            this.f5644e = canBlockReload;
        }
    }

    public d(int playlistType, String baseUri, List<String> tags, long startOffsetUs, boolean preciseStart, long startTimeUs, boolean hasDiscontinuitySequence, int discontinuitySequence, long mediaSequence, int version, long targetDurationUs, long partTargetDurationUs, boolean hasIndependentSegments, boolean hasEndTag, boolean hasProgramDateTime, @Nullable DrmInitData protectionSchemes, List<C0081d> segments, List<b> trailingParts, f serverControl, Map<Uri, c> renditionReports) {
        super(baseUri, tags, hasIndependentSegments);
        this.f5603d = playlistType;
        this.f5607h = startTimeUs;
        this.f5606g = preciseStart;
        this.f5608i = hasDiscontinuitySequence;
        this.f5609j = discontinuitySequence;
        this.f5610k = mediaSequence;
        this.f5611l = version;
        this.f5612m = targetDurationUs;
        this.f5613n = partTargetDurationUs;
        this.f5614o = hasEndTag;
        this.f5615p = hasProgramDateTime;
        this.f5616q = protectionSchemes;
        this.f5617r = ImmutableList.copyOf((Collection) segments);
        this.f5618s = ImmutableList.copyOf((Collection) trailingParts);
        this.f5619t = ImmutableMap.copyOf((Map) renditionReports);
        if (!trailingParts.isEmpty()) {
            b bVar = (b) e0.f(trailingParts);
            this.f5620u = bVar.f5633e + bVar.f5631c;
        } else if (segments.isEmpty()) {
            this.f5620u = 0L;
        } else {
            C0081d c0081d = (C0081d) e0.f(segments);
            this.f5620u = c0081d.f5633e + c0081d.f5631c;
        }
        this.f5604e = startOffsetUs != -9223372036854775807L ? startOffsetUs >= 0 ? Math.min(this.f5620u, startOffsetUs) : Math.max(0L, this.f5620u + startOffsetUs) : -9223372036854775807L;
        this.f5605f = startOffsetUs >= 0;
        this.f5621v = serverControl;
    }

    public d c(long startTimeUs, int discontinuitySequence) {
        return new d(this.f5603d, this.f76318a, this.f76319b, this.f5604e, this.f5606g, startTimeUs, true, discontinuitySequence, this.f5610k, this.f5611l, this.f5612m, this.f5613n, this.f76320c, this.f5614o, this.f5615p, this.f5616q, this.f5617r, this.f5618s, this.f5621v, this.f5619t);
    }

    public d d() {
        return this.f5614o ? this : new d(this.f5603d, this.f76318a, this.f76319b, this.f5604e, this.f5606g, this.f5607h, this.f5608i, this.f5609j, this.f5610k, this.f5611l, this.f5612m, this.f5613n, this.f76320c, true, this.f5615p, this.f5616q, this.f5617r, this.f5618s, this.f5621v, this.f5619t);
    }

    public long e() {
        return this.f5607h + this.f5620u;
    }

    public boolean f(@Nullable d other) {
        if (other == null) {
            return true;
        }
        long j11 = this.f5610k;
        long j12 = other.f5610k;
        if (j11 > j12) {
            return true;
        }
        if (j11 < j12) {
            return false;
        }
        int size = this.f5617r.size() - other.f5617r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.f5618s.size();
        int size3 = other.f5618s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.f5614o && !other.f5614o;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.playlist.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HlsMediaPlaylist.java */
    public static final class C0081d extends e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final String f5627q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final List<b> f5628r;

        public C0081d(String uri, long byteRangeOffset, long byteRangeLength, @Nullable String fullSegmentEncryptionKeyUri, @Nullable String encryptionIV) {
            this(uri, null, "", 0L, -1, -9223372036854775807L, null, fullSegmentEncryptionKeyUri, encryptionIV, byteRangeOffset, byteRangeLength, false, ImmutableList.of());
        }

        public C0081d b(long relativeStartTimeUs, int relativeDiscontinuitySequence) {
            ArrayList arrayList = new ArrayList();
            long j11 = relativeStartTimeUs;
            for (int i11 = 0; i11 < this.f5628r.size(); i11++) {
                b bVar = this.f5628r.get(i11);
                arrayList.add(bVar.b(j11, relativeDiscontinuitySequence));
                j11 += bVar.f5631c;
            }
            return new C0081d(this.f5629a, this.f5630b, this.f5627q, this.f5631c, relativeDiscontinuitySequence, relativeStartTimeUs, this.f5634f, this.f5635g, this.f5636i, this.f5637k, this.f5638o, this.f5639p, arrayList);
        }

        public C0081d(String url, @Nullable C0081d initializationSegment, String title, long durationUs, int relativeDiscontinuitySequence, long relativeStartTimeUs, @Nullable DrmInitData drmInitData, @Nullable String fullSegmentEncryptionKeyUri, @Nullable String encryptionIV, long byteRangeOffset, long byteRangeLength, boolean hasGapTag, List<b> parts) {
            super(url, initializationSegment, durationUs, relativeDiscontinuitySequence, relativeStartTimeUs, drmInitData, fullSegmentEncryptionKeyUri, encryptionIV, byteRangeOffset, byteRangeLength, hasGapTag);
            this.f5627q = title;
            this.f5628r = ImmutableList.copyOf((Collection) parts);
        }
    }

    @Override // b3.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(List<StreamKey> streamKeys) {
        return this;
    }
}
