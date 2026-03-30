package e3;

import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.h;
import com.google.android.exoplayer2.p;
import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: compiled from: AdPlaybackState.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f74899g = new a(null, new C0461a[0], 0, -9223372036854775807L, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final C0461a f74900h = new C0461a(0).g(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h<a> f74901i = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Object f74902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f74903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f74904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f74905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0461a[] f74907f;

    /* JADX INFO: renamed from: e3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdPlaybackState.java */
    public static final class C0461a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final h<C0461a> f74908h = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f74909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f74910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uri[] f74911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f74912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long[] f74913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f74914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f74915g;

        public C0461a(long timeUs) {
            this(timeUs, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        @CheckResult
        private static long[] a(long[] durationsUs, int count) {
            int length = durationsUs.length;
            int iMax = Math.max(count, length);
            long[] jArrCopyOf = Arrays.copyOf(durationsUs, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
            return jArrCopyOf;
        }

        @CheckResult
        private static int[] b(int[] states, int count) {
            int length = states.length;
            int iMax = Math.max(count, length);
            int[] iArrCopyOf = Arrays.copyOf(states, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        public int c() {
            return d(-1);
        }

        public int d(int lastPlayedAdIndex) {
            int i11;
            int i12 = lastPlayedAdIndex + 1;
            while (true) {
                int[] iArr = this.f74912d;
                if (i12 >= iArr.length || this.f74915g || (i11 = iArr[i12]) == 0 || i11 == 1) {
                    break;
                }
                i12++;
            }
            return i12;
        }

        public boolean e() {
            if (this.f74910b == -1) {
                return true;
            }
            for (int i11 = 0; i11 < this.f74910b; i11++) {
                int i12 = this.f74912d[i11];
                if (i12 == 0 || i12 == 1) {
                    return true;
                }
            }
            return false;
        }

        public boolean equals(@Nullable Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 == null || C0461a.class != o11.getClass()) {
                return false;
            }
            C0461a c0461a = (C0461a) o11;
            return this.f74909a == c0461a.f74909a && this.f74910b == c0461a.f74910b && Arrays.equals(this.f74911c, c0461a.f74911c) && Arrays.equals(this.f74912d, c0461a.f74912d) && Arrays.equals(this.f74913e, c0461a.f74913e) && this.f74914f == c0461a.f74914f && this.f74915g == c0461a.f74915g;
        }

        public boolean f() {
            return this.f74910b == -1 || c() < this.f74910b;
        }

        @CheckResult
        public C0461a g(int count) {
            int[] iArrB = b(this.f74912d, count);
            long[] jArrA = a(this.f74913e, count);
            return new C0461a(this.f74909a, count, iArrB, (Uri[]) Arrays.copyOf(this.f74911c, count), jArrA, this.f74914f, this.f74915g);
        }

        public int hashCode() {
            int i11 = this.f74910b * 31;
            long j11 = this.f74909a;
            int iHashCode = (((((((i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + Arrays.hashCode(this.f74911c)) * 31) + Arrays.hashCode(this.f74912d)) * 31) + Arrays.hashCode(this.f74913e)) * 31;
            long j12 = this.f74914f;
            return ((iHashCode + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f74915g ? 1 : 0);
        }

        private C0461a(long timeUs, int count, int[] states, Uri[] uris, long[] durationsUs, long contentResumeOffsetUs, boolean isServerSideInserted) {
            com.google.android.exoplayer2.util.a.a(states.length == uris.length);
            this.f74909a = timeUs;
            this.f74910b = count;
            this.f74912d = states;
            this.f74911c = uris;
            this.f74913e = durationsUs;
            this.f74914f = contentResumeOffsetUs;
            this.f74915g = isServerSideInserted;
        }
    }

    private a(@Nullable Object adsId, C0461a[] adGroups, long adResumePositionUs, long contentDurationUs, int removedAdGroupCount) {
        this.f74902a = adsId;
        this.f74904c = adResumePositionUs;
        this.f74905d = contentDurationUs;
        this.f74903b = adGroups.length + removedAdGroupCount;
        this.f74907f = adGroups;
        this.f74906e = removedAdGroupCount;
    }

    private boolean d(long positionUs, long periodDurationUs, int adGroupIndex) {
        if (positionUs == Long.MIN_VALUE) {
            return false;
        }
        long j11 = a(adGroupIndex).f74909a;
        return j11 == Long.MIN_VALUE ? periodDurationUs == -9223372036854775807L || positionUs < periodDurationUs : positionUs < j11;
    }

    public C0461a a(int adGroupIndex) {
        int i11 = this.f74906e;
        return adGroupIndex < i11 ? f74900h : this.f74907f[adGroupIndex - i11];
    }

    public int b(long positionUs, long periodDurationUs) {
        if (positionUs == Long.MIN_VALUE) {
            return -1;
        }
        if (periodDurationUs != -9223372036854775807L && positionUs >= periodDurationUs) {
            return -1;
        }
        int i11 = this.f74906e;
        while (i11 < this.f74903b && ((a(i11).f74909a != Long.MIN_VALUE && a(i11).f74909a <= positionUs) || !a(i11).f())) {
            i11++;
        }
        if (i11 < this.f74903b) {
            return i11;
        }
        return -1;
    }

    public int c(long positionUs, long periodDurationUs) {
        int i11 = this.f74903b - 1;
        while (i11 >= 0 && d(positionUs, periodDurationUs, i11)) {
            i11--;
        }
        if (i11 < 0 || !a(i11).e()) {
            return -1;
        }
        return i11;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || a.class != o11.getClass()) {
            return false;
        }
        a aVar = (a) o11;
        return s0.c(this.f74902a, aVar.f74902a) && this.f74903b == aVar.f74903b && this.f74904c == aVar.f74904c && this.f74905d == aVar.f74905d && this.f74906e == aVar.f74906e && Arrays.equals(this.f74907f, aVar.f74907f);
    }

    public int hashCode() {
        int i11 = this.f74903b * 31;
        Object obj = this.f74902a;
        return ((((((((i11 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f74904c)) * 31) + ((int) this.f74905d)) * 31) + this.f74906e) * 31) + Arrays.hashCode(this.f74907f);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AdPlaybackState(adsId=");
        sb2.append(this.f74902a);
        sb2.append(", adResumePositionUs=");
        sb2.append(this.f74904c);
        sb2.append(", adGroups=[");
        for (int i11 = 0; i11 < this.f74907f.length; i11++) {
            sb2.append("adGroup(timeUs=");
            sb2.append(this.f74907f[i11].f74909a);
            sb2.append(", ads=[");
            for (int i12 = 0; i12 < this.f74907f[i11].f74912d.length; i12++) {
                sb2.append("ad(state=");
                int i13 = this.f74907f[i11].f74912d[i12];
                if (i13 == 0) {
                    sb2.append('_');
                } else if (i13 == 1) {
                    sb2.append('R');
                } else if (i13 == 2) {
                    sb2.append('S');
                } else if (i13 == 3) {
                    sb2.append('P');
                } else if (i13 != 4) {
                    sb2.append('?');
                } else {
                    sb2.append('!');
                }
                sb2.append(", durationUs=");
                sb2.append(this.f74907f[i11].f74913e[i12]);
                sb2.append(')');
                if (i12 < this.f74907f[i11].f74912d.length - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("])");
            if (i11 < this.f74907f.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }
}
