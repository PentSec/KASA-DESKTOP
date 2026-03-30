package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ConcatenatingMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.exoplayer2.source.c<e> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final x0 f5300v = new x0.c().m(Uri.EMPTY).a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @GuardedBy("this")
    private final List<e> f5301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @GuardedBy("this")
    private final Set<C0078d> f5302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    @GuardedBy("this")
    private Handler f5303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<e> f5304m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final IdentityHashMap<j, e> f5305n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<Object, e> f5306o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set<e> f5307p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f5308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f5309r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5310s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Set<C0078d> f5311t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private x f5312u;

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class b extends com.google.android.exoplayer2.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f5313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f5314g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f5315h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int[] f5316i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final u1[] f5317j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Object[] f5318k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final HashMap<Object, Integer> f5319l;

        public b(Collection<e> mediaSourceHolders, x shuffleOrder, boolean isAtomic) {
            super(isAtomic, shuffleOrder);
            int size = mediaSourceHolders.size();
            this.f5315h = new int[size];
            this.f5316i = new int[size];
            this.f5317j = new u1[size];
            this.f5318k = new Object[size];
            this.f5319l = new HashMap<>();
            int iP = 0;
            int i11 = 0;
            int i12 = 0;
            for (e eVar : mediaSourceHolders) {
                this.f5317j[i12] = eVar.f5322a.O();
                this.f5316i[i12] = iP;
                this.f5315h[i12] = i11;
                iP += this.f5317j[i12].p();
                i11 += this.f5317j[i12].i();
                Object[] objArr = this.f5318k;
                Object obj = eVar.f5323b;
                objArr[i12] = obj;
                this.f5319l.put(obj, Integer.valueOf(i12));
                i12++;
            }
            this.f5313f = iP;
            this.f5314g = i11;
        }

        @Override // com.google.android.exoplayer2.a
        protected int A(int childIndex) {
            return this.f5316i[childIndex];
        }

        @Override // com.google.android.exoplayer2.a
        protected u1 D(int childIndex) {
            return this.f5317j[childIndex];
        }

        @Override // com.google.android.exoplayer2.u1
        public int i() {
            return this.f5314g;
        }

        @Override // com.google.android.exoplayer2.u1
        public int p() {
            return this.f5313f;
        }

        @Override // com.google.android.exoplayer2.a
        protected int s(Object childUid) {
            Integer num = this.f5319l.get(childUid);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // com.google.android.exoplayer2.a
        protected int t(int periodIndex) {
            return s0.h(this.f5315h, periodIndex + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.a
        protected int u(int windowIndex) {
            return s0.h(this.f5316i, windowIndex + 1, false, false);
        }

        @Override // com.google.android.exoplayer2.a
        protected Object x(int childIndex) {
            return this.f5318k[childIndex];
        }

        @Override // com.google.android.exoplayer2.a
        protected int z(int childIndex) {
            return this.f5315h[childIndex];
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class C0078d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f5320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f5321b;

        public C0078d(Handler handler, Runnable runnable) {
            this.f5320a = handler;
            this.f5321b = runnable;
        }

        public void a() {
            this.f5320a.post(this.f5321b);
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final i f5322a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5327f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<k.a> f5324c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f5323b = new Object();

        public e(k mediaSource, boolean useLazyPreparation) {
            this.f5322a = new i(mediaSource, useLazyPreparation);
        }

        public void a(int childIndex, int firstWindowIndexInChild) {
            this.f5325d = childIndex;
            this.f5326e = firstWindowIndexInChild;
            this.f5327f = false;
            this.f5324c.clear();
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f5329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final C0078d f5330c;

        public f(int index, T customData, @Nullable C0078d onCompletionAction) {
            this.f5328a = index;
            this.f5329b = customData;
            this.f5330c = onCompletionAction;
        }
    }

    public d(k... mediaSources) {
        this(false, mediaSources);
    }

    private void O(int newIndex, e newMediaSourceHolder) {
        if (newIndex > 0) {
            e eVar = this.f5304m.get(newIndex - 1);
            newMediaSourceHolder.a(newIndex, eVar.f5326e + eVar.f5322a.O().p());
        } else {
            newMediaSourceHolder.a(newIndex, 0);
        }
        T(newIndex, 1, newMediaSourceHolder.f5322a.O().p());
        this.f5304m.add(newIndex, newMediaSourceHolder);
        this.f5306o.put(newMediaSourceHolder.f5323b, newMediaSourceHolder);
        I(newMediaSourceHolder, newMediaSourceHolder.f5322a);
        if (w() && this.f5305n.isEmpty()) {
            this.f5307p.add(newMediaSourceHolder);
        } else {
            B(newMediaSourceHolder);
        }
    }

    private void Q(int index, Collection<e> mediaSourceHolders) {
        Iterator<e> it = mediaSourceHolders.iterator();
        while (it.hasNext()) {
            O(index, it.next());
            index++;
        }
    }

    @GuardedBy("this")
    private void R(int index, Collection<k> mediaSources, @Nullable Handler handler, @Nullable Runnable onCompletionAction) {
        com.google.android.exoplayer2.util.a.a((handler == null) == (onCompletionAction == null));
        Handler handler2 = this.f5303l;
        Iterator<k> it = mediaSources.iterator();
        while (it.hasNext()) {
            com.google.android.exoplayer2.util.a.e(it.next());
        }
        ArrayList arrayList = new ArrayList(mediaSources.size());
        Iterator<k> it2 = mediaSources.iterator();
        while (it2.hasNext()) {
            arrayList.add(new e(it2.next(), this.f5309r));
        }
        this.f5301j.addAll(index, arrayList);
        if (handler2 != null && !mediaSources.isEmpty()) {
            handler2.obtainMessage(0, new f(index, arrayList, U(handler, onCompletionAction))).sendToTarget();
        } else {
            if (onCompletionAction == null || handler == null) {
                return;
            }
            handler.post(onCompletionAction);
        }
    }

    private void T(int startIndex, int childIndexUpdate, int windowOffsetUpdate) {
        while (startIndex < this.f5304m.size()) {
            e eVar = this.f5304m.get(startIndex);
            eVar.f5325d += childIndexUpdate;
            eVar.f5326e += windowOffsetUpdate;
            startIndex++;
        }
    }

    @Nullable
    @GuardedBy("this")
    private C0078d U(@Nullable Handler handler, @Nullable Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        C0078d c0078d = new C0078d(handler, runnable);
        this.f5302k.add(c0078d);
        return c0078d;
    }

    private void V() {
        Iterator<e> it = this.f5307p.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f5324c.isEmpty()) {
                B(next);
                it.remove();
            }
        }
    }

    private synchronized void W(Set<C0078d> onCompletionActions) {
        Iterator<C0078d> it = onCompletionActions.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f5302k.removeAll(onCompletionActions);
    }

    private void X(e mediaSourceHolder) {
        this.f5307p.add(mediaSourceHolder);
        C(mediaSourceHolder);
    }

    private static Object Y(Object periodUid) {
        return com.google.android.exoplayer2.a.v(periodUid);
    }

    private static Object b0(Object periodUid) {
        return com.google.android.exoplayer2.a.w(periodUid);
    }

    private static Object c0(e holder, Object childPeriodUid) {
        return com.google.android.exoplayer2.a.y(holder.f5323b, childPeriodUid);
    }

    private Handler d0() {
        return (Handler) com.google.android.exoplayer2.util.a.e(this.f5303l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean g0(Message msg) {
        int i11 = msg.what;
        if (i11 == 0) {
            f fVar = (f) s0.j(msg.obj);
            this.f5312u = this.f5312u.g(fVar.f5328a, ((Collection) fVar.f5329b).size());
            Q(fVar.f5328a, (Collection) fVar.f5329b);
            o0(fVar.f5330c);
        } else if (i11 == 1) {
            f fVar2 = (f) s0.j(msg.obj);
            int i12 = fVar2.f5328a;
            int iIntValue = ((Integer) fVar2.f5329b).intValue();
            if (i12 == 0 && iIntValue == this.f5312u.getLength()) {
                this.f5312u = this.f5312u.d();
            } else {
                this.f5312u = this.f5312u.f(i12, iIntValue);
            }
            for (int i13 = iIntValue - 1; i13 >= i12; i13--) {
                k0(i13);
            }
            o0(fVar2.f5330c);
        } else if (i11 == 2) {
            f fVar3 = (f) s0.j(msg.obj);
            x xVar = this.f5312u;
            int i14 = fVar3.f5328a;
            x xVarF = xVar.f(i14, i14 + 1);
            this.f5312u = xVarF;
            this.f5312u = xVarF.g(((Integer) fVar3.f5329b).intValue(), 1);
            i0(fVar3.f5328a, ((Integer) fVar3.f5329b).intValue());
            o0(fVar3.f5330c);
        } else if (i11 == 3) {
            f fVar4 = (f) s0.j(msg.obj);
            this.f5312u = (x) fVar4.f5329b;
            o0(fVar4.f5330c);
        } else if (i11 == 4) {
            q0();
        } else {
            if (i11 != 5) {
                throw new IllegalStateException();
            }
            W((Set) s0.j(msg.obj));
        }
        return true;
    }

    private void h0(e mediaSourceHolder) {
        if (mediaSourceHolder.f5327f && mediaSourceHolder.f5324c.isEmpty()) {
            this.f5307p.remove(mediaSourceHolder);
            J(mediaSourceHolder);
        }
    }

    private void i0(int currentIndex, int newIndex) {
        int iMin = Math.min(currentIndex, newIndex);
        int iMax = Math.max(currentIndex, newIndex);
        int iP = this.f5304m.get(iMin).f5326e;
        List<e> list = this.f5304m;
        list.add(newIndex, list.remove(currentIndex));
        while (iMin <= iMax) {
            e eVar = this.f5304m.get(iMin);
            eVar.f5325d = iMin;
            eVar.f5326e = iP;
            iP += eVar.f5322a.O().p();
            iMin++;
        }
    }

    private void k0(int index) {
        e eVarRemove = this.f5304m.remove(index);
        this.f5306o.remove(eVarRemove.f5323b);
        T(index, -1, -eVarRemove.f5322a.O().p());
        eVarRemove.f5327f = true;
        h0(eVarRemove);
    }

    @GuardedBy("this")
    private void m0(int fromIndex, int toIndex, @Nullable Handler handler, @Nullable Runnable onCompletionAction) {
        com.google.android.exoplayer2.util.a.a((handler == null) == (onCompletionAction == null));
        Handler handler2 = this.f5303l;
        s0.D0(this.f5301j, fromIndex, toIndex);
        if (handler2 != null) {
            handler2.obtainMessage(1, new f(fromIndex, Integer.valueOf(toIndex), U(handler, onCompletionAction))).sendToTarget();
        } else {
            if (onCompletionAction == null || handler == null) {
                return;
            }
            handler.post(onCompletionAction);
        }
    }

    private void n0() {
        o0(null);
    }

    private void o0(@Nullable C0078d onCompletionAction) {
        if (!this.f5310s) {
            d0().obtainMessage(4).sendToTarget();
            this.f5310s = true;
        }
        if (onCompletionAction != null) {
            this.f5311t.add(onCompletionAction);
        }
    }

    private void p0(e mediaSourceHolder, u1 timeline) {
        if (mediaSourceHolder.f5325d + 1 < this.f5304m.size()) {
            int iP = timeline.p() - (this.f5304m.get(mediaSourceHolder.f5325d + 1).f5326e - mediaSourceHolder.f5326e);
            if (iP != 0) {
                T(mediaSourceHolder.f5325d + 1, 0, iP);
            }
        }
        n0();
    }

    private void q0() {
        this.f5310s = false;
        Set<C0078d> set = this.f5311t;
        this.f5311t = new HashSet();
        y(new b(this.f5304m, this.f5312u, this.f5308q));
        d0().obtainMessage(5, set).sendToTarget();
    }

    public synchronized void M(int index, k mediaSource) {
        R(index, Collections.singletonList(mediaSource), null, null);
    }

    public synchronized void N(k mediaSource) {
        M(this.f5301j.size(), mediaSource);
    }

    public synchronized void P(Collection<k> mediaSources) {
        R(this.f5301j.size(), mediaSources, null, null);
    }

    public synchronized void S() {
        l0(0, e0());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    @Nullable
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public k.a D(e mediaSourceHolder, k.a mediaPeriodId) {
        for (int i11 = 0; i11 < mediaSourceHolder.f5324c.size(); i11++) {
            if (mediaSourceHolder.f5324c.get(i11).f74333d == mediaPeriodId.f74333d) {
                return mediaPeriodId.c(c0(mediaSourceHolder, mediaPeriodId.f74330a));
            }
        }
        return null;
    }

    public synchronized k a0(int index) {
        return this.f5301j.get(index).f5322a;
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return f5300v;
    }

    @Override // com.google.android.exoplayer2.source.k
    public synchronized u1 e() {
        return new b(this.f5301j, this.f5312u.getLength() != this.f5301j.size() ? this.f5312u.d().g(0, this.f5301j.size()) : this.f5312u, this.f5308q);
    }

    public synchronized int e0() {
        return this.f5301j.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public int F(e mediaSourceHolder, int windowIndex) {
        return windowIndex + mediaSourceHolder.f5326e;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        e eVar = (e) com.google.android.exoplayer2.util.a.e(this.f5305n.remove(mediaPeriod));
        eVar.f5322a.h(mediaPeriod);
        eVar.f5324c.remove(((h) mediaPeriod).f5346a);
        if (!this.f5305n.isEmpty()) {
            V();
        }
        h0(eVar);
    }

    @Override // com.google.android.exoplayer2.source.k
    public j j(k.a id2, s3.b allocator, long startPositionUs) {
        Object objB0 = b0(id2.f74330a);
        k.a aVarC = id2.c(Y(id2.f74330a));
        e eVar = this.f5306o.get(objB0);
        if (eVar == null) {
            eVar = new e(new c(), this.f5309r);
            eVar.f5327f = true;
            I(eVar, eVar.f5322a);
        }
        X(eVar);
        eVar.f5324c.add(aVarC);
        h hVarJ = eVar.f5322a.j(aVarC, allocator, startPositionUs);
        this.f5305n.put(hVarJ, eVar);
        V();
        return hVarJ;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.source.c
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public void G(e mediaSourceHolder, k mediaSource, u1 timeline) {
        p0(mediaSourceHolder, timeline);
    }

    public synchronized void l0(int fromIndex, int toIndex) {
        m0(fromIndex, toIndex, null, null);
    }

    @Override // com.google.android.exoplayer2.source.k
    public boolean o() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void u() {
        super.u();
        this.f5307p.clear();
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected synchronized void x(@Nullable s3.r mediaTransferListener) {
        super.x(mediaTransferListener);
        this.f5303l = new Handler(new Handler.Callback() { // from class: d3.e
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f74314a.g0(message);
            }
        });
        if (this.f5301j.isEmpty()) {
            q0();
        } else {
            this.f5312u = this.f5312u.g(0, this.f5301j.size());
            Q(0, this.f5301j);
            n0();
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected synchronized void z() {
        super.z();
        this.f5304m.clear();
        this.f5307p.clear();
        this.f5306o.clear();
        this.f5312u = this.f5312u.d();
        Handler handler = this.f5303l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f5303l = null;
        }
        this.f5310s = false;
        this.f5311t.clear();
        W(this.f5302k);
    }

    public d(boolean isAtomic, k... mediaSources) {
        this(isAtomic, new x.a(0), mediaSources);
    }

    public d(boolean isAtomic, x shuffleOrder, k... mediaSources) {
        this(isAtomic, false, shuffleOrder, mediaSources);
    }

    public d(boolean isAtomic, boolean useLazyPreparation, x shuffleOrder, k... mediaSources) {
        for (k kVar : mediaSources) {
            com.google.android.exoplayer2.util.a.e(kVar);
        }
        this.f5312u = shuffleOrder.getLength() > 0 ? shuffleOrder.d() : shuffleOrder;
        this.f5305n = new IdentityHashMap<>();
        this.f5306o = new HashMap();
        this.f5301j = new ArrayList();
        this.f5304m = new ArrayList();
        this.f5311t = new HashSet();
        this.f5302k = new HashSet();
        this.f5307p = new HashSet();
        this.f5308q = isAtomic;
        this.f5309r = useLazyPreparation;
        P(Arrays.asList(mediaSources));
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class c extends com.google.android.exoplayer2.source.a {
        private c() {
        }

        @Override // com.google.android.exoplayer2.source.k
        public x0 c() {
            return d.f5300v;
        }

        @Override // com.google.android.exoplayer2.source.k
        public j j(k.a id2, s3.b allocator, long startPositionUs) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.exoplayer2.source.k
        public void d() {
        }

        @Override // com.google.android.exoplayer2.source.a
        protected void z() {
        }

        @Override // com.google.android.exoplayer2.source.k
        public void h(j mediaPeriod) {
        }

        @Override // com.google.android.exoplayer2.source.a
        protected void x(@Nullable s3.r mediaTransferListener) {
        }
    }

    @Override // com.google.android.exoplayer2.source.c, com.google.android.exoplayer2.source.a
    protected void v() {
    }
}
