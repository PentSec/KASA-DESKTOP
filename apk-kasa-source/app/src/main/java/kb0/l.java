package kb0;

import ab0.x;
import android.os.Handler;
import android.os.Looper;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import oa0.a;

/* JADX INFO: compiled from: UsrAudioClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class l implements mb0.a, a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private kb0.b f80747b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private oa0.a f80749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f80750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f80751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f80752g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f80754i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f80757l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f80753h = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f80755j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f80756k = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Handler f80759n = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicBoolean f80758m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final nc0.c f80748c = new jc0.b(3);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UsrAudioClient.java */
    class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f80760a;

        public a() {
            super("g711-render");
            this.f80760a = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (l.this.f80747b != null) {
                l.this.f80747b.onUsrAudioPlay(l.this.f80746a, l.this.f80757l);
            }
        }

        public void c() {
            this.f80760a = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                kb0.a aVar = new kb0.a(8000, 2);
                aVar.d();
                byte[] bArr = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream(l.this.f80750e);
                do {
                    int i11 = fileInputStream.read(bArr);
                    if (l.this.f80755j) {
                        synchronized (l.this.f80756k) {
                            l.this.f80756k.wait();
                        }
                    }
                    if (!this.f80760a) {
                        break;
                    }
                    aVar.c(Arrays.copyOf(bArr, i11));
                    l.this.f80757l += (i11 * 2) / l.this.Q(8000, 16);
                    l.this.S(new Runnable() { // from class: kb0.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f80745a.b();
                        }
                    });
                    if (i11 <= 0) {
                        break;
                    }
                } while (this.f80760a);
                fileInputStream.close();
                aVar.b();
                aVar.a();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: UsrAudioClient.java */
    private class b extends Thread {
        public b() {
            super("record-sender");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                FileInputStream fileInputStream = new FileInputStream(l.this.f80750e);
                byte[] bArr = new byte[1024];
                boolean zT = false;
                while (l.this.f80758m.get()) {
                    if (zT) {
                        synchronized (l.this.f80753h) {
                            l.this.f80753h.wait(10L);
                        }
                    }
                    int i11 = fileInputStream.read(bArr);
                    if (i11 <= 0) {
                        break;
                    } else {
                        zT = l.this.T(bArr, i11);
                    }
                }
                fileInputStream.close();
                l.this.D();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public l(String deviceIdMD5) {
        this.f80746a = deviceIdMD5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        if (x.P0().F0(this.f80746a)) {
            return;
        }
        S(new Runnable() { // from class: kb0.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f80743a.E();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onAudioSendFailure(this.f80746a, -1, new Exception("finishUsrAudio failed"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(final String deviceIdMD5, final int status) {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onCreateFailure(deviceIdMD5, status);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(final String deviceIdMD5, final String audioFileId, final String audioFileIndex) {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onCreateSuccess(deviceIdMD5, audioFileId, audioFileIndex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(final String deviceIdMD5, final int errCode, final Exception e11) {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onAudioSendFailure(deviceIdMD5, errCode, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(final String deviceIdMD5) {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onAudioSendFinish(deviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onUsrAudioRecordProgress(this.f80746a, this.f80751f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onUsrAudioPlay(this.f80746a, this.f80757l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        kb0.b bVar = this.f80747b;
        if (bVar != null) {
            bVar.onUsrAudioRecordCreate(this.f80746a, this.f80750e);
        }
    }

    private void P(AudioFrame frame) {
        if (frame.isWatermark()) {
            return;
        }
        this.f80751f += frame.duration();
        S(new Runnable() { // from class: kb0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f80744a.J();
            }
        });
        byte[] bArrA = z40.b.a(frame.getRaw(), frame.getRaw().length);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.f80750e, true);
            fileOutputStream.write(bArrA);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Q(int sampleRate, int bit) {
        return (sampleRate * (bit / 8)) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        Handler handler = this.f80759n;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean T(byte[] data, int length) {
        if (data != null && data.length != 0 && length != 0) {
            if (data.length > length) {
                data = Arrays.copyOf(data, length);
            }
            byte[] bArrD = this.f80748c.d(data);
            if (bArrD != null && bArrD.length != 0) {
                x.P0().J0(this.f80746a, bArrD);
                return true;
            }
        }
        return false;
    }

    public void B() {
        this.f80758m.set(false);
        synchronized (this.f80753h) {
            this.f80753h.notifyAll();
        }
        this.f80747b = null;
        x.P0().H1(this.f80746a);
        this.f80748c.destroy();
        this.f80759n.removeCallbacksAndMessages(null);
        this.f80759n = null;
    }

    public void C() {
        String str = this.f80750e;
        if (str != null) {
            o40.a.h(str);
            this.f80750e = null;
        }
    }

    public void M(String name, String type, String audioFilePath) {
        N(name, type, null, audioFilePath);
    }

    public void N(String name, String type, String audioID, String audioFilePath) {
        if (this.f80758m.get()) {
            return;
        }
        this.f80758m.set(true);
        U(audioFilePath);
        x.P0().K0(this.f80746a, name, type, audioID, this);
    }

    public void O() {
        a aVar = this.f80754i;
        if (aVar == null || !aVar.isAlive()) {
            return;
        }
        this.f80755j = true;
        synchronized (this.f80756k) {
            this.f80756k.notifyAll();
        }
    }

    public void R() {
        a aVar = this.f80754i;
        if (aVar == null || !aVar.isAlive()) {
            W();
            return;
        }
        this.f80755j = false;
        synchronized (this.f80756k) {
            this.f80756k.notifyAll();
        }
    }

    public void U(String audioFilePath) {
        if (this.f80750e != null || audioFilePath == null) {
            return;
        }
        this.f80750e = audioFilePath;
    }

    public void V(kb0.b callback) {
        this.f80747b = callback;
    }

    public void W() {
        if (this.f80750e == null) {
            return;
        }
        if (this.f80754i == null) {
            this.f80754i = new a();
        } else {
            this.f80755j = false;
            synchronized (this.f80756k) {
                this.f80756k.notifyAll();
            }
            try {
                this.f80754i.interrupt();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            this.f80754i = new a();
        }
        this.f80757l = 0;
        S(new Runnable() { // from class: kb0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f80728a.K();
            }
        });
        this.f80754i.start();
    }

    public void X() {
        String str = this.f80750e;
        if (str != null) {
            o40.a.h(str);
            this.f80750e = null;
        }
        this.f80750e = o40.a.g() + File.separator + System.currentTimeMillis() + ".g711";
        S(new Runnable() { // from class: kb0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f80729a.L();
            }
        });
        this.f80751f = 0;
        if (this.f80749d != null) {
            a0();
        }
        oa0.a aVar = new oa0.a(8000, this);
        this.f80749d = aVar;
        aVar.t(false);
        this.f80749d.q();
    }

    public void Y() {
        b bVar = this.f80752g;
        if (bVar != null) {
            bVar.start();
        }
    }

    public void Z() {
        a aVar = this.f80754i;
        if (aVar == null || !aVar.isAlive()) {
            return;
        }
        this.f80754i.c();
        this.f80755j = false;
        synchronized (this.f80756k) {
            this.f80756k.notifyAll();
        }
        this.f80754i.interrupt();
        this.f80754i = null;
    }

    @Override // mb0.a
    public void a(final String deviceIdMD5, final String audioFileId, final String audioFileIndex) {
        this.f80752g = new b();
        S(new Runnable() { // from class: kb0.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f80735a.G(deviceIdMD5, audioFileId, audioFileIndex);
            }
        });
    }

    public void a0() {
        oa0.a aVar = this.f80749d;
        if (aVar != null) {
            aVar.t(true);
            this.f80749d.r();
            this.f80749d = null;
        }
    }

    @Override // mb0.a
    public void b(final String deviceIdMD5, final int status) {
        S(new Runnable() { // from class: kb0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f80730a.F(deviceIdMD5, status);
            }
        });
    }

    @Override // mb0.a
    public void c(final String deviceIdMD5) {
        S(new Runnable() { // from class: kb0.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f80733a.I(deviceIdMD5);
            }
        });
    }

    @Override // oa0.a.c
    public void d(AudioFrame frame) {
        P(frame);
    }

    @Override // mb0.a
    public void e(final String deviceIdMD5, final int errCode, final Exception e11) {
        S(new Runnable() { // from class: kb0.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f80739a.H(deviceIdMD5, errCode, e11);
            }
        });
        synchronized (this.f80753h) {
            this.f80753h.notifyAll();
        }
    }

    @Override // mb0.a
    public void f(String deviceIdMD5, int processedLen) {
        synchronized (this.f80753h) {
            this.f80753h.notifyAll();
        }
    }
}
