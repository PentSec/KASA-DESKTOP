package r90;

import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpp2pcommon.enumpkg.Resolution;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;
import com.tplink.libtpp2prelay.bean.RelayStrategy;
import com.tplink.libtpstreampreconnect.bean.TalkMode;

/* JADX INFO: compiled from: RelayContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class j extends h90.a implements j90.b {
    public static w90.a B;
    private boolean A;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f87789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RelayStrategy f87790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.libtpp2prelay.bean.a f87791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f87792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f87793m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private x90.c f87794n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private x90.a f87795o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private x90.f f87796p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private x90.e f87797q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x90.d f87798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x90.b f87799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private w90.b f87800t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final io.reactivex.disposables.a f87801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f87802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.tplink.libtpp2prelay.bean.c f87803w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f87804x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f87805y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f87806z;

    /* JADX INFO: compiled from: RelayContext.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87807a;

        static {
            int[] iArr = new int[RelayStrategy.values().length];
            f87807a = iArr;
            try {
                iArr[RelayStrategy.MQTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87807a[RelayStrategy.CIPC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87807a[RelayStrategy.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(m90.a cloudInfo, String clientHwaddr, String clientType, boolean isSubDevice) {
        super(cloudInfo, clientHwaddr, clientType);
        this.f87789i = "RELAY_CONTEXT";
        this.A = true;
        this.f87802v = isSubDevice;
        com.tplink.libtpp2prelay.bean.c cVar = new com.tplink.libtpp2prelay.bean.c();
        this.f87803w = cVar;
        cVar.t(f());
        com.tplink.libtpp2prelay.bean.a aVar = new com.tplink.libtpp2prelay.bean.a();
        this.f87791k = aVar;
        aVar.t(clientType);
        this.f87801u = new io.reactivex.disposables.a();
        this.f87804x = B.isMqttEnable();
        this.f87805y = B.isCipcEnable();
        this.f87806z = B.isOldProcessEnable();
        if (cloudInfo.v() && cloudInfo.g() == 1 && this.f87804x) {
            this.f87790j = RelayStrategy.MQTT;
            cVar.s(2);
        } else if (cloudInfo.v() && this.f87805y) {
            this.f87790j = RelayStrategy.CIPC;
            cVar.s(1);
        } else if (this.f87806z) {
            this.f87790j = RelayStrategy.NORMAL;
            cVar.s(0);
        }
        this.f87792l = false;
        this.f87793m = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        u(this.f87791k.clone());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(final int preConnection, Boolean aBoolean) throws Exception {
        if (aBoolean == null || !aBoolean.booleanValue()) {
            this.f87803w.l(f());
            F(preConnection);
        } else {
            this.f87803w.l(f());
            G(preConnection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(final int preConnection, Throwable throwable) throws Exception {
        F(preConnection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        u(this.f87791k.clone());
    }

    private void E(final int preConnection) {
        v70.d.c("RELAY_CONTEXT", "mqtt get url start");
        this.f87803w.m(f());
        this.f87801u.c(this.f87800t.a(this.f77106e.e().g(), preConnection == 2 ? this.f87791k.clone() : this.f87791k, preConnection).G(new df0.g() { // from class: r90.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87784a.B(preConnection, (Boolean) obj);
            }
        }).E(new df0.g() { // from class: r90.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f87786a.C(preConnection, (Throwable) obj);
            }
        }).R0(jf0.a.c()).L0());
    }

    private void F(int preConnection) {
        v70.d.c("RELAY_CONTEXT", "Mqtt get url failure");
        if (preConnection == 2) {
            n90.b.a(new Runnable() { // from class: r90.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f87788a.D();
                }
            });
        } else {
            K();
        }
    }

    private void G(int preConnection) {
        v70.d.c("RELAY_CONTEXT", "mqtt get url success");
        if (preConnection == 1) {
            y90.a.e(this.f77106e.e().g(), this.f87791k);
            this.f87803w.u(f());
            this.f77107f.c();
        } else if (preConnection != 2) {
            this.f87792l = false;
            n90.b.a(new b(this));
        }
    }

    @Deprecated
    private void H() {
        if (this.f77108g) {
            return;
        }
        this.f87803w.o(f());
        if (!this.f87802v) {
            x90.e eVar = new x90.e(this.f77106e, this.f87791k);
            this.f87797q = eVar;
            eVar.e(this.f77105d);
            this.f87797q.f();
            this.f87803w.n(f());
            if (this.f87797q.d()) {
                I();
            } else {
                v70.d.c("RELAY_CONTEXT", "pass through request relay failed");
                this.f87803w.k(f());
                this.f77107f.a();
            }
            this.f87797q.b();
            return;
        }
        x90.f fVar = new x90.f(this.f77106e, this.f87791k);
        this.f87796p = fVar;
        fVar.f(this.f77105d);
        this.f87796p.g(this.f77109h);
        this.f87796p.h();
        this.f87803w.n(f());
        if (!this.f87796p.e()) {
            v70.d.c("RELAY_CONTEXT", "pass through request relay failed in sub device");
            this.f87803w.k(f());
            this.f77107f.a();
        } else if (this.f77109h) {
            y90.a.f(this.f77106e.e().g(), this.f87791k);
            this.f87803w.u(f());
            this.f77107f.c();
        } else {
            I();
        }
        this.f87796p.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (this.f77108g) {
            return;
        }
        this.f87803w.q(f());
        x90.d dVar = new x90.d(this.f77106e, this.f87791k);
        this.f87798r = dVar;
        dVar.l(this.f77105d);
        this.f87798r.k(this.f77107f);
        this.f87798r.m(this);
        this.f87798r.n();
        long jF = f();
        if (this.f87798r.e()) {
            this.f87803w.p(jF);
            this.f87803w.u(jF);
            v70.d.c("RELAY_CONTEXT", "request relay success");
            v70.d.b("RELAY_CONTEXT", this.f87803w);
            this.f87803w.u(f());
            this.f77107f.c();
            x90.b bVar = new x90.b(this.f77106e, this.f87791k);
            this.f87799s = bVar;
            n90.b.a(bVar);
            this.f87798r.i();
            return;
        }
        this.f87803w.p(jF);
        this.f87803w.k(jF);
        v70.d.c("RELAY_CONTEXT", "request relay failure");
        v70.d.b("RELAY_CONTEXT", this.f87803w);
        if (this.f87792l) {
            v70.d.c("RELAY_CONTEXT", "使用预连接拉流失败");
            RelayStrategy relayStrategy = this.f87790j;
            if (relayStrategy == RelayStrategy.MQTT || relayStrategy == RelayStrategy.CIPC) {
                y90.a.c(this.f77106e.e().g());
            } else {
                y90.a.d(this.f77106e.e().g());
            }
        }
        RelayStrategy relayStrategy2 = this.f87790j;
        RelayStrategy relayStrategy3 = RelayStrategy.NORMAL;
        if (relayStrategy2 == relayStrategy3) {
            y90.a.d(this.f77106e.e().g());
        }
        if (!z() && this.f87790j != relayStrategy3) {
            K();
        } else {
            this.f87803w.k(f());
            this.f77107f.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public void J() {
        this.f87791k = y90.a.b(this.f77106e.e().g());
        I();
    }

    private void K() {
        v();
        int i11 = a.f87807a[this.f87790j.ordinal()];
        if (i11 == 1) {
            this.f87790j = RelayStrategy.CIPC;
        } else if (i11 != 2) {
            this.f87790j = RelayStrategy.NORMAL;
        } else {
            int i12 = this.f87793m + 1;
            this.f87793m = i12;
            if (i12 >= 2) {
                this.f87790j = RelayStrategy.NORMAL;
            }
        }
        s();
    }

    private void s() {
        int i11 = a.f87807a[this.f87790j.ordinal()];
        if (i11 == 1) {
            if (this.f87800t == null) {
                K();
                return;
            }
            com.tplink.libtpp2prelay.bean.a aVarA = y90.a.a(this.f77106e.e().g());
            if (!this.f77109h && this.f87791k.r() == StreamType.STREAM_TYPE_PREVIEW.getValue() && aVarA != null && !aVarA.s()) {
                this.f87791k = aVarA;
                this.f87792l = true;
                this.f87803w.v(1);
                n90.b.a(new b(this));
                E(2);
                return;
            }
            if (this.f77109h) {
                E(1);
                return;
            }
            this.f87803w.v(0);
            this.f87792l = false;
            E(0);
            return;
        }
        if (i11 == 2) {
            com.tplink.libtpp2prelay.bean.a aVarA2 = y90.a.a(this.f77106e.e().g());
            if (this.f77109h || this.f87791k.r() != StreamType.STREAM_TYPE_PREVIEW.getValue() || aVarA2 == null || aVarA2.s()) {
                this.f87803w.v(0);
                this.f87792l = false;
                n90.b.a(new Runnable() { // from class: r90.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f87781a.t();
                    }
                });
                return;
            } else {
                this.f87791k = aVarA2;
                this.f87792l = true;
                this.f87803w.v(1);
                n90.b.a(new Runnable() { // from class: r90.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f87780a.A();
                    }
                });
                n90.b.a(new b(this));
                return;
            }
        }
        if (i11 != 3) {
            return;
        }
        com.tplink.libtpp2prelay.bean.a aVarB = y90.a.b(this.f77106e.e().g());
        if (this.f77109h || this.f87791k.r() != StreamType.STREAM_TYPE_PREVIEW.getValue() || aVarB == null || aVarB.s()) {
            this.f87803w.v(0);
            this.f87792l = false;
            n90.b.a(new Runnable() { // from class: r90.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f87783a.w();
                }
            });
        } else {
            this.f87791k = aVarB;
            this.f87803w.v(1);
            this.f87792l = true;
            n90.b.a(new Runnable() { // from class: r90.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f87782a.J();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (this.f77108g) {
            return;
        }
        this.f87803w.m(f());
        x90.a aVar = new x90.a(this.f77106e, this.f87791k);
        this.f87795o = aVar;
        aVar.g(this.f77109h);
        this.f87795o.f(this.f77105d);
        this.f87795o.h();
        this.f87803w.l(f());
        if (!this.f87795o.e()) {
            if (!z()) {
                K();
                return;
            } else {
                this.f87803w.k(f());
                this.f77107f.a();
                return;
            }
        }
        if (!this.f77109h) {
            I();
            return;
        }
        y90.a.e(this.f77106e.e().g(), this.f87791k);
        this.f87803w.u(f());
        this.f77107f.c();
    }

    private void u(com.tplink.libtpp2prelay.bean.a param) {
        if (this.f77108g) {
            return;
        }
        x90.a aVar = new x90.a(this.f77106e, param);
        this.f87795o = aVar;
        aVar.g(this.f77109h);
        this.f87795o.f(this.f77105d);
        this.f87795o.h();
    }

    private void v() {
        x90.a aVar = this.f87795o;
        if (aVar != null) {
            aVar.c();
        }
        x90.c cVar = this.f87794n;
        if (cVar != null) {
            cVar.b();
        }
        x90.f fVar = this.f87796p;
        if (fVar != null) {
            fVar.c();
        }
        x90.e eVar = this.f87797q;
        if (eVar != null) {
            eVar.b();
        }
        x90.d dVar = this.f87798r;
        if (dVar != null) {
            dVar.b();
        }
        x90.b bVar = this.f87799s;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public void w() {
        if (this.f77108g) {
            return;
        }
        v70.d.c("RELAY_CONTEXT", "request node url...");
        this.f87803w.m(f());
        x90.c cVar = new x90.c(this.f77106e, this.f87791k);
        this.f87794n = cVar;
        cVar.e(this.f77105d);
        this.f87794n.f();
        this.f87803w.l(f());
        if (!this.f87794n.d()) {
            this.f87803w.k(f());
            this.f77107f.a();
        } else {
            this.f77106e.P(this.f87791k.k());
            this.f77106e.C(this.f87791k.k());
            H();
        }
    }

    private void y(m90.b device, int streamType, int resolution) {
        this.f87803w.i(device.g());
        String strL = this.f77106e.l();
        y90.b bVar = new y90.b();
        r90.a aVar = new r90.a();
        device.z(this.f87802v);
        if (this.f87800t == null) {
            this.f87790j = RelayStrategy.CIPC;
        }
        if (!this.f87802v) {
            this.f77109h = false;
        }
        this.f87803w.r(this.f77109h);
        StreamType streamTypeFromValue = StreamType.fromValue(streamType);
        StreamType streamType2 = StreamType.STREAM_TYPE_PLAYBACK;
        device.t(streamTypeFromValue == streamType2 ? 0 : -1);
        if (device.f().isEmpty()) {
            device.x("n-wap-gw.tplinkcloud.com");
        }
        this.f77106e.B(device);
        StreamType streamTypeFromValue2 = StreamType.fromValue(streamType);
        StreamType streamType3 = StreamType.STREAM_TYPE_AUDIO;
        int i11 = (streamTypeFromValue2 == streamType3 || StreamType.fromValue(streamType) == StreamType.STREAM_TYPE_USR_DEF_AUDIO) ? 262162 : Resolution.fromKey(resolution) == Resolution.HD ? 273 : Resolution.fromKey(resolution) == Resolution.VGA ? BR.moveListener : 17;
        this.f87791k.u(this.f77106e.g() == 1 ? 2 : 1);
        this.f87791k.G(3600);
        this.f87791k.z(strL);
        this.f87791k.y(i11);
        this.f87791k.J(resolution);
        this.f87791k.L(streamType);
        this.f87791k.I(bVar);
        if (streamType == streamType3.getValue()) {
            aVar.b(this.f77106e.e().b() == 0 ? TalkMode.HALP_DUPLEX : TalkMode.AEC);
        }
        if (streamType == StreamType.STREAM_TYPE_USR_DEF_AUDIO.getValue()) {
            aVar.d(this.f77106e.e().o());
            aVar.c(this.f77106e.e().p());
            aVar.a(this.f77106e.e().n());
        }
        if (streamType == streamType2.getValue()) {
            aVar.e(Long.valueOf(this.f77106e.e().m()));
        }
        this.f87791k.w(n90.a.a(aVar));
        y90.c.a(this.f77106e, bVar, i11, strL, 0, 3600);
    }

    private boolean z() {
        return this.f77105d.a() == -52405 || this.f77105d.a() == -52407 || this.f77105d.a() == -52411;
    }

    public void L(w90.b relayCallback) {
        this.f87800t = relayCallback;
    }

    @Override // j90.b
    public void a() {
        v();
        I();
    }

    @Override // h90.a
    public void b(m90.b device, int streamType, int resolution) {
        v70.d.c("RELAY_CONTEXT", "Build Relay Connection Start!!!");
        y(device, streamType, resolution);
        s();
    }

    @Override // h90.a
    public void e() {
        this.f77108g = true;
        this.f87801u.dispose();
        v();
    }

    @Override // h90.a
    public void g(byte[] data) {
        x90.d dVar = this.f87798r;
        if (dVar == null) {
            return;
        }
        if (!this.A) {
            dVar.j(data);
            return;
        }
        String strC = dVar.c();
        String str = new String(data);
        int iIndexOf = str.indexOf(SSLClient.THE_END) + 4;
        this.f77107f.b(strC.getBytes());
        this.f87798r.j(str.substring(iIndexOf).getBytes());
        this.A = false;
    }

    public com.tplink.libtpp2prelay.bean.c x() {
        return this.f87803w;
    }
}
