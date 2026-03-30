package hi;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.i1;
import com.google.android.exoplayer2.o;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.r1;
import com.google.android.exoplayer2.source.d;
import com.google.android.exoplayer2.source.e;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.a;
import com.google.android.exoplayer2.util.j;
import com.tplink.hellotp.features.media.hls.internal.TPPlayerView;
import h2.h1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import s3.l;
import s3.r;

/* JADX INFO: compiled from: HlsPlayerLifecycleHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f77275l = "b";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile b f77276m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f77277n = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f77280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WeakReference<TPPlayerView> f77281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r1 f77282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f77283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private s3.d f77284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f77285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f77286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f77287j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Uri> f77278a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Long> f77279b = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f77288k = true;

    private b() {
    }

    @Nullable
    private k b(Uri uri, c cVar, Handler handler) {
        if (uri == null) {
            return null;
        }
        return cVar.d(uri, new String[1][0], false);
    }

    public static b f() {
        if (f77276m == null) {
            synchronized (f77277n) {
                f77276m = new b();
            }
        }
        return f77276m;
    }

    private boolean q(Long l11) {
        Long l12;
        List<Long> list = this.f77279b;
        return (list == null || list.isEmpty() || l11 == null || (l12 = this.f77279b.get(0)) == null || l11.longValue() >= l12.longValue()) ? false : true;
    }

    public void a(i1.e eVar) {
        r1 r1Var = this.f77282e;
        if (r1Var == null) {
            return;
        }
        r1Var.V(eVar);
    }

    public void c() {
        this.f77286i = -1;
        this.f77287j = -9223372036854775807L;
    }

    public void d() {
        if (this.f77282e != null && j()) {
            this.f77282e.seekTo(this.f77282e.getDuration() - 200);
            r();
        }
    }

    public long e() {
        r1 r1Var = this.f77282e;
        if (r1Var == null) {
            return 0L;
        }
        return r1Var.getCurrentPosition();
    }

    public boolean g() {
        r1 r1Var = this.f77282e;
        return r1Var != null && r1Var.v();
    }

    public boolean h() {
        r1 r1Var = this.f77282e;
        return r1Var != null && r1Var.getPlaybackState() == 4;
    }

    public boolean i() {
        r1 r1Var = this.f77282e;
        return r1Var != null && r1Var.getPlaybackState() == 3;
    }

    public boolean j() {
        r1 r1Var = this.f77282e;
        return r1Var != null && r1Var.getDuration() > 0 && this.f77282e.getCurrentPosition() >= this.f77282e.getDuration();
    }

    public boolean k() {
        return this.f77288k;
    }

    public void l(@Nullable Context context, @Nullable Uri uri, @Nullable TPPlayerView tPPlayerView, @Nullable Long l11, Handler handler, boolean z11) {
        if (context == null || uri == null || tPPlayerView == null) {
            return;
        }
        if (this.f77280c == null) {
            this.f77280c = new d(new k[0]);
        }
        if (!uri.equals(this.f77283f) || this.f77282e == null) {
            Log.d(f77275l, "preparePlayerForUri() - new media");
            this.f77283f = uri;
            int iIndexOf = this.f77278a.indexOf(uri);
            if (iIndexOf == -1) {
                if (this.f77284g == null) {
                    this.f77284g = new l.b(context).a();
                }
                if (this.f77282e == null) {
                    DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(context, new a.b());
                    this.f77285h = new j(defaultTrackSelector);
                    this.f77282e = new r1.b(context, new o(context, 0), defaultTrackSelector, new e(context), new com.tplink.hellotp.features.media.hls.internal.a(), this.f77284g, new h1(com.google.android.exoplayer2.util.c.f6583a)).z();
                }
                k kVarB = b(this.f77283f, new c(context, (r) this.f77284g), handler);
                if (kVarB != null) {
                    boolean zQ = q(l11);
                    if (z11) {
                        this.f77280c.S();
                        this.f77278a.clear();
                        this.f77279b.clear();
                    }
                    if (zQ) {
                        this.f77280c.M(0, kVarB);
                        this.f77278a.add(0, uri);
                        this.f77279b.add(0, l11);
                    } else {
                        this.f77280c.N(kVarB);
                        this.f77278a.add(uri);
                        this.f77279b.add(l11);
                    }
                    this.f77282e.m1(this.f77280c);
                    this.f77282e.Q(zQ ? 0 : this.f77280c.e0() - 1, 0L);
                }
            } else {
                boolean z12 = this.f77286i != -1;
                if (this.f77280c.a0(iIndexOf) != null) {
                    this.f77282e.n1(this.f77280c, !z12, false);
                    this.f77282e.Q(iIndexOf, this.f77287j);
                }
            }
            p(true);
        }
        this.f77282e.x1(q1.f5103d);
        this.f77282e.X0(this.f77285h);
        WeakReference<TPPlayerView> weakReference = this.f77281d;
        TPPlayerView.D(this.f77282e, weakReference != null ? weakReference.get() : null, tPPlayerView);
        this.f77281d = new WeakReference<>(tPPlayerView);
    }

    public void m() {
        if (this.f77282e != null) {
            c();
            this.f77282e.release();
            this.f77285h = null;
        }
        this.f77282e = null;
        this.f77280c = null;
        this.f77278a.clear();
        this.f77279b.clear();
    }

    public void n(long j11) {
        r1 r1Var = this.f77282e;
        if (r1Var == null) {
            return;
        }
        r1Var.seekTo(j11);
    }

    public void o(boolean z11) {
        r1 r1Var = this.f77282e;
        if (r1Var == null) {
            return;
        }
        r1Var.I(z11);
    }

    public void p(boolean z11) {
        this.f77288k = z11;
    }

    public void r() {
        this.f77286i = this.f77282e.G();
        this.f77287j = this.f77282e.F() ? Math.max(0L, this.f77282e.getCurrentPosition()) : -9223372036854775807L;
    }
}
