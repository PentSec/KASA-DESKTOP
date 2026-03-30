package k7;

import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.tplink.ata.common.ATAException;
import com.tplink.ata.params.ATAConnectParams;
import com.tplink.ata.params.ATATransferParams;
import com.tplink.ata.result.ATABaseResult;
import com.tplink.ata.result.ATATransferResult;
import com.tplink.cloud.bean.common.CloudParams;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.passthrough.params.PassThroughParams;
import com.tplink.cloud.bean.passthrough.result.PassThroughResult;
import com.tplink.cloud.define.CloudException;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import ze0.t;
import ze0.u;

/* JADX INFO: compiled from: ATAClient.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Gson f80640q = new Gson();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f80641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f80642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f80643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m7.g f80644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f80645e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f80647g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private io.reactivex.subjects.c<byte[]> f80648h = PublishSubject.x1().v1();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private io.reactivex.disposables.a f80649i = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private io.reactivex.disposables.a f80650j = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AtomicLong f80651k = new AtomicLong(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ReentrantLock f80652l = new ReentrantLock();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private AtomicBoolean f80653m = new AtomicBoolean(true);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private io.reactivex.subjects.c<Boolean> f80654n = PublishSubject.x1().v1();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private AtomicLong f80655o = new AtomicLong(-1);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicLong f80656p = new AtomicLong(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f80646f = 1;

    /* JADX INFO: compiled from: ATAClient.java */
    public interface a {
        void a(Throwable th2);

        void f(byte[] bArr);
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [l7.a, m7.g] */
    public s(@NonNull String str, @NonNull String str2, @NonNull n7.b bVar, @NonNull a aVar) {
        this.f80641a = str;
        this.f80642b = str2;
        this.f80643c = bVar.e().getToken() + "-" + new Random().nextInt(16);
        this.f80644d = bVar.i();
        this.f80645e = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Throwable th2) {
        w();
        this.f80645e.a(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t B(final Class cls, ze0.q qVar) {
        return qVar.i0(new df0.l() { // from class: k7.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return s.F(cls, (CloudResult) obj);
            }
        }).A0(1L, new df0.n() { // from class: k7.h
            @Override // df0.n
            public final boolean test(Object obj) {
                return s.G((Throwable) obj);
            }
        }).E(new df0.g() { // from class: k7.i
            @Override // df0.g
            public final void accept(Object obj) {
                this.f80629a.A((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(ATABaseResult aTABaseResult) throws Exception {
        this.f80653m.set(false);
        W();
        U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(List list, io.reactivex.disposables.b bVar) throws Exception {
        this.f80652l.lock();
        this.f80647g = 0L;
        this.f80653m.set(false);
        this.f80651k.addAndGet(-list.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ATABaseResult F(Class cls, CloudResult cloudResult) throws Exception {
        ATABaseResult aTABaseResult = (ATABaseResult) f80640q.g(((PassThroughResult) cloudResult.getResult()).getResponseData(), cls);
        if (aTABaseResult == null) {
            throw new ATAException(2);
        }
        int errCode = aTABaseResult.getErrCode();
        if (errCode == 0 || errCode == 1) {
            return aTABaseResult;
        }
        throw new ATAException(errCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean G(Throwable th2) throws Exception {
        return (th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20002;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H(Long l11) throws Exception {
        return this.f80651k.get() <= 0 && this.f80652l.tryLock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.q I(Long l11) throws Exception {
        return T(z(), new byte[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(ATATransferResult aTATransferResult) throws Exception {
        if (aTATransferResult.getRawData() == null || aTATransferResult.getRawData().length <= 0) {
            this.f80647g++;
            return;
        }
        this.f80647g = 0L;
        Z();
        this.f80645e.f(aTATransferResult.getRawData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        Z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() throws Exception {
        Z();
        if (this.f80653m.get()) {
            return;
        }
        U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean M(List list) throws Exception {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ t N(final List list) throws Exception {
        return T(z(), R(list)).F(new df0.g() { // from class: k7.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80625a.D(list, (io.reactivex.disposables.b) obj);
            }
        }, new o(this)).E(new df0.g() { // from class: k7.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80627a.E((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(ATATransferResult aTATransferResult) throws Exception {
        Z();
        if (aTATransferResult.getRawData() != null && aTATransferResult.getRawData().length > 0) {
            this.f80645e.f(aTATransferResult.getRawData());
        }
        if (this.f80651k.get() <= 0) {
            V();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean P() throws Exception {
        boolean z11 = this.f80656p.get() <= 0;
        if (z11) {
            this.f80655o.set(-1L);
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(Long l11) throws Exception {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.f80655o.get();
        long j12 = this.f80656p.get();
        if (jCurrentTimeMillis - j11 >= 150) {
            this.f80655o.compareAndSet(j11, jCurrentTimeMillis);
            this.f80656p.compareAndSet(j12, 0L);
            this.f80654n.onNext(Boolean.TRUE);
        }
    }

    private byte[] R(List<byte[]> list) {
        byte[] bArr;
        if (list.size() == 1) {
            bArr = list.get(0);
        } else {
            Iterator<byte[]> it = list.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += it.next().length;
            }
            byte[] bArr2 = new byte[length];
            int length2 = 0;
            for (byte[] bArr3 : list) {
                System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
                length2 += bArr3.length;
            }
            bArr = bArr2;
        }
        this.f80656p.addAndGet(-bArr.length);
        return bArr;
    }

    private ze0.q<ATABaseResult> S() {
        return this.f80644d.a(this.f80642b, new CloudParams<>("passthrough", t())).k(s(ATABaseResult.class));
    }

    private ze0.q<ATATransferResult> T(long j11, byte[] bArr) {
        return this.f80644d.a(this.f80642b, new CloudParams<>("passthrough", u(j11, bArr))).k(s(ATATransferResult.class));
    }

    private void U() {
        this.f80650j.c(ze0.q.f1(y(), TimeUnit.MILLISECONDS).N(new df0.n() { // from class: k7.m
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f80634a.H((Long) obj);
            }
        }).P(new df0.l() { // from class: k7.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f80635a.I((Long) obj);
            }
        }).o0(jf0.a.f()).C(new o(this)).O0(new df0.g() { // from class: k7.p
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80637a.J((ATATransferResult) obj);
            }
        }, new df0.g() { // from class: k7.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80638a.K((Throwable) obj);
            }
        }, new df0.a() { // from class: k7.r
            @Override // df0.a
            public final void run() throws Exception {
                this.f80639a.L();
            }
        }));
    }

    private void V() {
        this.f80650j.e();
        U();
    }

    private void W() {
        this.f80649i.c(this.f80648h.c(this.f80654n).N(new df0.n() { // from class: k7.b
            @Override // df0.n
            public final boolean test(Object obj) {
                return s.M((List) obj);
            }
        }).o0(jf0.a.c()).P(new df0.l() { // from class: k7.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f80623a.N((List) obj);
            }
        }).M0(new df0.g() { // from class: k7.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80624a.O((ATATransferResult) obj);
            }
        }));
    }

    private void X() {
        this.f80649i.c(ze0.q.f1(150L, TimeUnit.MILLISECONDS).w0(new df0.e() { // from class: k7.j
            @Override // df0.e
            public final boolean a() {
                return this.f80630a.P();
            }
        }).M0(new df0.g() { // from class: k7.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80631a.Q((Long) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z() {
        if (this.f80652l.isHeldByCurrentThread()) {
            this.f80652l.unlock();
        }
    }

    private <T extends ATABaseResult> u<CloudResult<PassThroughResult>, T> s(final Class<T> cls) {
        return new u() { // from class: k7.l
            @Override // ze0.u
            public final t a(ze0.q qVar) {
                return this.f80632a.B(cls, qVar);
            }
        };
    }

    private PassThroughParams t() {
        return new PassThroughParams(this.f80641a, new ATAConnectParams(this.f80643c));
    }

    private PassThroughParams u(long j11, byte[] bArr) {
        return new PassThroughParams(this.f80641a, new ATATransferParams(this.f80643c, j11, bArr));
    }

    private long y() {
        if (this.f80651k.get() > 0 || this.f80652l.isLocked()) {
            return AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
        }
        long j11 = this.f80647g;
        if (j11 <= 1) {
            return 500L;
        }
        if (j11 <= 3) {
            return 1000L;
        }
        if (j11 <= 6) {
            return j11 * 500;
        }
        long j12 = 3000 * (j11 - 5);
        return j12 > AbstractTrafficShapingHandler.DEFAULT_MAX_TIME ? AbstractTrafficShapingHandler.DEFAULT_MAX_TIME : j12;
    }

    private long z() {
        long j11 = this.f80646f;
        this.f80646f = 1 + j11;
        return j11;
    }

    public int Y(byte[] bArr) {
        if (this.f80655o.get() == -1) {
            this.f80655o.set(System.currentTimeMillis());
            X();
        }
        long length = this.f80656p.get() + ((long) bArr.length);
        if (((long) Math.ceil(length / 3.0d)) * 4 > 30720) {
            this.f80656p.compareAndSet(length - ((long) bArr.length), 0L);
            this.f80655o.set(System.currentTimeMillis());
            this.f80654n.onNext(Boolean.TRUE);
        } else {
            this.f80656p.addAndGet(bArr.length);
        }
        this.f80651k.incrementAndGet();
        this.f80648h.onNext(bArr);
        return bArr.length;
    }

    public void v() {
        this.f80653m.compareAndSet(false, true);
    }

    public void w() {
        this.f80653m.set(true);
        this.f80649i.e();
        this.f80650j.e();
        if (!this.f80648h.t1() && !this.f80648h.u1()) {
            this.f80648h.onComplete();
        }
        if (this.f80654n.t1() || this.f80654n.u1()) {
            return;
        }
        this.f80654n.onComplete();
    }

    public ze0.q<ATABaseResult> x() {
        return S().G(new df0.g() { // from class: k7.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80622a.C((ATABaseResult) obj);
            }
        });
    }
}
