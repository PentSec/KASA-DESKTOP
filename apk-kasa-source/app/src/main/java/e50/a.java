package e50;

import android.media.AudioRecord;
import android.media.audiofx.NoiseSuppressor;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import v70.d;

/* JADX INFO: compiled from: TPAudioRecorder.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements AudioRecord.OnRecordPositionUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f74946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f74947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f74950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f74951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f74952g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private b f74955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedBlockingQueue<AudioFrame> f74956k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f74957l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f74958m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final InterfaceC0463a f74960o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AudioRecord f74954i = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f74959n = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f74953h = false;

    /* JADX INFO: renamed from: e50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPAudioRecorder.java */
    public interface InterfaceC0463a {
        void b(boolean disable);

        void c(long recordTimeMs);
    }

    /* JADX INFO: compiled from: TPAudioRecorder.java */
    private class b extends Thread {
        public b() {
            super("tp-recorder");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int i11;
            byte[] bArr = new byte[a.this.f74952g];
            while (a.this.f74953h) {
                if (a.this.f74954i != null && a.this.f74954i.getState() != 0 && a.this.f74959n > 0 && (i11 = a.this.f74954i.read(bArr, 0, a.this.f74952g)) > 0) {
                    AudioFrame audioFrame = new AudioFrame(a.this.f74959n, ByteBuffer.wrap((byte[]) bArr.clone(), 0, i11));
                    audioFrame.setSampleFrequency(a.this.f74946a);
                    audioFrame.setSampleBit(a.this.f74950e);
                    long j11 = ((((((long) i11) * 8) * 1000) / ((long) a.this.f74950e)) / ((long) a.this.f74951f)) / ((long) a.this.f74946a);
                    if (a.this.f74960o != null) {
                        a.this.f74960o.c(a.this.f74959n);
                    }
                    a.this.f74956k.offer(audioFrame);
                    a.this.f74959n += j11;
                }
            }
        }
    }

    public a(int audioSource, int sampleRate, int channelConfig, int audioFormat, LinkedBlockingQueue<AudioFrame> outFrameQueue, InterfaceC0463a listener) throws Exception {
        this.f74956k = outFrameQueue;
        this.f74946a = sampleRate;
        this.f74949d = audioSource;
        this.f74947b = channelConfig;
        this.f74948c = audioFormat;
        this.f74960o = listener;
        m();
    }

    public static int k() {
        return o40.a.j();
    }

    public static a l(LinkedBlockingQueue<AudioFrame> outFrameQueue, boolean useMic, InterfaceC0463a listener) throws Exception {
        int i11 = useMic ? 1 : 7;
        d.c("AudioRecorder", "source " + i11);
        return new a(i11, 8000, 16, 2, outFrameQueue, listener);
    }

    private void m() throws Exception {
        NoiseSuppressor noiseSuppressorCreate;
        int i11 = this.f74948c;
        if (i11 == 2) {
            this.f74950e = 16;
        } else {
            this.f74950e = 8;
        }
        int i12 = this.f74947b;
        boolean enabled = true;
        if (i12 == 1) {
            this.f74951f = 1;
        } else {
            if (i12 != 12) {
                if (i12 != 16) {
                    if (i12 != 48) {
                        throw new Exception("Invalid channel config");
                    }
                }
                this.f74951f = 1;
            }
            this.f74951f = 2;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.f74946a, i12, i11);
        int iK = k();
        AudioRecord audioRecord = new AudioRecord(this.f74949d, this.f74946a, this.f74947b, this.f74948c, (((minBufferSize / iK) / 2) + 1) * iK * 2);
        this.f74954i = audioRecord;
        if (audioRecord.getState() != 1) {
            throw new Exception("AudioRecord initialization failed:" + this.f74954i.getState());
        }
        if (this.f74949d == 7 && (noiseSuppressorCreate = NoiseSuppressor.create(this.f74954i.getAudioSessionId())) != null) {
            enabled = noiseSuppressorCreate.getEnabled();
            noiseSuppressorCreate.release();
        }
        InterfaceC0463a interfaceC0463a = this.f74960o;
        if (interfaceC0463a != null) {
            interfaceC0463a.b(enabled);
        }
        this.f74952g = iK * 2;
        this.f74955j = new b();
    }

    public void n() {
        if (this.f74953h) {
            return;
        }
        this.f74954i.setRecordPositionUpdateListener(this);
        int i11 = this.f74946a;
        int i12 = i11 / 100;
        this.f74957l = (((long) i12) * 1000) / ((long) i11);
        this.f74954i.setPositionNotificationPeriod(i12);
        this.f74953h = true;
        this.f74954i.startRecording();
        this.f74955j.start();
        d.c("AudioRecorder", "Audio recorder start");
    }

    public void o() {
        this.f74954i.stop();
        this.f74953h = false;
        try {
            this.f74955j.join();
        } catch (InterruptedException e11) {
            d.c("AudioRecorder", "" + e11.toString());
        }
        this.f74954i.release();
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onPeriodicNotification(AudioRecord recorder) {
        if (this.f74958m == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f74957l;
            this.f74958m = jCurrentTimeMillis;
            this.f74959n = jCurrentTimeMillis;
        }
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onMarkerReached(AudioRecord recorder) {
    }
}
