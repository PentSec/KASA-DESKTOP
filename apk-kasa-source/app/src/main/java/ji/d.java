package ji;

import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import c50.a;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioProcessFrame;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: compiled from: AudioPlayer.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends p implements AudioTrack.OnPlaybackPositionUpdateListener {
    private static final String Z = "d";
    private float A;
    private float B;
    private e H;
    private final ji.b I;
    private c50.a<AudioFrame> L;
    private int M;
    private int P;
    private Queue<b> Q;
    private final Object W;
    private int X;
    private int Y;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private AudioTrack f80047y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f80048z;

    /* JADX INFO: compiled from: AudioPlayer.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f80049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f80050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f80051c;

        private b() {
        }
    }

    public d(TPStreamingContext tPStreamingContext, zd0.a aVar, ji.b bVar) {
        super(tPStreamingContext, null, aVar);
        this.f80048z = false;
        this.M = 8000;
        this.P = 0;
        this.Q = new LinkedList();
        this.W = new Object();
        this.X = 0;
        this.Y = 0;
        this.I = bVar;
        this.H = new f();
        this.A = 1.0f;
        this.B = AudioTrack.getMaxVolume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(AudioFrame audioFrame) {
        if (this.f80048z) {
            Arrays.fill(audioFrame.getRaw(), (byte) 0);
            this.f80047y.write(audioFrame.getRaw(), 0, audioFrame.size());
        } else {
            this.f80047y.write(audioFrame.getRaw(), 0, audioFrame.size());
        }
        b bVar = new b();
        bVar.f80049a = audioFrame.getTimestamp();
        bVar.f80051c = audioFrame.getRaw();
        bVar.f80050b = (audioFrame.duration() * this.M) / 1000;
        synchronized (this.W) {
            this.Q.offer(bVar);
            this.Y += bVar.f80050b;
        }
    }

    private void t(byte[] bArr, long j11) {
        if (bArr.length <= 0) {
            return;
        }
        AudioFrame audioFrame = new AudioFrame();
        audioFrame.setTimestamp(j11);
        audioFrame.setByteBuffer(ByteBuffer.wrap((byte[]) bArr.clone()));
        c50.a<AudioFrame> aVar = this.L;
        if (aVar != null) {
            aVar.k(audioFrame);
        }
    }

    @Override // ji.p
    protected boolean d(MediaData mediaData) {
        MediaFormat mediaFormatF;
        MediaDataFormat mediaDataFormat = mediaData.getMediaDataFormat();
        if (MediaDataFormat.AUDIO_AAC == mediaDataFormat) {
            mediaFormatF = fi.b.c(mediaData);
            this.f80047y = fi.b.a(mediaData);
        } else {
            if (MediaDataFormat.AUDIO_G711A != mediaDataFormat && MediaDataFormat.AUDIO_G711U != mediaDataFormat) {
                return false;
            }
            mediaFormatF = fi.b.f(mediaData);
            this.f80047y = fi.b.i(mediaData);
        }
        if (mediaFormatF == null || this.f80047y == null) {
            return false;
        }
        try {
            this.M = mediaFormatF.getInteger("sample-rate");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.P = this.M / 100;
        this.f80047y.setPlaybackPositionUpdateListener(this);
        this.f80047y.setPositionNotificationPeriod(this.P);
        c50.a<AudioFrame> aVar = new c50.a<>();
        this.L = aVar;
        aVar.s(this.M);
        this.L.c(2);
        this.L.c(6);
        this.L.t(fi.b.d());
        this.L.c(7);
        this.L.p(new a.InterfaceC0045a() { // from class: ji.c
            @Override // c50.a.InterfaceC0045a
            public final void a(AudioProcessFrame audioProcessFrame) {
                this.f80046a.s((AudioFrame) audioProcessFrame);
            }
        });
        return this.H.a(this, mediaFormatF);
    }

    @Override // ji.p
    protected void e(int i11) {
        ByteBuffer byteBuffer = this.f80068e[i11];
        int i12 = this.f80066c.size;
        byte[] bArr = new byte[i12];
        byteBuffer.get(bArr);
        byteBuffer.clear();
        int i13 = this.f80066c.offset;
        int i14 = i12 - i13;
        byte[] bArr2 = new byte[i14];
        System.arraycopy(bArr, i13, bArr2, 0, i14);
        t(bArr2, this.f80066c.presentationTimeUs / 1000);
        this.f80065b.releaseOutputBuffer(i11, false);
    }

    @Override // ji.p
    protected void f() {
        this.f80068e = this.f80065b.getOutputBuffers();
    }

    @Override // ji.p
    protected void g() {
        this.f80047y.setPlaybackRate(this.f80065b.getOutputFormat().getInteger("sample-rate"));
    }

    @Override // ji.p
    protected void i(MediaData mediaData) {
        byte[] rawData;
        if (mediaData == null) {
            return;
        }
        if (MediaDataFormat.AUDIO_AAC != mediaData.getMediaDataFormat() || (rawData = mediaData.getRawData()) == null || rawData.length < 0 || rawData[0] != -1) {
            return;
        }
        byte b11 = rawData[1];
        if (b11 == -15 || b11 == -7) {
            int length = rawData.length - 7;
            byte[] bArr = new byte[length];
            System.arraycopy(rawData, 7, bArr, 0, length);
            mediaData.setRawData(bArr);
        }
    }

    @Override // ji.p
    protected void j(MediaData mediaData) {
        byte[] rawData;
        if (mediaData == null) {
            return;
        }
        MediaDataFormat mediaDataFormat = mediaData.getMediaDataFormat();
        if (MediaDataFormat.AUDIO_G711A == mediaDataFormat) {
            byte[] rawData2 = mediaData.getRawData();
            if (rawData2 == null) {
                return;
            }
            t(fi.a.a(rawData2, rawData2.length), mediaData.getPtsUs() / 1000);
            return;
        }
        if (MediaDataFormat.AUDIO_G711U != mediaDataFormat || (rawData = mediaData.getRawData()) == null) {
            return;
        }
        t(fi.a.b(rawData, rawData.length), mediaData.getPtsUs() / 1000);
    }

    @Override // ji.p
    protected void m() {
        this.L.p(null);
        AudioTrack audioTrack = this.f80047y;
        try {
            if (audioTrack != null) {
                try {
                    audioTrack.stop();
                } catch (IllegalStateException e11) {
                    com.tplink.hellotp.util.r.c(Z, "Failed to stop audioTrack", e11);
                }
            }
        } finally {
            this.f80047y.release();
            this.f80047y = null;
        }
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
        byte[] bArr;
        this.X += this.P;
        while (true) {
            b bVarPeek = this.Q.peek();
            if (bVarPeek == null) {
                return;
            }
            int i11 = this.X;
            int i12 = bVarPeek.f80050b;
            int i13 = i11 - i12;
            this.X = i13;
            if (i13 < 0) {
                this.X = i13 + i12;
                return;
            }
            synchronized (this.W) {
                this.Q.poll();
                this.Y -= bVarPeek.f80050b;
                if (this.B <= 0.0f && (bArr = bVarPeek.f80051c) != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                byte[] bArr2 = bVarPeek.f80051c;
                if (bArr2 != null) {
                    this.I.m0(bArr2, ((((long) (bArr2.length * 8)) * 1000) / 16) / ((long) this.M));
                }
            }
        }
    }

    boolean r(MediaFormat mediaFormat) throws IOException {
        String string = mediaFormat.getString("mime");
        String str = Z;
        com.tplink.hellotp.util.r.a(str, "AudioPlayer with " + string);
        if (MediaMimeType.AUDIO_AAC.equals(string)) {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(MediaMimeType.AUDIO_AAC);
            this.f80065b = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 0);
            this.f80065b.start();
            this.f80067d = this.f80065b.getInputBuffers();
            this.f80068e = this.f80065b.getOutputBuffers();
            this.f80066c = new MediaCodec.BufferInfo();
        } else {
            if (!MediaMimeType.AUDIO_G711_ALAW.equals(string) && !MediaMimeType.AUDIO_G711_MLAW.equals(string)) {
                return false;
            }
            this.f80079w = true;
        }
        this.f80047y.play();
        if (this.f80065b != null) {
            com.tplink.hellotp.util.r.a(str, "AudioPlayer is initialized!" + this.f80065b.getName());
        }
        return true;
    }

    public void u(boolean z11) {
        this.f80048z = z11;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
    }
}
