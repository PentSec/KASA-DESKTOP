package com.google.android.exoplayer2;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.source.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MediaSourceList.java */
/* JADX INFO: loaded from: classes.dex */
final class f1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f4616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l.a f4617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.a f4618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HashMap<c, b> f4619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Set<c> f4620h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private s3.r f4623k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.google.android.exoplayer2.source.x f4621i = new x.a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<com.google.android.exoplayer2.source.j, c> f4614b = new IdentityHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Object, c> f4615c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f4613a = new ArrayList();

    /* JADX INFO: compiled from: MediaSourceList.java */
    private final class a implements com.google.android.exoplayer2.source.l, com.google.android.exoplayer2.drm.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f4624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l.a f4625b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q.a f4626c;

        public a(c id2) {
            this.f4625b = f1.this.f4617e;
            this.f4626c = f1.this.f4618f;
            this.f4624a = id2;
        }

        private boolean a(int childWindowIndex, @Nullable k.a childMediaPeriodId) {
            k.a aVarN;
            if (childMediaPeriodId != null) {
                aVarN = f1.n(this.f4624a, childMediaPeriodId);
                if (aVarN == null) {
                    return false;
                }
            } else {
                aVarN = null;
            }
            int iR = f1.r(this.f4624a, childWindowIndex);
            l.a aVar = this.f4625b;
            if (aVar.f5667a != iR || !com.google.android.exoplayer2.util.s0.c(aVar.f5668b, aVarN)) {
                this.f4625b = f1.this.f4617e.F(iR, aVarN, 0L);
            }
            q.a aVar2 = this.f4626c;
            if (aVar2.f4548a == iR && com.google.android.exoplayer2.util.s0.c(aVar2.f4549b, aVarN)) {
                return true;
            }
            this.f4626c = f1.this.f4618f.u(iR, aVarN);
            return true;
        }

        @Override // com.google.android.exoplayer2.source.l
        public void F(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.v(loadEventData, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void G(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.B(loadEventData, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void H(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData, IOException error, boolean wasCanceled) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.y(loadEventData, mediaLoadData, error, wasCanceled);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void I(int windowIndex, @Nullable k.a mediaPeriodId, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.j(mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void N(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.h();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void P(int windowIndex, @Nullable k.a mediaPeriodId, int state) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.k(state);
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void R(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.j();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void V(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void e0(int windowIndex, @Nullable k.a mediaPeriodId, Exception error) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.l(error);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void f0(int windowIndex, @Nullable k.a mediaPeriodId, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.E(mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.source.l
        public void k0(int windowIndex, @Nullable k.a mediaPeriodId, d3.h loadEventData, d3.i mediaLoadData) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4625b.s(loadEventData, mediaLoadData);
            }
        }

        @Override // com.google.android.exoplayer2.drm.q
        public void l0(int windowIndex, @Nullable k.a mediaPeriodId) {
            if (a(windowIndex, mediaPeriodId)) {
                this.f4626c.m();
            }
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.k f4628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final k.b f4629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f4630c;

        public b(com.google.android.exoplayer2.source.k mediaSource, k.b caller, a eventListener) {
            this.f4628a = mediaSource;
            this.f4629b = caller;
            this.f4630c = eventListener;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    static final class c implements d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.android.exoplayer2.source.i f4631a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4634d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4635e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<k.a> f4633c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f4632b = new Object();

        public c(com.google.android.exoplayer2.source.k mediaSource, boolean useLazyPreparation) {
            this.f4631a = new com.google.android.exoplayer2.source.i(mediaSource, useLazyPreparation);
        }

        @Override // com.google.android.exoplayer2.d1
        public u1 a() {
            return this.f4631a.O();
        }

        public void b(int firstWindowIndexInChild) {
            this.f4634d = firstWindowIndexInChild;
            this.f4635e = false;
            this.f4633c.clear();
        }

        @Override // com.google.android.exoplayer2.d1
        public Object getUid() {
            return this.f4632b;
        }
    }

    /* JADX INFO: compiled from: MediaSourceList.java */
    public interface d {
        void d();
    }

    public f1(d listener, @Nullable h2.h1 analyticsCollector, Handler analyticsCollectorHandler) {
        this.f4616d = listener;
        l.a aVar = new l.a();
        this.f4617e = aVar;
        q.a aVar2 = new q.a();
        this.f4618f = aVar2;
        this.f4619g = new HashMap<>();
        this.f4620h = new HashSet();
        if (analyticsCollector != null) {
            aVar.g(analyticsCollectorHandler, analyticsCollector);
            aVar2.g(analyticsCollectorHandler, analyticsCollector);
        }
    }

    private void B(int fromIndex, int toIndex) {
        for (int i11 = toIndex - 1; i11 >= fromIndex; i11--) {
            c cVarRemove = this.f4613a.remove(i11);
            this.f4615c.remove(cVarRemove.f4632b);
            g(i11, -cVarRemove.f4631a.O().p());
            cVarRemove.f4635e = true;
            if (this.f4622j) {
                u(cVarRemove);
            }
        }
    }

    private void g(int startIndex, int windowOffsetUpdate) {
        while (startIndex < this.f4613a.size()) {
            this.f4613a.get(startIndex).f4634d += windowOffsetUpdate;
            startIndex++;
        }
    }

    private void j(c holder) {
        b bVar = this.f4619g.get(holder);
        if (bVar != null) {
            bVar.f4628a.k(bVar.f4629b);
        }
    }

    private void k() {
        Iterator<c> it = this.f4620h.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f4633c.isEmpty()) {
                j(next);
                it.remove();
            }
        }
    }

    private void l(c mediaSourceHolder) {
        this.f4620h.add(mediaSourceHolder);
        b bVar = this.f4619g.get(mediaSourceHolder);
        if (bVar != null) {
            bVar.f4628a.i(bVar.f4629b);
        }
    }

    private static Object m(Object periodUid) {
        return com.google.android.exoplayer2.a.v(periodUid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static k.a n(c mediaSourceHolder, k.a mediaPeriodId) {
        for (int i11 = 0; i11 < mediaSourceHolder.f4633c.size(); i11++) {
            if (mediaSourceHolder.f4633c.get(i11).f74333d == mediaPeriodId.f74333d) {
                return mediaPeriodId.c(p(mediaSourceHolder, mediaPeriodId.f74330a));
            }
        }
        return null;
    }

    private static Object o(Object periodUid) {
        return com.google.android.exoplayer2.a.w(periodUid);
    }

    private static Object p(c holder, Object childPeriodUid) {
        return com.google.android.exoplayer2.a.y(holder.f4632b, childPeriodUid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(c mediaSourceHolder, int windowIndex) {
        return windowIndex + mediaSourceHolder.f4634d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(com.google.android.exoplayer2.source.k kVar, u1 u1Var) {
        this.f4616d.d();
    }

    private void u(c mediaSourceHolder) {
        if (mediaSourceHolder.f4635e && mediaSourceHolder.f4633c.isEmpty()) {
            b bVar = (b) com.google.android.exoplayer2.util.a.e(this.f4619g.remove(mediaSourceHolder));
            bVar.f4628a.a(bVar.f4629b);
            bVar.f4628a.b(bVar.f4630c);
            bVar.f4628a.n(bVar.f4630c);
            this.f4620h.remove(mediaSourceHolder);
        }
    }

    private void x(c holder) {
        com.google.android.exoplayer2.source.i iVar = holder.f4631a;
        k.b bVar = new k.b() { // from class: com.google.android.exoplayer2.e1
            @Override // com.google.android.exoplayer2.source.k.b
            public final void a(com.google.android.exoplayer2.source.k kVar, u1 u1Var) {
                this.f4578a.t(kVar, u1Var);
            }
        };
        a aVar = new a(holder);
        this.f4619g.put(holder, new b(iVar, bVar, aVar));
        iVar.g(com.google.android.exoplayer2.util.s0.y(), aVar);
        iVar.m(com.google.android.exoplayer2.util.s0.y(), aVar);
        iVar.p(bVar, this.f4623k);
    }

    public u1 A(int fromIndex, int toIndex, com.google.android.exoplayer2.source.x shuffleOrder) {
        com.google.android.exoplayer2.util.a.a(fromIndex >= 0 && fromIndex <= toIndex && toIndex <= q());
        this.f4621i = shuffleOrder;
        B(fromIndex, toIndex);
        return i();
    }

    public u1 C(List<c> holders, com.google.android.exoplayer2.source.x shuffleOrder) {
        B(0, this.f4613a.size());
        return f(this.f4613a.size(), holders, shuffleOrder);
    }

    public u1 D(com.google.android.exoplayer2.source.x shuffleOrder) {
        int iQ = q();
        if (shuffleOrder.getLength() != iQ) {
            shuffleOrder = shuffleOrder.d().g(0, iQ);
        }
        this.f4621i = shuffleOrder;
        return i();
    }

    public u1 f(int index, List<c> holders, com.google.android.exoplayer2.source.x shuffleOrder) {
        if (!holders.isEmpty()) {
            this.f4621i = shuffleOrder;
            for (int i11 = index; i11 < holders.size() + index; i11++) {
                c cVar = holders.get(i11 - index);
                if (i11 > 0) {
                    c cVar2 = this.f4613a.get(i11 - 1);
                    cVar.b(cVar2.f4634d + cVar2.f4631a.O().p());
                } else {
                    cVar.b(0);
                }
                g(i11, cVar.f4631a.O().p());
                this.f4613a.add(i11, cVar);
                this.f4615c.put(cVar.f4632b, cVar);
                if (this.f4622j) {
                    x(cVar);
                    if (this.f4614b.isEmpty()) {
                        this.f4620h.add(cVar);
                    } else {
                        j(cVar);
                    }
                }
            }
        }
        return i();
    }

    public com.google.android.exoplayer2.source.j h(k.a id2, s3.b allocator, long startPositionUs) {
        Object objO = o(id2.f74330a);
        k.a aVarC = id2.c(m(id2.f74330a));
        c cVar = (c) com.google.android.exoplayer2.util.a.e(this.f4615c.get(objO));
        l(cVar);
        cVar.f4633c.add(aVarC);
        com.google.android.exoplayer2.source.h hVarK = cVar.f4631a.j(aVarC, allocator, startPositionUs);
        this.f4614b.put(hVarK, cVar);
        k();
        return hVarK;
    }

    public u1 i() {
        if (this.f4613a.isEmpty()) {
            return u1.f5973a;
        }
        int iP = 0;
        for (int i11 = 0; i11 < this.f4613a.size(); i11++) {
            c cVar = this.f4613a.get(i11);
            cVar.f4634d = iP;
            iP += cVar.f4631a.O().p();
        }
        return new k1(this.f4613a, this.f4621i);
    }

    public int q() {
        return this.f4613a.size();
    }

    public boolean s() {
        return this.f4622j;
    }

    public u1 v(int fromIndex, int toIndex, int newFromIndex, com.google.android.exoplayer2.source.x shuffleOrder) {
        com.google.android.exoplayer2.util.a.a(fromIndex >= 0 && fromIndex <= toIndex && toIndex <= q() && newFromIndex >= 0);
        this.f4621i = shuffleOrder;
        if (fromIndex == toIndex || fromIndex == newFromIndex) {
            return i();
        }
        int iMin = Math.min(fromIndex, newFromIndex);
        int iMax = Math.max(((toIndex - fromIndex) + newFromIndex) - 1, toIndex - 1);
        int iP = this.f4613a.get(iMin).f4634d;
        com.google.android.exoplayer2.util.s0.t0(this.f4613a, fromIndex, toIndex, newFromIndex);
        while (iMin <= iMax) {
            c cVar = this.f4613a.get(iMin);
            cVar.f4634d = iP;
            iP += cVar.f4631a.O().p();
            iMin++;
        }
        return i();
    }

    public void w(@Nullable s3.r mediaTransferListener) {
        com.google.android.exoplayer2.util.a.g(!this.f4622j);
        this.f4623k = mediaTransferListener;
        for (int i11 = 0; i11 < this.f4613a.size(); i11++) {
            c cVar = this.f4613a.get(i11);
            x(cVar);
            this.f4620h.add(cVar);
        }
        this.f4622j = true;
    }

    public void y() {
        for (b bVar : this.f4619g.values()) {
            try {
                bVar.f4628a.a(bVar.f4629b);
            } catch (RuntimeException e11) {
                com.google.android.exoplayer2.util.s.d("MediaSourceList", "Failed to release child source.", e11);
            }
            bVar.f4628a.b(bVar.f4630c);
            bVar.f4628a.n(bVar.f4630c);
        }
        this.f4619g.clear();
        this.f4620h.clear();
        this.f4622j = false;
    }

    public void z(com.google.android.exoplayer2.source.j mediaPeriod) {
        c cVar = (c) com.google.android.exoplayer2.util.a.e(this.f4614b.remove(mediaPeriod));
        cVar.f4631a.h(mediaPeriod);
        cVar.f4633c.remove(((com.google.android.exoplayer2.source.h) mediaPeriod).f5346a);
        if (!this.f4614b.isEmpty()) {
            k();
        }
        u(cVar);
    }
}
