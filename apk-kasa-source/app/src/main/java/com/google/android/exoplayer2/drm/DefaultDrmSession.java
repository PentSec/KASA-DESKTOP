package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.drm.y;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
class DefaultDrmSession implements DrmSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final List<DrmInitData.SchemeData> f4433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f4434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f4436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final HashMap<String, String> f4440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.h<q.a> f4441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f4442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final e0 f4443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final UUID f4444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final e f4445m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f4446n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f4447o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private HandlerThread f4448p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private c f4449q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private x f4450r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private DrmSession.DrmSessionException f4451s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private byte[] f4452t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f4453u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private y.a f4454v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private y.d f4455w;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@Nullable Throwable cause) {
            super(cause);
        }
    }

    public interface a {
        void a(Exception error, boolean thrownByExoMediaDrm);

        void b(DefaultDrmSession session);

        void c();
    }

    public interface b {
        void a(DefaultDrmSession session, int newReferenceCount);

        void b(DefaultDrmSession session, int newReferenceCount);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @GuardedBy("this")
        private boolean f4456a;

        public c(Looper backgroundLooper) {
            super(backgroundLooper);
        }

        private boolean a(Message originalMsg, MediaDrmCallbackException exception) {
            d dVar = (d) originalMsg.obj;
            if (!dVar.f4459b) {
                return false;
            }
            int i11 = dVar.f4462e + 1;
            dVar.f4462e = i11;
            if (i11 > DefaultDrmSession.this.f4442j.d(3)) {
                return false;
            }
            long jA = DefaultDrmSession.this.f4442j.a(new i.c(new d3.h(dVar.f4458a, exception.dataSpec, exception.uriAfterRedirects, exception.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f4460c, exception.bytesLoaded), new d3.i(3), exception.getCause() instanceof IOException ? (IOException) exception.getCause() : new UnexpectedDrmSessionException(exception.getCause()), dVar.f4462e));
            if (jA == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                if (this.f4456a) {
                    return false;
                }
                sendMessageDelayed(Message.obtain(originalMsg), jA);
                return true;
            }
        }

        void b(int what, Object request, boolean allowRetry) {
            obtainMessage(what, new d(d3.h.a(), allowRetry, SystemClock.elapsedRealtime(), request)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f4456a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i11 = message.what;
                if (i11 == 0) {
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    objB = defaultDrmSession.f4443k.b(defaultDrmSession.f4444l, (y.d) dVar.f4461d);
                } else {
                    if (i11 != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession2 = DefaultDrmSession.this;
                    objB = defaultDrmSession2.f4443k.a(defaultDrmSession2.f4444l, (y.a) dVar.f4461d);
                }
            } catch (MediaDrmCallbackException e11) {
                boolean zA = a(message, e11);
                objB = e11;
                if (zA) {
                    return;
                }
            } catch (Exception e12) {
                com.google.android.exoplayer2.util.s.i("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e12);
                objB = e12;
            }
            DefaultDrmSession.this.f4442j.c(dVar.f4458a);
            synchronized (this) {
                if (!this.f4456a) {
                    DefaultDrmSession.this.f4445m.obtainMessage(message.what, Pair.create(dVar.f4461d, objB)).sendToTarget();
                }
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f4459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f4461d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4462e;

        public d(long taskId, boolean allowRetry, long startTimeMs, Object request) {
            this.f4458a = taskId;
            this.f4459b = allowRetry;
            this.f4460c = startTimeMs;
            this.f4461d = request;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Pair pair = (Pair) msg.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i11 = msg.what;
            if (i11 == 0) {
                DefaultDrmSession.this.B(obj, obj2);
            } else {
                if (i11 != 1) {
                    return;
                }
                DefaultDrmSession.this.v(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, y mediaDrm, a provisioningManager, b referenceCountListener, @Nullable List<DrmInitData.SchemeData> schemeDatas, int mode, boolean playClearSamplesWithoutKeys, boolean isPlaceholderSession, @Nullable byte[] offlineLicenseKeySetId, HashMap<String, String> keyRequestParameters, e0 callback, Looper playbackLooper, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy) {
        if (mode == 1 || mode == 3) {
            com.google.android.exoplayer2.util.a.e(offlineLicenseKeySetId);
        }
        this.f4444l = uuid;
        this.f4435c = provisioningManager;
        this.f4436d = referenceCountListener;
        this.f4434b = mediaDrm;
        this.f4437e = mode;
        this.f4438f = playClearSamplesWithoutKeys;
        this.f4439g = isPlaceholderSession;
        if (offlineLicenseKeySetId != null) {
            this.f4453u = offlineLicenseKeySetId;
            this.f4433a = null;
        } else {
            this.f4433a = Collections.unmodifiableList((List) com.google.android.exoplayer2.util.a.e(schemeDatas));
        }
        this.f4440h = keyRequestParameters;
        this.f4443k = callback;
        this.f4441i = new com.google.android.exoplayer2.util.h<>();
        this.f4442j = loadErrorHandlingPolicy;
        this.f4446n = 2;
        this.f4445m = new e(playbackLooper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(Object request, Object response) {
        if (request == this.f4455w) {
            if (this.f4446n == 2 || r()) {
                this.f4455w = null;
                if (response instanceof Exception) {
                    this.f4435c.a((Exception) response, false);
                    return;
                }
                try {
                    this.f4434b.i((byte[]) response);
                    this.f4435c.c();
                } catch (Exception e11) {
                    this.f4435c.a(e11, true);
                }
            }
        }
    }

    private boolean C() {
        if (r()) {
            return true;
        }
        try {
            byte[] bArrD = this.f4434b.d();
            this.f4452t = bArrD;
            this.f4450r = this.f4434b.h(bArrD);
            final int i11 = 3;
            this.f4446n = 3;
            n(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.d
                @Override // com.google.android.exoplayer2.util.g
                public final void accept(Object obj) {
                    ((q.a) obj).k(i11);
                }
            });
            com.google.android.exoplayer2.util.a.e(this.f4452t);
            return true;
        } catch (NotProvisionedException unused) {
            this.f4435c.b(this);
            return false;
        } catch (Exception e11) {
            u(e11, 1);
            return false;
        }
    }

    private void D(byte[] scope, int type, boolean allowRetry) {
        try {
            this.f4454v = this.f4434b.k(scope, this.f4433a, type, this.f4440h);
            ((c) s0.j(this.f4449q)).b(1, com.google.android.exoplayer2.util.a.e(this.f4454v), allowRetry);
        } catch (Exception e11) {
            w(e11, true);
        }
    }

    private boolean F() {
        try {
            this.f4434b.e(this.f4452t, this.f4453u);
            return true;
        } catch (Exception e11) {
            u(e11, 1);
            return false;
        }
    }

    private void n(com.google.android.exoplayer2.util.g<q.a> event) {
        Iterator<q.a> it = this.f4441i.elementSet().iterator();
        while (it.hasNext()) {
            event.accept(it.next());
        }
    }

    private void o(boolean allowRetry) {
        if (this.f4439g) {
            return;
        }
        byte[] bArr = (byte[]) s0.j(this.f4452t);
        int i11 = this.f4437e;
        if (i11 != 0 && i11 != 1) {
            if (i11 == 2) {
                if (this.f4453u == null || F()) {
                    D(bArr, 2, allowRetry);
                    return;
                }
                return;
            }
            if (i11 != 3) {
                return;
            }
            com.google.android.exoplayer2.util.a.e(this.f4453u);
            com.google.android.exoplayer2.util.a.e(this.f4452t);
            D(this.f4453u, 3, allowRetry);
            return;
        }
        if (this.f4453u == null) {
            D(bArr, 1, allowRetry);
            return;
        }
        if (this.f4446n == 4 || F()) {
            long jP = p();
            if (this.f4437e != 0 || jP > 60) {
                if (jP <= 0) {
                    u(new KeysExpiredException(), 2);
                    return;
                } else {
                    this.f4446n = 4;
                    n(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.f
                        @Override // com.google.android.exoplayer2.util.g
                        public final void accept(Object obj) {
                            ((q.a) obj).j();
                        }
                    });
                    return;
                }
            }
            StringBuilder sb2 = new StringBuilder(88);
            sb2.append("Offline license has expired or will expire soon. Remaining seconds: ");
            sb2.append(jP);
            com.google.android.exoplayer2.util.s.b("DefaultDrmSession", sb2.toString());
            D(bArr, 2, allowRetry);
        }
    }

    private long p() {
        if (!com.google.android.exoplayer2.i.f4678d.equals(this.f4444l)) {
            return LocationRequestCompat.PASSIVE_INTERVAL;
        }
        Pair pair = (Pair) com.google.android.exoplayer2.util.a.e(g0.b(this));
        return Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
    }

    private boolean r() {
        int i11 = this.f4446n;
        return i11 == 3 || i11 == 4;
    }

    private void u(final Exception e11, int errorSource) {
        this.f4451s = new DrmSession.DrmSessionException(e11, u.a(e11, errorSource));
        com.google.android.exoplayer2.util.s.d("DefaultDrmSession", "DRM session error", e11);
        n(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.e
            @Override // com.google.android.exoplayer2.util.g
            public final void accept(Object obj) {
                ((q.a) obj).l(e11);
            }
        });
        if (this.f4446n != 4) {
            this.f4446n = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Object request, Object response) {
        if (request == this.f4454v && r()) {
            this.f4454v = null;
            if (response instanceof Exception) {
                w((Exception) response, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) response;
                if (this.f4437e == 3) {
                    this.f4434b.g((byte[]) s0.j(this.f4453u), bArr);
                    n(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.b
                        @Override // com.google.android.exoplayer2.util.g
                        public final void accept(Object obj) {
                            ((q.a) obj).i();
                        }
                    });
                    return;
                }
                byte[] bArrG = this.f4434b.g(this.f4452t, bArr);
                int i11 = this.f4437e;
                if ((i11 == 2 || (i11 == 0 && this.f4453u != null)) && bArrG != null && bArrG.length != 0) {
                    this.f4453u = bArrG;
                }
                this.f4446n = 4;
                n(new com.google.android.exoplayer2.util.g() { // from class: com.google.android.exoplayer2.drm.c
                    @Override // com.google.android.exoplayer2.util.g
                    public final void accept(Object obj) {
                        ((q.a) obj).h();
                    }
                });
            } catch (Exception e11) {
                w(e11, true);
            }
        }
    }

    private void w(Exception e11, boolean thrownByExoMediaDrm) {
        if (e11 instanceof NotProvisionedException) {
            this.f4435c.b(this);
        } else {
            u(e11, thrownByExoMediaDrm ? 1 : 2);
        }
    }

    private void x() {
        if (this.f4437e == 0 && this.f4446n == 4) {
            s0.j(this.f4452t);
            o(false);
        }
    }

    public void A(Exception error, boolean thrownByExoMediaDrm) {
        u(error, thrownByExoMediaDrm ? 1 : 3);
    }

    public void E() {
        this.f4455w = this.f4434b.c();
        ((c) s0.j(this.f4449q)).b(0, com.google.android.exoplayer2.util.a.e(this.f4455w), true);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final DrmSession.DrmSessionException a() {
        if (this.f4446n == 1) {
            return this.f4451s;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void b(@Nullable q.a eventDispatcher) {
        com.google.android.exoplayer2.util.a.g(this.f4447o > 0);
        int i11 = this.f4447o - 1;
        this.f4447o = i11;
        if (i11 == 0) {
            this.f4446n = 0;
            ((e) s0.j(this.f4445m)).removeCallbacksAndMessages(null);
            ((c) s0.j(this.f4449q)).c();
            this.f4449q = null;
            ((HandlerThread) s0.j(this.f4448p)).quit();
            this.f4448p = null;
            this.f4450r = null;
            this.f4451s = null;
            this.f4454v = null;
            this.f4455w = null;
            byte[] bArr = this.f4452t;
            if (bArr != null) {
                this.f4434b.j(bArr);
                this.f4452t = null;
            }
        }
        if (eventDispatcher != null) {
            this.f4441i.b(eventDispatcher);
            if (this.f4441i.count(eventDispatcher) == 0) {
                eventDispatcher.m();
            }
        }
        this.f4436d.a(this, this.f4447o);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean c() {
        return this.f4438f;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public Map<String, String> e() {
        byte[] bArr = this.f4452t;
        if (bArr == null) {
            return null;
        }
        return this.f4434b.b(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void f(@Nullable q.a eventDispatcher) {
        com.google.android.exoplayer2.util.a.g(this.f4447o >= 0);
        if (eventDispatcher != null) {
            this.f4441i.a(eventDispatcher);
        }
        int i11 = this.f4447o + 1;
        this.f4447o = i11;
        if (i11 == 1) {
            com.google.android.exoplayer2.util.a.g(this.f4446n == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f4448p = handlerThread;
            handlerThread.start();
            this.f4449q = new c(this.f4448p.getLooper());
            if (C()) {
                o(true);
            }
        } else if (eventDispatcher != null && r() && this.f4441i.count(eventDispatcher) == 1) {
            eventDispatcher.k(this.f4446n);
        }
        this.f4436d.b(this, this.f4447o);
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final UUID g() {
        return this.f4444l;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public final int getState() {
        return this.f4446n;
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    @Nullable
    public final x h() {
        return this.f4450r;
    }

    public boolean q(byte[] sessionId) {
        return Arrays.equals(this.f4452t, sessionId);
    }

    public void y(int what) {
        if (what != 2) {
            return;
        }
        x();
    }

    public void z() {
        if (C()) {
            o(true);
        }
    }
}
