package com.google.android.exoplayer2.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.work.PeriodicWorkRequest;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.drm.DefaultDrmSession;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.drm.r;
import com.google.android.exoplayer2.drm.y;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import com.google.common.collect.g1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(18)
public class DefaultDrmSessionManager implements r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UUID f4464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y.c f4465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f4466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<String, String> f4467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f4468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f4469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f4470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f f4471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f4472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final g f4473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f4474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<DefaultDrmSession> f4475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<e> f4476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set<DefaultDrmSession> f4477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private y f4479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private DefaultDrmSession f4480s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private DefaultDrmSession f4481t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Looper f4482u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Handler f4483v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f4484w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private byte[] f4485x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    volatile d f4486y;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            String strValueOf = String.valueOf(uuid);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 29);
            sb2.append("Media does not support uuid: ");
            sb2.append(strValueOf);
            super(sb2.toString());
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4490d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4492f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f4487a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f4488b = com.google.android.exoplayer2.i.f4678d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private y.c f4489c = c0.f4515d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f4493g = new com.google.android.exoplayer2.upstream.g();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f4491e = new int[0];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f4494h = PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS;

        public DefaultDrmSessionManager a(e0 mediaDrmCallback) {
            return new DefaultDrmSessionManager(this.f4488b, this.f4489c, mediaDrmCallback, this.f4487a, this.f4490d, this.f4491e, this.f4492f, this.f4493g, this.f4494h);
        }

        public b b(boolean multiSession) {
            this.f4490d = multiSession;
            return this;
        }

        public b c(boolean playClearSamplesWithoutKeys) {
            this.f4492f = playClearSamplesWithoutKeys;
            return this;
        }

        public b d(int... useDrmSessionsForClearContentTrackTypes) {
            for (int i11 : useDrmSessionsForClearContentTrackTypes) {
                boolean z11 = true;
                if (i11 != 2 && i11 != 1) {
                    z11 = false;
                }
                com.google.android.exoplayer2.util.a.a(z11);
            }
            this.f4491e = (int[]) useDrmSessionsForClearContentTrackTypes.clone();
            return this;
        }

        public b e(UUID uuid, y.c exoMediaDrmProvider) {
            this.f4488b = (UUID) com.google.android.exoplayer2.util.a.e(uuid);
            this.f4489c = (y.c) com.google.android.exoplayer2.util.a.e(exoMediaDrmProvider);
            return this;
        }
    }

    private class c implements y.b {
        private c() {
        }

        @Override // com.google.android.exoplayer2.drm.y.b
        public void a(y md2, @Nullable byte[] sessionId, int event, int extra, @Nullable byte[] data) {
            ((d) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4486y)).obtainMessage(event, sessionId).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            byte[] bArr = (byte[]) msg.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f4475n) {
                if (defaultDrmSession.q(bArr)) {
                    defaultDrmSession.y(msg.what);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class e implements r.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final q.a f4497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private DrmSession f4498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4499d;

        public e(@Nullable q.a eventDispatcher) {
            this.f4497b = eventDispatcher;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(Format format) {
            if (DefaultDrmSessionManager.this.f4478q == 0 || this.f4499d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            this.f4498c = defaultDrmSessionManager.r((Looper) com.google.android.exoplayer2.util.a.e(defaultDrmSessionManager.f4482u), this.f4497b, format, false);
            DefaultDrmSessionManager.this.f4476o.add(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            if (this.f4499d) {
                return;
            }
            DrmSession drmSession = this.f4498c;
            if (drmSession != null) {
                drmSession.b(this.f4497b);
            }
            DefaultDrmSessionManager.this.f4476o.remove(this);
            this.f4499d = true;
        }

        public void e(final Format format) {
            ((Handler) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4483v)).post(new Runnable() { // from class: com.google.android.exoplayer2.drm.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4526a.f(format);
                }
            });
        }

        @Override // com.google.android.exoplayer2.drm.r.b
        public void release() {
            s0.B0((Handler) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4483v), new Runnable() { // from class: com.google.android.exoplayer2.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4525a.g();
                }
            });
        }
    }

    private class f implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DefaultDrmSession> f4501a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private DefaultDrmSession f4502b;

        public f(final DefaultDrmSessionManager this$0) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void a(Exception error, boolean thrownByExoMediaDrm) {
            this.f4502b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f4501a);
            this.f4501a.clear();
            g1 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).A(error, thrownByExoMediaDrm);
            }
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void b(DefaultDrmSession session) {
            this.f4501a.add(session);
            if (this.f4502b != null) {
                return;
            }
            this.f4502b = session;
            session.E();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.a
        public void c() {
            this.f4502b = null;
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) this.f4501a);
            this.f4501a.clear();
            g1 it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).z();
            }
        }

        public void d(DefaultDrmSession session) {
            this.f4501a.remove(session);
            if (this.f4502b == session) {
                this.f4502b = null;
                if (this.f4501a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f4501a.iterator().next();
                this.f4502b = next;
                next.E();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g implements DefaultDrmSession.b {
        private g() {
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void a(final DefaultDrmSession session, int newReferenceCount) {
            if (newReferenceCount == 1 && DefaultDrmSessionManager.this.f4478q > 0 && DefaultDrmSessionManager.this.f4474m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f4477p.add(session);
                ((Handler) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4483v)).postAtTime(new Runnable() { // from class: com.google.android.exoplayer2.drm.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        session.b(null);
                    }
                }, session, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f4474m);
            } else if (newReferenceCount == 0) {
                DefaultDrmSessionManager.this.f4475n.remove(session);
                if (DefaultDrmSessionManager.this.f4480s == session) {
                    DefaultDrmSessionManager.this.f4480s = null;
                }
                if (DefaultDrmSessionManager.this.f4481t == session) {
                    DefaultDrmSessionManager.this.f4481t = null;
                }
                DefaultDrmSessionManager.this.f4471j.d(session);
                if (DefaultDrmSessionManager.this.f4474m != -9223372036854775807L) {
                    ((Handler) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4483v)).removeCallbacksAndMessages(session);
                    DefaultDrmSessionManager.this.f4477p.remove(session);
                }
            }
            DefaultDrmSessionManager.this.A();
        }

        @Override // com.google.android.exoplayer2.drm.DefaultDrmSession.b
        public void b(DefaultDrmSession session, int newReferenceCount) {
            if (DefaultDrmSessionManager.this.f4474m != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f4477p.remove(session);
                ((Handler) com.google.android.exoplayer2.util.a.e(DefaultDrmSessionManager.this.f4483v)).removeCallbacksAndMessages(session);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        if (this.f4479r != null && this.f4478q == 0 && this.f4475n.isEmpty() && this.f4476o.isEmpty()) {
            ((y) com.google.android.exoplayer2.util.a.e(this.f4479r)).release();
            this.f4479r = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B() {
        g1 it = ImmutableSet.copyOf((Collection) this.f4476o).iterator();
        while (it.hasNext()) {
            ((e) it.next()).release();
        }
    }

    private void D(DrmSession session, @Nullable q.a eventDispatcher) {
        session.b(eventDispatcher);
        if (this.f4474m != -9223372036854775807L) {
            session.b(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Nullable
    public DrmSession r(Looper looper, @Nullable q.a aVar, Format format, boolean z11) {
        List<DrmInitData.SchemeData> listW;
        z(looper);
        DrmInitData drmInitData = format.f4041v;
        if (drmInitData == null) {
            return y(com.google.android.exoplayer2.util.w.k(format.f4038q), z11);
        }
        DefaultDrmSession defaultDrmSessionV = null;
        byte b11 = 0;
        if (this.f4485x == null) {
            listW = w((DrmInitData) com.google.android.exoplayer2.util.a.e(drmInitData), this.f4464c, false);
            if (listW.isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f4464c);
                com.google.android.exoplayer2.util.s.d("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new w(new DrmSession.DrmSessionException(missingSchemeDataException, PlaybackException.ERROR_CODE_DRM_CONTENT_ERROR));
            }
        } else {
            listW = null;
        }
        if (this.f4468g) {
            Iterator<DefaultDrmSession> it = this.f4475n.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (s0.c(next.f4433a, listW)) {
                    defaultDrmSessionV = next;
                    break;
                }
            }
        } else {
            defaultDrmSessionV = this.f4481t;
        }
        if (defaultDrmSessionV == null) {
            defaultDrmSessionV = v(listW, false, aVar, z11);
            if (!this.f4468g) {
                this.f4481t = defaultDrmSessionV;
            }
            this.f4475n.add(defaultDrmSessionV);
        } else {
            defaultDrmSessionV.f(aVar);
        }
        return defaultDrmSessionV;
    }

    private static boolean s(DrmSession session) {
        return session.getState() == 1 && (s0.f6669a < 19 || (((DrmSession.DrmSessionException) com.google.android.exoplayer2.util.a.e(session.a())).getCause() instanceof ResourceBusyException));
    }

    private boolean t(DrmInitData drmInitData) {
        if (this.f4485x != null) {
            return true;
        }
        if (w(drmInitData, this.f4464c, true).isEmpty()) {
            if (drmInitData.f4507d != 1 || !drmInitData.e(0).c(com.google.android.exoplayer2.i.f4676b)) {
                return false;
            }
            String strValueOf = String.valueOf(this.f4464c);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 72);
            sb2.append("DrmInitData only contains common PSSH SchemeData. Assuming support for: ");
            sb2.append(strValueOf);
            com.google.android.exoplayer2.util.s.h("DefaultDrmSessionMgr", sb2.toString());
        }
        String str = drmInitData.f4506c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return "cbcs".equals(str) ? s0.f6669a >= 25 : ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession u(@Nullable List<DrmInitData.SchemeData> schemeDatas, boolean isPlaceholderSession, @Nullable q.a eventDispatcher) {
        com.google.android.exoplayer2.util.a.e(this.f4479r);
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(this.f4464c, this.f4479r, this.f4471j, this.f4473l, schemeDatas, this.f4484w, this.f4470i | isPlaceholderSession, isPlaceholderSession, this.f4485x, this.f4467f, this.f4466e, (Looper) com.google.android.exoplayer2.util.a.e(this.f4482u), this.f4472k);
        defaultDrmSession.f(eventDispatcher);
        if (this.f4474m != -9223372036854775807L) {
            defaultDrmSession.f(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession v(@Nullable List<DrmInitData.SchemeData> schemeDatas, boolean isPlaceholderSession, @Nullable q.a eventDispatcher, boolean shouldReleasePreacquiredSessionsBeforeRetrying) {
        DefaultDrmSession defaultDrmSessionU = u(schemeDatas, isPlaceholderSession, eventDispatcher);
        if (s(defaultDrmSessionU) && !this.f4477p.isEmpty()) {
            g1 it = ImmutableSet.copyOf((Collection) this.f4477p).iterator();
            while (it.hasNext()) {
                ((DrmSession) it.next()).b(null);
            }
            D(defaultDrmSessionU, eventDispatcher);
            defaultDrmSessionU = u(schemeDatas, isPlaceholderSession, eventDispatcher);
        }
        if (!s(defaultDrmSessionU) || !shouldReleasePreacquiredSessionsBeforeRetrying || this.f4476o.isEmpty()) {
            return defaultDrmSessionU;
        }
        B();
        D(defaultDrmSessionU, eventDispatcher);
        return u(schemeDatas, isPlaceholderSession, eventDispatcher);
    }

    private static List<DrmInitData.SchemeData> w(DrmInitData drmInitData, UUID uuid, boolean allowMissingData) {
        ArrayList arrayList = new ArrayList(drmInitData.f4507d);
        for (int i11 = 0; i11 < drmInitData.f4507d; i11++) {
            DrmInitData.SchemeData schemeDataE = drmInitData.e(i11);
            if ((schemeDataE.c(uuid) || (com.google.android.exoplayer2.i.f4677c.equals(uuid) && schemeDataE.c(com.google.android.exoplayer2.i.f4676b))) && (schemeDataE.f4512e != null || allowMissingData)) {
                arrayList.add(schemeDataE);
            }
        }
        return arrayList;
    }

    private synchronized void x(Looper playbackLooper) {
        Looper looper = this.f4482u;
        if (looper == null) {
            this.f4482u = playbackLooper;
            this.f4483v = new Handler(playbackLooper);
        } else {
            com.google.android.exoplayer2.util.a.g(looper == playbackLooper);
            com.google.android.exoplayer2.util.a.e(this.f4483v);
        }
    }

    @Nullable
    private DrmSession y(int trackType, boolean shouldReleasePreacquiredSessionsBeforeRetrying) {
        y yVar = (y) com.google.android.exoplayer2.util.a.e(this.f4479r);
        if ((z.class.equals(yVar.a()) && z.f4562d) || s0.r0(this.f4469h, trackType) == -1 || f0.class.equals(yVar.a())) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f4480s;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionV = v(ImmutableList.of(), true, null, shouldReleasePreacquiredSessionsBeforeRetrying);
            this.f4475n.add(defaultDrmSessionV);
            this.f4480s = defaultDrmSessionV;
        } else {
            defaultDrmSession.f(null);
        }
        return this.f4480s;
    }

    private void z(Looper playbackLooper) {
        if (this.f4486y == null) {
            this.f4486y = new d(playbackLooper);
        }
    }

    public void C(int mode, @Nullable byte[] offlineLicenseKeySetId) {
        com.google.android.exoplayer2.util.a.g(this.f4475n.isEmpty());
        if (mode == 1 || mode == 3) {
            com.google.android.exoplayer2.util.a.e(offlineLicenseKeySetId);
        }
        this.f4484w = mode;
        this.f4485x = offlineLicenseKeySetId;
    }

    @Override // com.google.android.exoplayer2.drm.r
    @Nullable
    public DrmSession a(Looper playbackLooper, @Nullable q.a eventDispatcher, Format format) {
        com.google.android.exoplayer2.util.a.g(this.f4478q > 0);
        x(playbackLooper);
        return r(playbackLooper, eventDispatcher, format, true);
    }

    @Override // com.google.android.exoplayer2.drm.r
    public r.b b(Looper playbackLooper, @Nullable q.a eventDispatcher, Format format) {
        com.google.android.exoplayer2.util.a.g(this.f4478q > 0);
        x(playbackLooper);
        e eVar = new e(eventDispatcher);
        eVar.e(format);
        return eVar;
    }

    @Override // com.google.android.exoplayer2.drm.r
    @Nullable
    public Class<? extends x> c(Format format) {
        Class<? extends x> clsA = ((y) com.google.android.exoplayer2.util.a.e(this.f4479r)).a();
        DrmInitData drmInitData = format.f4041v;
        if (drmInitData != null) {
            return t(drmInitData) ? clsA : f0.class;
        }
        if (s0.r0(this.f4469h, com.google.android.exoplayer2.util.w.k(format.f4038q)) != -1) {
            return clsA;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.r
    public final void prepare() {
        int i11 = this.f4478q;
        this.f4478q = i11 + 1;
        if (i11 != 0) {
            return;
        }
        if (this.f4479r == null) {
            y yVarA = this.f4465d.a(this.f4464c);
            this.f4479r = yVarA;
            yVarA.f(new c());
        } else if (this.f4474m != -9223372036854775807L) {
            for (int i12 = 0; i12 < this.f4475n.size(); i12++) {
                this.f4475n.get(i12).f(null);
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.r
    public final void release() {
        int i11 = this.f4478q - 1;
        this.f4478q = i11;
        if (i11 != 0) {
            return;
        }
        if (this.f4474m != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f4475n);
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                ((DefaultDrmSession) arrayList.get(i12)).b(null);
            }
        }
        B();
        A();
    }

    private DefaultDrmSessionManager(UUID uuid, y.c exoMediaDrmProvider, e0 callback, HashMap<String, String> keyRequestParameters, boolean multiSession, int[] useDrmSessionsForClearContentTrackTypes, boolean playClearSamplesWithoutKeys, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, long sessionKeepaliveMs) {
        com.google.android.exoplayer2.util.a.e(uuid);
        com.google.android.exoplayer2.util.a.b(!com.google.android.exoplayer2.i.f4676b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f4464c = uuid;
        this.f4465d = exoMediaDrmProvider;
        this.f4466e = callback;
        this.f4467f = keyRequestParameters;
        this.f4468g = multiSession;
        this.f4469h = useDrmSessionsForClearContentTrackTypes;
        this.f4470i = playClearSamplesWithoutKeys;
        this.f4472k = loadErrorHandlingPolicy;
        this.f4471j = new f(this);
        this.f4473l = new g();
        this.f4484w = 0;
        this.f4475n = new ArrayList();
        this.f4476o = Sets.f();
        this.f4477p = Sets.f();
        this.f4474m = sessionKeepaliveMs;
    }
}
