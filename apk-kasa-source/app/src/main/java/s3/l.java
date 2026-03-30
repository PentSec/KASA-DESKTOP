package s3;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.util.j0;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.z;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import s3.d;

/* JADX INFO: compiled from: DefaultBandwidthMeter.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d, r {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ImmutableListMultimap<String, Integer> f88640p = k();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final ImmutableList<Long> f88641q = ImmutableList.of(6200000L, 3900000L, 2300000L, 1300000L, 620000L);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ImmutableList<Long> f88642r = ImmutableList.of(248000L, 160000L, 142000L, 127000L, 113000L);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ImmutableList<Long> f88643s = ImmutableList.of(2200000L, 1300000L, 950000L, 760000L, 520000L);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final ImmutableList<Long> f88644t = ImmutableList.of(4400000L, 2300000L, 1500000L, 1100000L, 640000L);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final ImmutableList<Long> f88645u = ImmutableList.of(10000000L, 7200000L, 5000000L, 2700000L, 1600000L);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final ImmutableList<Long> f88646v = ImmutableList.of(2600000L, 2200000L, 2000000L, 1500000L, 470000L);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static l f88647w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableMap<Integer, Long> f88648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.C0718a f88649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j0 f88650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f88651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f88652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f88653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f88654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f88655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f88656i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f88657j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f88658k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f88659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f88660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f88661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f88662o;

    /* JADX INFO: compiled from: DefaultBandwidthMeter.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Context f88663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Integer, Long> f88664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f88665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private com.google.android.exoplayer2.util.c f88666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f88667e;

        public b(Context context) {
            this.f88663a = context == null ? null : context.getApplicationContext();
            this.f88664b = c(s0.J(context));
            this.f88665c = PlaybackException.ERROR_CODE_IO_UNSPECIFIED;
            this.f88666d = com.google.android.exoplayer2.util.c.f6583a;
            this.f88667e = true;
        }

        private static ImmutableList<Integer> b(String countryCode) {
            ImmutableList<Integer> immutableList = l.f88640p.get(countryCode);
            return immutableList.isEmpty() ? ImmutableList.of(2, 2, 2, 2, 2, 2) : immutableList;
        }

        private static Map<Integer, Long> c(String countryCode) {
            ImmutableList<Integer> immutableListB = b(countryCode);
            HashMap map = new HashMap(8);
            map.put(0, 1000000L);
            ImmutableList<Long> immutableList = l.f88641q;
            map.put(2, immutableList.get(immutableListB.get(0).intValue()));
            map.put(3, l.f88642r.get(immutableListB.get(1).intValue()));
            map.put(4, l.f88643s.get(immutableListB.get(2).intValue()));
            map.put(5, l.f88644t.get(immutableListB.get(3).intValue()));
            map.put(10, l.f88645u.get(immutableListB.get(4).intValue()));
            map.put(9, l.f88646v.get(immutableListB.get(5).intValue()));
            map.put(7, immutableList.get(immutableListB.get(0).intValue()));
            return map;
        }

        public l a() {
            return new l(this.f88663a, this.f88664b, this.f88665c, this.f88666d, this.f88667e);
        }
    }

    private static ImmutableListMultimap<String, Integer> k() {
        return ImmutableListMultimap.builder().m("AD", 1, 2, 0, 0, 2, 2).m("AE", 1, 4, 4, 4, 2, 2).m("AF", 4, 4, 3, 4, 2, 2).m("AG", 4, 2, 1, 4, 2, 2).m("AI", 1, 2, 2, 2, 2, 2).m("AL", 1, 1, 1, 1, 2, 2).m("AM", 2, 2, 1, 3, 2, 2).m("AO", 3, 4, 3, 1, 2, 2).m("AR", 2, 4, 2, 1, 2, 2).m("AS", 2, 2, 3, 3, 2, 2).m("AT", 0, 1, 0, 0, 0, 2).m("AU", 0, 2, 0, 1, 1, 2).m("AW", 1, 2, 0, 4, 2, 2).m("AX", 0, 2, 2, 2, 2, 2).m("AZ", 3, 3, 3, 4, 4, 2).m("BA", 1, 1, 0, 1, 2, 2).m("BB", 0, 2, 0, 0, 2, 2).m("BD", 2, 0, 3, 3, 2, 2).m("BE", 0, 0, 2, 3, 2, 2).m("BF", 4, 4, 4, 2, 2, 2).m("BG", 0, 1, 0, 0, 2, 2).m("BH", 1, 0, 2, 4, 2, 2).m("BI", 4, 4, 4, 4, 2, 2).m("BJ", 4, 4, 4, 4, 2, 2).m("BL", 1, 2, 2, 2, 2, 2).m("BM", 0, 2, 0, 0, 2, 2).m("BN", 3, 2, 1, 0, 2, 2).m("BO", 1, 2, 4, 2, 2, 2).m("BQ", 1, 2, 1, 2, 2, 2).m("BR", 2, 4, 3, 2, 2, 2).m("BS", 2, 2, 1, 3, 2, 2).m("BT", 3, 0, 3, 2, 2, 2).m("BW", 3, 4, 1, 1, 2, 2).m("BY", 1, 1, 1, 2, 2, 2).m("BZ", 2, 2, 2, 2, 2, 2).m("CA", 0, 3, 1, 2, 4, 2).m("CD", 4, 2, 2, 1, 2, 2).m("CF", 4, 2, 3, 2, 2, 2).m("CG", 3, 4, 2, 2, 2, 2).m("CH", 0, 0, 0, 0, 1, 2).m("CI", 3, 3, 3, 3, 2, 2).m("CK", 2, 2, 3, 0, 2, 2).m("CL", 1, 1, 2, 2, 2, 2).m("CM", 3, 4, 3, 2, 2, 2).m("CN", 2, 2, 2, 1, 3, 2).m("CO", 2, 3, 4, 2, 2, 2).m("CR", 2, 3, 4, 4, 2, 2).m("CU", 4, 4, 2, 2, 2, 2).m("CV", 2, 3, 1, 0, 2, 2).m("CW", 1, 2, 0, 0, 2, 2).m("CY", 1, 1, 0, 0, 2, 2).m("CZ", 0, 1, 0, 0, 1, 2).m("DE", 0, 0, 1, 1, 0, 2).m("DJ", 4, 0, 4, 4, 2, 2).m("DK", 0, 0, 1, 0, 0, 2).m("DM", 1, 2, 2, 2, 2, 2).m("DO", 3, 4, 4, 4, 2, 2).m("DZ", 3, 3, 4, 4, 2, 4).m("EC", 2, 4, 3, 1, 2, 2).m("EE", 0, 1, 0, 0, 2, 2).m("EG", 3, 4, 3, 3, 2, 2).m("EH", 2, 2, 2, 2, 2, 2).m("ER", 4, 2, 2, 2, 2, 2).m("ES", 0, 1, 1, 1, 2, 2).m("ET", 4, 4, 4, 1, 2, 2).m("FI", 0, 0, 0, 0, 0, 2).m("FJ", 3, 0, 2, 3, 2, 2).m("FK", 4, 2, 2, 2, 2, 2).m("FM", 3, 2, 4, 4, 2, 2).m("FO", 1, 2, 0, 1, 2, 2).m("FR", 1, 1, 2, 0, 1, 2).m("GA", 3, 4, 1, 1, 2, 2).m("GB", 0, 0, 1, 1, 1, 2).m("GD", 1, 2, 2, 2, 2, 2).m("GE", 1, 1, 1, 2, 2, 2).m("GF", 2, 2, 2, 3, 2, 2).m("GG", 1, 2, 0, 0, 2, 2).m("GH", 3, 1, 3, 2, 2, 2).m("GI", 0, 2, 0, 0, 2, 2).m("GL", 1, 2, 0, 0, 2, 2).m("GM", 4, 3, 2, 4, 2, 2).m("GN", 4, 3, 4, 2, 2, 2).m("GP", 2, 1, 2, 3, 2, 2).m("GQ", 4, 2, 2, 4, 2, 2).m("GR", 1, 2, 0, 0, 2, 2).m("GT", 3, 2, 3, 1, 2, 2).m("GU", 1, 2, 3, 4, 2, 2).m("GW", 4, 4, 4, 4, 2, 2).m("GY", 3, 3, 3, 4, 2, 2).m("HK", 0, 1, 2, 3, 2, 0).m("HN", 3, 1, 3, 3, 2, 2).m("HR", 1, 1, 0, 0, 3, 2).m("HT", 4, 4, 4, 4, 2, 2).m("HU", 0, 0, 0, 0, 0, 2).m("ID", 3, 2, 3, 3, 2, 2).m("IE", 0, 0, 1, 1, 3, 2).m("IL", 1, 0, 2, 3, 4, 2).m("IM", 0, 2, 0, 1, 2, 2).m("IN", 2, 1, 3, 3, 2, 2).m("IO", 4, 2, 2, 4, 2, 2).m("IQ", 3, 3, 4, 4, 2, 2).m("IR", 3, 2, 3, 2, 2, 2).m("IS", 0, 2, 0, 0, 2, 2).m("IT", 0, 4, 0, 1, 2, 2).m("JE", 2, 2, 1, 2, 2, 2).m("JM", 3, 3, 4, 4, 2, 2).m("JO", 2, 2, 1, 1, 2, 2).m("JP", 0, 0, 0, 0, 2, 1).m("KE", 3, 4, 2, 2, 2, 2).m("KG", 2, 0, 1, 1, 2, 2).m("KH", 1, 0, 4, 3, 2, 2).m("KI", 4, 2, 4, 3, 2, 2).m("KM", 4, 3, 2, 3, 2, 2).m("KN", 1, 2, 2, 2, 2, 2).m("KP", 4, 2, 2, 2, 2, 2).m("KR", 0, 0, 1, 3, 1, 2).m("KW", 1, 3, 1, 1, 1, 2).m("KY", 1, 2, 0, 2, 2, 2).m("KZ", 2, 2, 2, 3, 2, 2).m("LA", 1, 2, 1, 1, 2, 2).m("LB", 3, 2, 0, 0, 2, 2).m("LC", 1, 2, 0, 0, 2, 2).m("LI", 0, 2, 2, 2, 2, 2).m("LK", 2, 0, 2, 3, 2, 2).m("LR", 3, 4, 4, 3, 2, 2).m("LS", 3, 3, 2, 3, 2, 2).m("LT", 0, 0, 0, 0, 2, 2).m("LU", 1, 0, 1, 1, 2, 2).m("LV", 0, 0, 0, 0, 2, 2).m("LY", 4, 2, 4, 3, 2, 2).m("MA", 3, 2, 2, 1, 2, 2).m("MC", 0, 2, 0, 0, 2, 2).m("MD", 1, 2, 0, 0, 2, 2).m("ME", 1, 2, 0, 1, 2, 2).m("MF", 2, 2, 1, 1, 2, 2).m("MG", 3, 4, 2, 2, 2, 2).m("MH", 4, 2, 2, 4, 2, 2).m("MK", 1, 1, 0, 0, 2, 2).m("ML", 4, 4, 2, 2, 2, 2).m("MM", 2, 3, 3, 3, 2, 2).m("MN", 2, 4, 2, 2, 2, 2).m("MO", 0, 2, 4, 4, 2, 2).m("MP", 0, 2, 2, 2, 2, 2).m("MQ", 2, 2, 2, 3, 2, 2).m("MR", 3, 0, 4, 3, 2, 2).m("MS", 1, 2, 2, 2, 2, 2).m("MT", 0, 2, 0, 0, 2, 2).m("MU", 2, 1, 1, 2, 2, 2).m("MV", 4, 3, 2, 4, 2, 2).m("MW", 4, 2, 1, 0, 2, 2).m("MX", 2, 4, 4, 4, 4, 2).m("MY", 1, 0, 3, 2, 2, 2).m("MZ", 3, 3, 2, 1, 2, 2).m("NA", 4, 3, 3, 2, 2, 2).m("NC", 3, 0, 4, 4, 2, 2).m("NE", 4, 4, 4, 4, 2, 2).m("NF", 2, 2, 2, 2, 2, 2).m("NG", 3, 3, 2, 3, 2, 2).m("NI", 2, 1, 4, 4, 2, 2).m("NL", 0, 2, 3, 2, 0, 2).m("NO", 0, 1, 2, 0, 0, 2).m("NP", 2, 0, 4, 2, 2, 2).m("NR", 3, 2, 3, 1, 2, 2).m("NU", 4, 2, 2, 2, 2, 2).m("NZ", 0, 2, 1, 2, 4, 2).m("OM", 2, 2, 1, 3, 3, 2).m("PA", 1, 3, 3, 3, 2, 2).m("PE", 2, 3, 4, 4, 2, 2).m("PF", 2, 2, 2, 1, 2, 2).m("PG", 4, 4, 3, 2, 2, 2).m("PH", 2, 1, 3, 3, 3, 2).m("PK", 3, 2, 3, 3, 2, 2).m("PL", 1, 0, 1, 2, 3, 2).m("PM", 0, 2, 2, 2, 2, 2).m("PR", 2, 1, 2, 2, 4, 3).m("PS", 3, 3, 2, 2, 2, 2).m("PT", 0, 1, 1, 0, 2, 2).m("PW", 1, 2, 4, 1, 2, 2).m("PY", 2, 0, 3, 2, 2, 2).m("QA", 2, 3, 1, 2, 3, 2).m("RE", 1, 0, 2, 2, 2, 2).m("RO", 0, 1, 0, 1, 0, 2).m("RS", 1, 2, 0, 0, 2, 2).m("RU", 0, 1, 0, 1, 4, 2).m("RW", 3, 3, 3, 1, 2, 2).m("SA", 2, 2, 2, 1, 1, 2).m("SB", 4, 2, 3, 2, 2, 2).m("SC", 4, 2, 1, 3, 2, 2).m("SD", 4, 4, 4, 4, 2, 2).m("SE", 0, 0, 0, 0, 0, 2).m("SG", 1, 0, 1, 2, 3, 2).m("SH", 4, 2, 2, 2, 2, 2).m("SI", 0, 0, 0, 0, 2, 2).m("SJ", 2, 2, 2, 2, 2, 2).m("SK", 0, 1, 0, 0, 2, 2).m("SL", 4, 3, 4, 0, 2, 2).m("SM", 0, 2, 2, 2, 2, 2).m("SN", 4, 4, 4, 4, 2, 2).m("SO", 3, 3, 3, 4, 2, 2).m("SR", 3, 2, 2, 2, 2, 2).m("SS", 4, 4, 3, 3, 2, 2).m("ST", 2, 2, 1, 2, 2, 2).m("SV", 2, 1, 4, 3, 2, 2).m("SX", 2, 2, 1, 0, 2, 2).m("SY", 4, 3, 3, 2, 2, 2).m("SZ", 3, 3, 2, 4, 2, 2).m("TC", 2, 2, 2, 0, 2, 2).m("TD", 4, 3, 4, 4, 2, 2).m("TG", 3, 2, 2, 4, 2, 2).m("TH", 0, 3, 2, 3, 2, 2).m("TJ", 4, 4, 4, 4, 2, 2).m("TL", 4, 0, 4, 4, 2, 2).m("TM", 4, 2, 4, 3, 2, 2).m("TN", 2, 1, 1, 2, 2, 2).m("TO", 3, 3, 4, 3, 2, 2).m("TR", 1, 2, 1, 1, 2, 2).m("TT", 1, 4, 0, 1, 2, 2).m("TV", 3, 2, 2, 4, 2, 2).m("TW", 0, 0, 0, 0, 1, 0).m("TZ", 3, 3, 3, 2, 2, 2).m("UA", 0, 3, 1, 1, 2, 2).m("UG", 3, 2, 3, 3, 2, 2).m("US", 1, 1, 2, 2, 4, 2).m("UY", 2, 2, 1, 1, 2, 2).m("UZ", 2, 1, 3, 4, 2, 2).m("VC", 1, 2, 2, 2, 2, 2).m("VE", 4, 4, 4, 4, 2, 2).m("VG", 2, 2, 1, 1, 2, 2).m("VI", 1, 2, 1, 2, 2, 2).m("VN", 0, 1, 3, 4, 2, 2).m("VU", 4, 0, 3, 1, 2, 2).m("WF", 4, 2, 2, 4, 2, 2).m("WS", 3, 1, 3, 1, 2, 2).m("XK", 0, 1, 1, 0, 2, 2).m("YE", 4, 4, 4, 3, 2, 2).m("YT", 4, 2, 2, 3, 2, 2).m("ZA", 3, 3, 2, 1, 2, 2).m("ZM", 3, 2, 3, 3, 2, 2).m("ZW", 3, 2, 4, 3, 2, 2).h();
    }

    private long l(int networkType) {
        Long l11 = this.f88648a.get(Integer.valueOf(networkType));
        if (l11 == null) {
            l11 = this.f88648a.get(0);
        }
        if (l11 == null) {
            l11 = 1000000L;
        }
        return l11.longValue();
    }

    public static synchronized l m(Context context) {
        if (f88647w == null) {
            f88647w = new b(context).a();
        }
        return f88647w;
    }

    private static boolean n(com.google.android.exoplayer2.upstream.b dataSpec, boolean isNetwork) {
        return isNetwork && !dataSpec.d(8);
    }

    private void o(int elapsedMs, long bytesTransferred, long bitrateEstimate) {
        if (elapsedMs == 0 && bytesTransferred == 0 && bitrateEstimate == this.f88660m) {
            return;
        }
        this.f88660m = bitrateEstimate;
        this.f88649b.c(elapsedMs, bytesTransferred, bitrateEstimate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p(int networkType) {
        int i11 = this.f88656i;
        if (i11 == 0 || this.f88652e) {
            if (this.f88661n) {
                networkType = this.f88662o;
            }
            if (i11 == networkType) {
                return;
            }
            this.f88656i = networkType;
            if (networkType != 1 && networkType != 0 && networkType != 8) {
                this.f88659l = l(networkType);
                long jElapsedRealtime = this.f88651d.elapsedRealtime();
                o(this.f88653f > 0 ? (int) (jElapsedRealtime - this.f88654g) : 0, this.f88655h, this.f88659l);
                this.f88654g = jElapsedRealtime;
                this.f88655h = 0L;
                this.f88658k = 0L;
                this.f88657j = 0L;
                this.f88650c.i();
            }
        }
    }

    @Override // s3.r
    public synchronized void a(com.google.android.exoplayer2.upstream.a source, com.google.android.exoplayer2.upstream.b dataSpec, boolean isNetwork) {
        if (n(dataSpec, isNetwork)) {
            com.google.android.exoplayer2.util.a.g(this.f88653f > 0);
            long jElapsedRealtime = this.f88651d.elapsedRealtime();
            int i11 = (int) (jElapsedRealtime - this.f88654g);
            this.f88657j += (long) i11;
            long j11 = this.f88658k;
            long j12 = this.f88655h;
            this.f88658k = j11 + j12;
            if (i11 > 0) {
                this.f88650c.c((int) Math.sqrt(j12), (j12 * 8000.0f) / i11);
                if (this.f88657j >= 2000 || this.f88658k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                    this.f88659l = (long) this.f88650c.f(0.5f);
                }
                o(i11, this.f88655h, this.f88659l);
                this.f88654g = jElapsedRealtime;
                this.f88655h = 0L;
            }
            this.f88653f--;
        }
    }

    @Override // s3.d
    public synchronized long b() {
        return this.f88659l;
    }

    @Override // s3.r
    public synchronized void c(com.google.android.exoplayer2.upstream.a source, com.google.android.exoplayer2.upstream.b dataSpec, boolean isNetwork, int bytesTransferred) {
        if (n(dataSpec, isNetwork)) {
            this.f88655h += (long) bytesTransferred;
        }
    }

    @Override // s3.r
    public synchronized void d(com.google.android.exoplayer2.upstream.a source, com.google.android.exoplayer2.upstream.b dataSpec, boolean isNetwork) {
        if (n(dataSpec, isNetwork)) {
            if (this.f88653f == 0) {
                this.f88654g = this.f88651d.elapsedRealtime();
            }
            this.f88653f++;
        }
    }

    @Override // s3.d
    public void e(d.a eventListener) {
        this.f88649b.e(eventListener);
    }

    @Override // s3.d
    public void h(Handler eventHandler, d.a eventListener) {
        com.google.android.exoplayer2.util.a.e(eventHandler);
        com.google.android.exoplayer2.util.a.e(eventListener);
        this.f88649b.b(eventHandler, eventListener);
    }

    private l(@Nullable Context context, Map<Integer, Long> initialBitrateEstimates, int maxWeight, com.google.android.exoplayer2.util.c clock, boolean resetOnNetworkTypeChange) {
        this.f88648a = ImmutableMap.copyOf((Map) initialBitrateEstimates);
        this.f88649b = new d.a.C0718a();
        this.f88650c = new j0(maxWeight);
        this.f88651d = clock;
        this.f88652e = resetOnNetworkTypeChange;
        if (context == null) {
            this.f88656i = 0;
            this.f88659l = l(0);
            return;
        }
        z zVarD = z.d(context);
        int iF = zVarD.f();
        this.f88656i = iF;
        this.f88659l = l(iF);
        zVarD.i(new z.c() { // from class: s3.k
            @Override // com.google.android.exoplayer2.util.z.c
            public final void a(int i11) {
                this.f88639a.p(i11);
            }
        });
    }

    @Override // s3.d
    public r g() {
        return this;
    }

    @Override // s3.r
    public void i(com.google.android.exoplayer2.upstream.a source, com.google.android.exoplayer2.upstream.b dataSpec, boolean isNetwork) {
    }
}
