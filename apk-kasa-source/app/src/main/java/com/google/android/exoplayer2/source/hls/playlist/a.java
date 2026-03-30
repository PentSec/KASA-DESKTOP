package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.source.hls.f;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.upstream.j;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.e0;
import d3.h;
import g3.e;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements HlsPlaylistTracker, Loader.b<j<g3.d>> {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final HlsPlaylistTracker.a f5552w = new HlsPlaylistTracker.a() { // from class: g3.b
        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.a
        public final HlsPlaylistTracker a(f fVar, i iVar, e eVar) {
            return new com.google.android.exoplayer2.source.hls.playlist.a(fVar, iVar, eVar);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f5553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f5555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<Uri, c> f5556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArrayList<HlsPlaylistTracker.b> f5557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f5558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private l.a f5559g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Loader f5560i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private Handler f5561k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private HlsPlaylistTracker.c f5562o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.source.hls.playlist.c f5563p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private Uri f5564q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private d f5565r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5566s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f5567v;

    /* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
    private class b implements HlsPlaylistTracker.b {
        private b() {
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
        public void k() {
            a.this.f5557e.remove(this);
        }

        @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
        public boolean l(Uri url, i.c loadErrorInfo, boolean forceRetry) {
            c cVar;
            if (a.this.f5565r == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                List<c.b> list = ((com.google.android.exoplayer2.source.hls.playlist.c) s0.j(a.this.f5563p)).f5584e;
                int i11 = 0;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    c cVar2 = (c) a.this.f5556d.get(list.get(i12).f5597a);
                    if (cVar2 != null && jElapsedRealtime < cVar2.f5576i) {
                        i11++;
                    }
                }
                i.b bVarB = a.this.f5555c.b(new i.a(1, 0, a.this.f5563p.f5584e.size(), i11), loadErrorInfo);
                if (bVarB != null && bVarB.f6557a == 2 && (cVar = (c) a.this.f5556d.get(url)) != null) {
                    cVar.h(bVarB.f6558b);
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DefaultHlsPlaylistTracker.java */
    final class c implements Loader.b<j<g3.d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f5569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Loader f5570b = new Loader("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.upstream.a f5571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private d f5572d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f5573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f5574f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f5575g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f5576i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f5577k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @Nullable
        private IOException f5578o;

        public c(Uri playlistUrl) {
            this.f5569a = playlistUrl;
            this.f5571c = a.this.f5553a.a(4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean h(long exclusionDurationMs) {
            this.f5576i = SystemClock.elapsedRealtime() + exclusionDurationMs;
            return this.f5569a.equals(a.this.f5564q) && !a.this.L();
        }

        private Uri i() {
            d dVar = this.f5572d;
            if (dVar != null) {
                d.f fVar = dVar.f5621v;
                if (fVar.f5640a != -9223372036854775807L || fVar.f5644e) {
                    Uri.Builder builderBuildUpon = this.f5569a.buildUpon();
                    d dVar2 = this.f5572d;
                    if (dVar2.f5621v.f5644e) {
                        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(dVar2.f5610k + ((long) dVar2.f5617r.size())));
                        d dVar3 = this.f5572d;
                        if (dVar3.f5613n != -9223372036854775807L) {
                            List<d.b> list = dVar3.f5618s;
                            int size = list.size();
                            if (!list.isEmpty() && ((d.b) e0.f(list)).f5623r) {
                                size--;
                            }
                            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    d.f fVar2 = this.f5572d.f5621v;
                    if (fVar2.f5640a != -9223372036854775807L) {
                        builderBuildUpon.appendQueryParameter("_HLS_skip", fVar2.f5641b ? "v2" : "YES");
                    }
                    return builderBuildUpon.build();
                }
            }
            return this.f5569a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(Uri uri) {
            this.f5577k = false;
            n(uri);
        }

        private void n(Uri playlistRequestUri) {
            j jVar = new j(this.f5571c, playlistRequestUri, 4, a.this.f5554b.a(a.this.f5563p, this.f5572d));
            a.this.f5559g.z(new h(jVar.f6563a, jVar.f6564b, this.f5570b.n(jVar, this, a.this.f5555c.d(jVar.f6565c))), jVar.f6565c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(final Uri playlistRequestUri) {
            this.f5576i = 0L;
            if (this.f5577k || this.f5570b.i() || this.f5570b.h()) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime >= this.f5575g) {
                n(playlistRequestUri);
            } else {
                this.f5577k = true;
                a.this.f5561k.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.playlist.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5580a.l(playlistRequestUri);
                    }
                }, this.f5575g - jElapsedRealtime);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(d loadedPlaylist, h loadEventInfo) {
            IOException playlistStuckException;
            boolean z11;
            d dVar = this.f5572d;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f5573e = jElapsedRealtime;
            d dVarG = a.this.G(dVar, loadedPlaylist);
            this.f5572d = dVarG;
            if (dVarG != dVar) {
                this.f5578o = null;
                this.f5574f = jElapsedRealtime;
                a.this.R(this.f5569a, dVarG);
            } else if (!dVarG.f5614o) {
                long size = loadedPlaylist.f5610k + ((long) loadedPlaylist.f5617r.size());
                d dVar2 = this.f5572d;
                if (size < dVar2.f5610k) {
                    playlistStuckException = new HlsPlaylistTracker.PlaylistResetException(this.f5569a);
                    z11 = true;
                } else {
                    playlistStuckException = ((double) (jElapsedRealtime - this.f5574f)) > ((double) com.google.android.exoplayer2.i.e(dVar2.f5612m)) * a.this.f5558f ? new HlsPlaylistTracker.PlaylistStuckException(this.f5569a) : null;
                    z11 = false;
                }
                if (playlistStuckException != null) {
                    this.f5578o = playlistStuckException;
                    a.this.N(this.f5569a, new i.c(loadEventInfo, new d3.i(4), playlistStuckException, 1), z11);
                }
            }
            d dVar3 = this.f5572d;
            this.f5575g = jElapsedRealtime + com.google.android.exoplayer2.i.e(!dVar3.f5621v.f5644e ? dVar3 != dVar ? dVar3.f5612m : dVar3.f5612m / 2 : 0L);
            if (!(this.f5572d.f5613n != -9223372036854775807L || this.f5569a.equals(a.this.f5564q)) || this.f5572d.f5614o) {
                return;
            }
            q(i());
        }

        @Nullable
        public d j() {
            return this.f5572d;
        }

        public boolean k() {
            int i11;
            if (this.f5572d == null) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jMax = Math.max(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, com.google.android.exoplayer2.i.e(this.f5572d.f5620u));
            d dVar = this.f5572d;
            return dVar.f5614o || (i11 = dVar.f5603d) == 2 || i11 == 1 || this.f5573e + jMax > jElapsedRealtime;
        }

        public void m() {
            q(this.f5569a);
        }

        public void r() throws IOException {
            this.f5570b.j();
            IOException iOException = this.f5578o;
            if (iOException != null) {
                throw iOException;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public void o(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released) {
            h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
            a.this.f5555c.c(loadable.f6563a);
            a.this.f5559g.q(hVar, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void p(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs) {
            g3.d dVarE = loadable.e();
            h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
            if (dVarE instanceof d) {
                w((d) dVarE, hVar);
                a.this.f5559g.t(hVar, 4);
            } else {
                this.f5578o = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
                a.this.f5559g.x(hVar, 4, this.f5578o, true);
            }
            a.this.f5555c.c(loadable.f6563a);
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Loader.c s(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount) {
            Loader.c cVarG;
            h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
            boolean z11 = error instanceof HlsPlaylistParser.DeltaUpdateException;
            if ((loadable.f().getQueryParameter("_HLS_msn") != null) || z11) {
                int i11 = error instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) error).responseCode : Integer.MAX_VALUE;
                if (z11 || i11 == 400 || i11 == 503) {
                    this.f5575g = SystemClock.elapsedRealtime();
                    m();
                    ((l.a) s0.j(a.this.f5559g)).x(hVar, loadable.f6565c, error, true);
                    return Loader.f6377f;
                }
            }
            i.c cVar = new i.c(hVar, new d3.i(loadable.f6565c), error, errorCount);
            if (a.this.N(this.f5569a, cVar, false)) {
                long jA = a.this.f5555c.a(cVar);
                cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f6378g;
            } else {
                cVarG = Loader.f6377f;
            }
            boolean zC = true ^ cVarG.c();
            a.this.f5559g.x(hVar, loadable.f6565c, error, zC);
            if (zC) {
                a.this.f5555c.c(loadable.f6563a);
            }
            return cVarG;
        }

        public void x() {
            this.f5570b.l();
        }
    }

    public a(f dataSourceFactory, i loadErrorHandlingPolicy, e playlistParserFactory) {
        this(dataSourceFactory, loadErrorHandlingPolicy, playlistParserFactory, 3.5d);
    }

    private void E(List<Uri> urls) {
        int size = urls.size();
        for (int i11 = 0; i11 < size; i11++) {
            Uri uri = urls.get(i11);
            this.f5556d.put(uri, new c(uri));
        }
    }

    private static d.C0081d F(d oldPlaylist, d loadedPlaylist) {
        int i11 = (int) (loadedPlaylist.f5610k - oldPlaylist.f5610k);
        List<d.C0081d> list = oldPlaylist.f5617r;
        if (i11 < list.size()) {
            return list.get(i11);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d G(@Nullable d oldPlaylist, d loadedPlaylist) {
        return !loadedPlaylist.f(oldPlaylist) ? loadedPlaylist.f5614o ? oldPlaylist.d() : oldPlaylist : loadedPlaylist.c(I(oldPlaylist, loadedPlaylist), H(oldPlaylist, loadedPlaylist));
    }

    private int H(@Nullable d oldPlaylist, d loadedPlaylist) {
        d.C0081d c0081dF;
        if (loadedPlaylist.f5608i) {
            return loadedPlaylist.f5609j;
        }
        d dVar = this.f5565r;
        int i11 = dVar != null ? dVar.f5609j : 0;
        return (oldPlaylist == null || (c0081dF = F(oldPlaylist, loadedPlaylist)) == null) ? i11 : (oldPlaylist.f5609j + c0081dF.f5632d) - loadedPlaylist.f5617r.get(0).f5632d;
    }

    private long I(@Nullable d oldPlaylist, d loadedPlaylist) {
        if (loadedPlaylist.f5615p) {
            return loadedPlaylist.f5607h;
        }
        d dVar = this.f5565r;
        long j11 = dVar != null ? dVar.f5607h : 0L;
        if (oldPlaylist == null) {
            return j11;
        }
        int size = oldPlaylist.f5617r.size();
        d.C0081d c0081dF = F(oldPlaylist, loadedPlaylist);
        return c0081dF != null ? oldPlaylist.f5607h + c0081dF.f5633e : ((long) size) == loadedPlaylist.f5610k - oldPlaylist.f5610k ? oldPlaylist.e() : j11;
    }

    private Uri J(Uri newPrimaryPlaylistUri) {
        d.c cVar;
        d dVar = this.f5565r;
        if (dVar == null || !dVar.f5621v.f5644e || (cVar = dVar.f5619t.get(newPrimaryPlaylistUri)) == null) {
            return newPrimaryPlaylistUri;
        }
        Uri.Builder builderBuildUpon = newPrimaryPlaylistUri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(cVar.f5625b));
        int i11 = cVar.f5626c;
        if (i11 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i11));
        }
        return builderBuildUpon.build();
    }

    private boolean K(Uri playlistUrl) {
        List<c.b> list = this.f5563p.f5584e;
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (playlistUrl.equals(list.get(i11).f5597a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean L() {
        List<c.b> list = this.f5563p.f5584e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = (c) com.google.android.exoplayer2.util.a.e(this.f5556d.get(list.get(i11).f5597a));
            if (jElapsedRealtime > cVar.f5576i) {
                Uri uri = cVar.f5569a;
                this.f5564q = uri;
                cVar.q(J(uri));
                return true;
            }
        }
        return false;
    }

    private void M(Uri url) {
        if (url.equals(this.f5564q) || !K(url)) {
            return;
        }
        d dVar = this.f5565r;
        if (dVar == null || !dVar.f5614o) {
            this.f5564q = url;
            c cVar = this.f5556d.get(url);
            d dVar2 = cVar.f5572d;
            if (dVar2 == null || !dVar2.f5614o) {
                cVar.q(J(url));
            } else {
                this.f5565r = dVar2;
                this.f5562o.f(dVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N(Uri playlistUrl, i.c loadErrorInfo, boolean forceRetry) {
        Iterator<HlsPlaylistTracker.b> it = this.f5557e.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            z11 |= !it.next().l(playlistUrl, loadErrorInfo, forceRetry);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(Uri url, d newSnapshot) {
        if (url.equals(this.f5564q)) {
            if (this.f5565r == null) {
                this.f5566s = !newSnapshot.f5614o;
                this.f5567v = newSnapshot.f5607h;
            }
            this.f5565r = newSnapshot;
            this.f5562o.f(newSnapshot);
        }
        Iterator<HlsPlaylistTracker.b> it = this.f5557e.iterator();
        while (it.hasNext()) {
            it.next().k();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void o(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released) {
        h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
        this.f5555c.c(loadable.f6563a);
        this.f5559g.q(hVar, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void p(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs) {
        g3.d dVarE = loadable.e();
        boolean z11 = dVarE instanceof d;
        com.google.android.exoplayer2.source.hls.playlist.c cVarE = z11 ? com.google.android.exoplayer2.source.hls.playlist.c.e(dVarE.f76318a) : (com.google.android.exoplayer2.source.hls.playlist.c) dVarE;
        this.f5563p = cVarE;
        this.f5564q = cVarE.f5584e.get(0).f5597a;
        this.f5557e.add(new b());
        E(cVarE.f5583d);
        h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
        c cVar = this.f5556d.get(this.f5564q);
        if (z11) {
            cVar.w((d) dVarE, hVar);
        } else {
            cVar.m();
        }
        this.f5555c.c(loadable.f6563a);
        this.f5559g.t(hVar, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public Loader.c s(j<g3.d> loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount) {
        h hVar = new h(loadable.f6563a, loadable.f6564b, loadable.f(), loadable.d(), elapsedRealtimeMs, loadDurationMs, loadable.b());
        long jA = this.f5555c.a(new i.c(hVar, new d3.i(loadable.f6565c), error, errorCount));
        boolean z11 = jA == -9223372036854775807L;
        this.f5559g.x(hVar, loadable.f6565c, error, z11);
        if (z11) {
            this.f5555c.c(loadable.f6563a);
        }
        return z11 ? Loader.f6378g : Loader.g(false, jA);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void a(HlsPlaylistTracker.b listener) {
        this.f5557e.remove(listener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public long b() {
        return this.f5567v;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    public com.google.android.exoplayer2.source.hls.playlist.c c() {
        return this.f5563p;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void d(Uri initialPlaylistUri, l.a eventDispatcher, HlsPlaylistTracker.c primaryPlaylistListener) {
        this.f5561k = s0.w();
        this.f5559g = eventDispatcher;
        this.f5562o = primaryPlaylistListener;
        j jVar = new j(this.f5553a.a(4), initialPlaylistUri, 4, this.f5554b.b());
        com.google.android.exoplayer2.util.a.g(this.f5560i == null);
        Loader loader = new Loader("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f5560i = loader;
        eventDispatcher.z(new h(jVar.f6563a, jVar.f6564b, loader.n(jVar, this, this.f5555c.d(jVar.f6565c))), jVar.f6565c);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void e(Uri url) throws IOException {
        this.f5556d.get(url).r();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void f(Uri url) {
        this.f5556d.get(url).m();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void g(HlsPlaylistTracker.b listener) {
        com.google.android.exoplayer2.util.a.e(listener);
        this.f5557e.add(listener);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean h(Uri url) {
        return this.f5556d.get(url).k();
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean i() {
        return this.f5566s;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public boolean j(Uri playlistUrl, long exclusionDurationMs) {
        if (this.f5556d.get(playlistUrl) != null) {
            return !r2.h(exclusionDurationMs);
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void k() throws IOException {
        Loader loader = this.f5560i;
        if (loader != null) {
            loader.j();
        }
        Uri uri = this.f5564q;
        if (uri != null) {
            e(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    @Nullable
    public d l(Uri url, boolean isForPlayback) {
        d dVarJ = this.f5556d.get(url).j();
        if (dVarJ != null && isForPlayback) {
            M(url);
        }
        return dVarJ;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker
    public void stop() {
        this.f5564q = null;
        this.f5565r = null;
        this.f5563p = null;
        this.f5567v = -9223372036854775807L;
        this.f5560i.l();
        this.f5560i = null;
        Iterator<c> it = this.f5556d.values().iterator();
        while (it.hasNext()) {
            it.next().x();
        }
        this.f5561k.removeCallbacksAndMessages(null);
        this.f5561k = null;
        this.f5556d.clear();
    }

    public a(f dataSourceFactory, i loadErrorHandlingPolicy, e playlistParserFactory, double playlistStuckTargetDurationCoefficient) {
        this.f5553a = dataSourceFactory;
        this.f5554b = playlistParserFactory;
        this.f5555c = loadErrorHandlingPolicy;
        this.f5558f = playlistStuckTargetDurationCoefficient;
        this.f5557e = new CopyOnWriteArrayList<>();
        this.f5556d = new HashMap<>();
        this.f5567v = -9223372036854775807L;
    }
}
