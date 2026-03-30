package ie0;

import com.tplink.tmp.enumerate.EnumTMPAppV2PacketType;
import com.tplink.tmp.enumerate.EnumTMPBusinessLayerStatus;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import ie0.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.zip.CRC32;

/* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 extends o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private e f78180j;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private short f78181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private short f78182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LinkedBlockingQueue<ke0.d> f78183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private LinkedBlockingQueue<ke0.d> f78184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<f<ke0.d, ke0.d>> f78185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List<ke0.d> f78186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f78187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private c f78188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f78189i;

        /* JADX INFO: Access modifiers changed from: private */
        public ke0.d f() {
            ke0.d dVarPoll;
            if (this.f78183c.isEmpty()) {
                LinkedBlockingQueue<ke0.d> linkedBlockingQueue = this.f78184d;
                if (linkedBlockingQueue == null || linkedBlockingQueue.isEmpty()) {
                    return null;
                }
                dVarPoll = this.f78184d.poll();
                if (dVarPoll != null) {
                    this.f78185e.add(new f<>(dVarPoll, null));
                }
            } else {
                dVarPoll = this.f78183c.poll();
                if (dVarPoll != null) {
                    this.f78186f.add(dVarPoll);
                    this.f78185e.add(new f<>(dVarPoll, null));
                }
            }
            return dVarPoll;
        }

        private c g(byte[] bArr, int i11) {
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            return i11 != ((int) crc32.getValue()) ? new c(this.f78181a, -1100) : new c(this.f78181a, bArr);
        }

        private boolean h(ke0.d dVar) {
            ke0.b bVar = (ke0.b) dVar.a();
            int iH = bVar.h() / 8156;
            if (iH != 0) {
                int i11 = 0;
                while (i11 < iH) {
                    i11++;
                    this.f78184d.offer(new ke0.d(new ke0.b((byte) 1, (byte) 2, this.f78182b, (byte) 4, (byte) 0, this.f78181a, 0, 0, i11 * 8156), null));
                }
                return false;
            }
            byte[] bArrB = dVar.b();
            if ((bArrB != null ? bArrB.length : 0) != bVar.h()) {
                this.f78188h = new c(this.f78181a, -1215);
                this.f78187g = true;
                return true;
            }
            this.f78188h = g(bArrB, bVar.d());
            this.f78187g = true;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(ne0.b bVar, ke0.d dVar, ke0.d dVar2) {
            boolean z11;
            synchronized (this) {
                if (bVar.a() != 0) {
                    this.f78188h = new c(this.f78181a, bVar.a(), bVar.b());
                    this.f78187g = true;
                    return;
                }
                ke0.b bVar2 = (ke0.b) dVar2.a();
                if (EnumTMPAppV2PacketType.TYPE_DATA_PULL_ACK == bVar2.g() && this.f78186f.size() == 1 && (bVar2.h() == 0 || (dVar2.b() != null && dVar2.b().length == bVar2.h()))) {
                    this.f78188h = g(dVar2.b(), bVar2.d());
                    this.f78187g = true;
                    return;
                }
                Iterator<f<ke0.d, ke0.d>> it = this.f78185e.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    f<ke0.d, ke0.d> next = it.next();
                    if (dVar == ((f) next).f78196a) {
                        ((f) next).f78197b = dVar2;
                        break;
                    }
                }
                boolean z12 = false;
                if (EnumTMPAppV2PacketType.TYPE_DATA_PULL_ACK == bVar2.g()) {
                    if (this.f78184d == null) {
                        this.f78184d = new LinkedBlockingQueue<>();
                        h(dVar2);
                    } else {
                        if (this.f78189i && h(dVar2)) {
                            return;
                        }
                        if (!j()) {
                            Iterator<f<ke0.d, ke0.d>> it2 = this.f78185e.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z11 = true;
                                    break;
                                }
                                f<ke0.d, ke0.d> next2 = it2.next();
                                if (EnumTMPAppV2PacketType.TYPE_DATA_PULL == ((ke0.b) ((ke0.d) ((f) next2).f78196a).a()).g() && ((f) next2).f78197b == null) {
                                    z11 = false;
                                    break;
                                }
                            }
                            if (z11) {
                                int iH = bVar2.h();
                                byte[] bArr = new byte[iH];
                                int i11 = 0;
                                for (f<ke0.d, ke0.d> fVar : this.f78185e) {
                                    ke0.d dVar3 = (ke0.d) ((f) fVar).f78196a;
                                    ke0.d dVar4 = (ke0.d) ((f) fVar).f78197b;
                                    if (dVar4 != null && dVar3 != null) {
                                        ke0.b bVar3 = (ke0.b) dVar4.a();
                                        if (EnumTMPAppV2PacketType.TYPE_DATA_PULL_ACK == bVar3.g()) {
                                            byte[] bArrB = dVar4.b();
                                            int length = (bArrB == null ? 0 : bArrB.length) + i11;
                                            ke0.b bVar4 = (ke0.b) dVar3.a();
                                            if (length <= iH && (EnumTMPAppV2PacketType.TYPE_DATA_PULL != bVar4.g() || bVar4.i() == bVar3.i())) {
                                                if (bArrB != null) {
                                                    System.arraycopy(bArrB, 0, bArr, i11, bArrB.length);
                                                }
                                                i11 = length;
                                            }
                                            this.f78188h = new c(this.f78181a, -1215);
                                            this.f78187g = true;
                                            return;
                                        }
                                        continue;
                                    }
                                }
                                this.f78188h = new c(this.f78181a, bArr);
                                this.f78187g = true;
                            }
                        }
                    }
                } else if (!j()) {
                    Iterator<f<ke0.d, ke0.d>> it3 = this.f78185e.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z12 = true;
                            break;
                        }
                        f<ke0.d, ke0.d> next3 = it3.next();
                        if (EnumTMPAppV2PacketType.TYPE_DATA_PUSH == ((ke0.b) ((ke0.d) ((f) next3).f78196a).a()).g() && ((f) next3).f78197b == null) {
                            break;
                        }
                    }
                    if (z12 && this.f78184d == null) {
                        ke0.d dVar5 = new ke0.d(new ke0.b((byte) 1, (byte) 2, this.f78182b, (byte) 4, (byte) 0, this.f78181a, 0, 0, 0), null);
                        LinkedBlockingQueue<ke0.d> linkedBlockingQueue = new LinkedBlockingQueue<>();
                        this.f78184d = linkedBlockingQueue;
                        linkedBlockingQueue.offer(dVar5);
                        this.f78189i = true;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j() {
            LinkedBlockingQueue<ke0.d> linkedBlockingQueue;
            return (this.f78183c.isEmpty() && ((linkedBlockingQueue = this.f78184d) == null || linkedBlockingQueue.isEmpty())) ? false : true;
        }

        public c e() {
            return this.f78188h;
        }

        private b(short s11, short s12, byte[] bArr) {
            this.f78184d = null;
            this.f78185e = new ArrayList();
            this.f78186f = new ArrayList();
            int i11 = 0;
            this.f78187g = false;
            this.f78188h = null;
            this.f78189i = false;
            this.f78182b = s11;
            this.f78181a = s12;
            this.f78183c = new LinkedBlockingQueue<>();
            if (bArr == null || bArr.length <= 0) {
                this.f78183c.offer(new ke0.d(new ke0.b((byte) 1, (byte) 2, this.f78182b, (byte) 2, (byte) 0, this.f78181a, 0, 0, 0), null));
                return;
            }
            CRC32 crc32 = new CRC32();
            crc32.update(bArr);
            int value = (int) crc32.getValue();
            int i12 = 8156;
            int length = (bArr.length / 8156) + 1;
            int i13 = 0;
            while (i13 < length) {
                int i14 = i13 * 8156;
                byte[] bArr2 = i13 == length + (-1) ? new byte[bArr.length - i14] : new byte[i12];
                System.arraycopy(bArr, i14, bArr2, i11, bArr2.length);
                this.f78183c.offer(new ke0.d(new ke0.b((byte) 1, (byte) 2, this.f78182b, (byte) 2, (byte) 0, this.f78181a, value, bArr.length, i14), bArr2));
                i13++;
                i11 = 0;
                i12 = 8156;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
    static class d implements e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        i0 f78194c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private io.reactivex.subjects.c<c> f78192a = io.reactivex.subjects.a.x1().v1();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ExecutorService f78193b = Executors.newSingleThreadExecutor();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f78195d = 0;

        d(i0 i0Var) {
            this.f78194c = i0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ c d(final b bVar) throws Exception {
            while (!bVar.f78187g) {
                if (bVar.j()) {
                    synchronized (this) {
                        if (this.f78195d < 20) {
                            final ke0.d dVarF = bVar.f();
                            if (dVarF != null) {
                                this.f78195d++;
                                this.f78194c.q(dVarF).M0(new df0.g() { // from class: ie0.k0
                                    @Override // df0.g
                                    public final void accept(Object obj) throws Exception {
                                        this.f78202a.e(bVar, dVarF, (ne0.a) obj);
                                    }
                                });
                            }
                        } else {
                            notifyAll();
                            wait();
                        }
                    }
                } else {
                    synchronized (bVar) {
                        bVar.wait();
                    }
                }
            }
            return bVar.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(b bVar, ke0.d dVar, ne0.a aVar) throws Exception {
            synchronized (this) {
                this.f78195d--;
                notifyAll();
            }
            bVar.i(aVar, dVar, (ke0.d) aVar.e());
            synchronized (bVar) {
                bVar.notifyAll();
            }
        }

        @Override // ie0.i0.e
        public ze0.q<c> a(b bVar) {
            return ze0.q.h0(bVar).i0(new df0.l() { // from class: ie0.j0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f78200a.d((i0.b) obj);
                }
            });
        }

        @Override // ie0.i0.e
        public void clear() {
            this.f78192a.onError(new TPGeneralNetworkException(-1));
            this.f78193b.shutdown();
        }
    }

    /* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
    private interface e {
        ze0.q<c> a(b bVar);

        void clear();
    }

    /* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
    private static class f<F, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private F f78196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private S f78197b;

        f(F f11, S s11) {
            this.f78196a = f11;
            this.f78197b = s11;
        }
    }

    public i0(e2 e2Var) {
        super((byte) 1, (byte) 2, e2Var);
        this.f78179i = 3;
        this.f78180j = new d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(io.reactivex.disposables.b bVar) throws Exception {
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.b B(c cVar) throws Exception {
        return new ne0.b(cVar.a(), cVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(ne0.b bVar) throws Exception {
        if (bVar.a() == 0) {
            k();
        } else {
            m(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(Throwable th2) throws Exception {
        if (!(th2 instanceof TPGeneralNetworkException)) {
            m(new ne0.b(-1, th2.toString()));
        } else {
            TPGeneralNetworkException tPGeneralNetworkException = (TPGeneralNetworkException) th2;
            m(new ne0.b(tPGeneralNetworkException.getErrCode(), tPGeneralNetworkException.getErrMsg()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t E(Boolean bool) throws Exception {
        return this.f78221f.W0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t F(b bVar, Boolean bool) throws Exception {
        return this.f78180j.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ je0.e G(c cVar) throws Exception {
        return new je0.e(cVar.a(), cVar.b(), cVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ne0.a H(ne0.a aVar) throws Exception {
        if (aVar.a() != 0) {
            return new ne0.a(aVar.a());
        }
        ke0.d dVar = (ke0.d) aVar.e();
        ne0.a aVar2 = new ne0.a(aVar.a(), aVar.b());
        if (dVar.b() == null || dVar.b().length < 18) {
            aVar2.c(-1217);
            aVar2.d(je0.c.f79985g.get(-1217));
            return aVar2;
        }
        ke0.b bVar = new ke0.b(dVar.a(), dVar.b());
        ne0.b bVarA = je0.b.a(bVar.e());
        if (bVarA.a() != 0) {
            return new ne0.a(bVarA.a());
        }
        ke0.d dVar2 = new ke0.d(bVar, null);
        if (dVar.b().length > 18) {
            int length = dVar.b().length - 18;
            byte[] bArr = new byte[length];
            System.arraycopy(dVar.b(), 18, bArr, 0, length);
            dVar2.e(bArr);
        }
        aVar2.f(dVar2);
        return aVar2;
    }

    private short z() {
        synchronized (this) {
            int i11 = this.f78179i;
            if (65535 == i11) {
                this.f78179i = 0;
                return (short) -1;
            }
            this.f78179i = i11 + 1;
            return (short) i11;
        }
    }

    @Override // ie0.o
    public void c() {
        super.c();
        e eVar = this.f78180j;
        if (eVar != null) {
            eVar.clear();
            this.f78180j = null;
        }
    }

    @Override // ie0.o
    public ze0.q<ne0.b> g() {
        if (this.f78219d == EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED) {
            throw new RuntimeException("BusinessLayer can't be recycled!");
        }
        return this.f78180j.a(new b((short) 1, z(), null)).H(new df0.g() { // from class: ie0.a0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78126a.A((io.reactivex.disposables.b) obj);
            }
        }).i0(new df0.l() { // from class: ie0.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return i0.B((i0.c) obj);
            }
        }).G(new df0.g() { // from class: ie0.c0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78133a.C((ne0.b) obj);
            }
        }).E(new df0.g() { // from class: ie0.d0
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f78137a.D((Throwable) obj);
            }
        });
    }

    @Override // ie0.o
    public ze0.q<je0.e> n(je0.d dVar) {
        if (this.f78219d == EnumTMPBusinessLayerStatus.TMP_BUSINESS_LAYER_STATUS_DISCONNECTED) {
            return ze0.q.h0(new je0.e(this.f78222g.a(), this.f78222g.b()));
        }
        if (this.f78180j == null) {
            return ze0.q.h0(new je0.e(-1216));
        }
        final b bVar = new b(dVar.a(), z(), dVar.b());
        return this.f78220e.W0(1L).P(new df0.l() { // from class: ie0.e0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78142a.E((Boolean) obj);
            }
        }).P(new df0.l() { // from class: ie0.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f78160a.F(bVar, (Boolean) obj);
            }
        }).i0(new df0.l() { // from class: ie0.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return i0.G((i0.c) obj);
            }
        }).R0(jf0.a.c());
    }

    @Override // ie0.o
    public ze0.q<ne0.a<ke0.d>> q(ke0.d dVar) {
        return super.q(dVar).i0(new df0.l() { // from class: ie0.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return i0.H((ne0.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TMPAppV2BusinessLayer.java */
    static class c extends ne0.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private byte[] f78190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private short f78191d;

        public byte[] e() {
            return this.f78190c;
        }

        private c(short s11, int i11, String str) {
            super(i11, str);
            this.f78191d = s11;
        }

        private c(short s11, byte[] bArr) {
            this.f78191d = s11;
            this.f78190c = bArr;
        }

        private c(short s11, int i11) {
            super(i11);
            this.f78191d = s11;
        }
    }
}
