package hb0;

import ab0.x;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpstreampreconnect.bean.TalkMode;
import df0.g;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import oa0.a;
import ze0.q;

/* JADX INFO: compiled from: DoubleTalkClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class e implements jb0.b, a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private jb0.b f77169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oa0.a f77170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final nc0.c f77171d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f77174g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77172e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f77173f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicBoolean f77175h = new AtomicBoolean(false);

    public e(String deviceIdMD5, String talkMode) {
        this.f77168a = deviceIdMD5;
        this.f77174g = talkMode;
        oa0.a aVar = new oa0.a(TalkMode.AEC.equals(talkMode), 8000, this);
        this.f77170c = aVar;
        aVar.m(m40.c.D(deviceIdMD5));
        aVar.o(m40.c.F(deviceIdMD5));
        aVar.n(m40.c.E(deviceIdMD5));
        aVar.l(m40.c.q(deviceIdMD5));
        aVar.p(m40.c.C(deviceIdMD5));
        this.f77171d = new jc0.b(3);
    }

    private float f() {
        try {
            int i11 = this.f77172e;
            int i12 = ((i11 / 2) - this.f77173f) / (i11 / 5);
            int i13 = 1;
            if (i12 == 1 || i12 == -1) {
                i12 = 0;
            }
            for (int i14 = 0; i14 < ((int) Math.log10(i12)); i14++) {
                i13 *= 10;
            }
            int i15 = i12 / i13;
            if (i15 > 0) {
                return (float) (1.0d / Math.pow(2.0d, i15));
            }
            if (i15 < 0) {
                return -i15;
            }
            return 1.0f;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 1.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(String devIdMD51) throws Exception {
        jb0.b bVar = this.f77169b;
        if (bVar != null) {
            bVar.onDoubleTalkClose(devIdMD51);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(final String deviceIdMD5, final int status, Integer integer) throws Exception {
        jb0.b bVar = this.f77169b;
        if (bVar != null) {
            bVar.onDoubleTalkCreateFailure(deviceIdMD5, status);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(String devIdMD51) throws Exception {
        jb0.b bVar = this.f77169b;
        if (bVar != null) {
            bVar.onDoubleTalkCreateSuccess(devIdMD51);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(final String deviceIdMD5, final int errCode, Integer integer) throws Exception {
        jb0.b bVar = this.f77169b;
        if (bVar != null) {
            bVar.onDoubleTalkSendDataFailure(deviceIdMD5, errCode, new Exception("SendDataFailure"));
        }
    }

    private void p(AudioFrame frame) {
        if (frame.isWatermark()) {
            q(frame.getRaw());
        } else {
            q(z40.b.a(frame.getRaw(), frame.getRaw().length));
        }
    }

    private void q(byte[] data) {
        byte[] bArrD;
        if (data == null || data.length == 0 || (bArrD = this.f77171d.d(data)) == null || bArrD.length == 0) {
            return;
        }
        x.P0().I0(this.f77168a, bArrD);
    }

    @Override // oa0.a.c
    public void d(AudioFrame frame) {
        p(frame);
    }

    public void g() {
        this.f77175h.set(false);
        this.f77170c.r();
        this.f77169b = null;
        x.P0().z1(this.f77168a);
        this.f77171d.destroy();
    }

    public boolean h() {
        return this.f77175h.get();
    }

    public void m(long timestamp, ByteBuffer trackData) {
        if (trackData == null || !TalkMode.AEC.equals(this.f77174g)) {
            return;
        }
        this.f77170c.i(new AudioFrame(timestamp, trackData));
    }

    public void n() {
        if (this.f77175h.get()) {
            return;
        }
        this.f77175h.set(true);
        x.P0().E0(this.f77168a, this, this.f77174g);
    }

    public void o() {
        this.f77170c.t(true);
        x.P0().W1(this.f77168a);
    }

    @Override // jb0.b
    public void onDoubleTalkClose(String deviceIdMD5) {
        q.h0(deviceIdMD5).o0(bf0.a.a()).M0(new g() { // from class: hb0.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77164a.i((String) obj);
            }
        });
    }

    @Override // jb0.b
    public void onDoubleTalkCreateFailure(final String deviceIdMD5, final int status) {
        q.h0(1).o0(bf0.a.a()).M0(new g() { // from class: hb0.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77161a.j(deviceIdMD5, status, (Integer) obj);
            }
        });
    }

    @Override // jb0.b
    public void onDoubleTalkCreateSuccess(String deviceIdMD5) {
        if (this.f77175h.get()) {
            this.f77170c.q();
        }
        q.h0(deviceIdMD5).o0(bf0.a.a()).M0(new g() { // from class: hb0.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77160a.k((String) obj);
            }
        });
        if (TalkMode.AEC.equals(this.f77174g)) {
            x.P0().U1(deviceIdMD5);
        }
    }

    @Override // jb0.b
    public void onDoubleTalkSendDataFailure(final String deviceIdMD5, final int errCode, Exception e11) {
        q.h0(1).o0(bf0.a.a()).M0(new g() { // from class: hb0.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f77165a.l(deviceIdMD5, errCode, (Integer) obj);
            }
        });
    }

    public void r(boolean mute) {
        this.f77170c.t(mute);
        if (mute) {
            x.P0().W1(this.f77168a);
        } else {
            x.P0().U1(this.f77168a);
        }
    }

    public void s(jb0.b callback) {
        this.f77169b = callback;
    }

    public void t(int maxVolume) {
        this.f77172e = maxVolume;
    }

    public void u(int volume) {
        this.f77173f = volume;
        this.f77170c.k(f());
    }

    public void v() {
        this.f77170c.t(false);
        x.P0().U1(this.f77168a);
    }
}
