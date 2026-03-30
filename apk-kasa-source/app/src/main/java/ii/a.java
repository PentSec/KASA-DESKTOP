package ii;

import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AACEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediaCodec f78298e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0531a f78304k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f78294a = MediaMimeType.AUDIO_AAC;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f78295b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f78296c = 8000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f78297d = 16000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f78301h = 8000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f78302i = 16000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f78303j = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f78300g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f78299f = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f78305l = 0;

    /* JADX INFO: renamed from: ii.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AACEncoder.java */
    public interface InterfaceC0531a {
        void a(MediaFormat mediaFormat);

        void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long j11);
    }

    public a(InterfaceC0531a interfaceC0531a) {
        this.f78304k = interfaceC0531a;
    }

    private void b() {
        MediaCodec mediaCodec = this.f78298e;
        if (mediaCodec == null) {
            return;
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(c());
        if (iDequeueInputBuffer >= 0) {
            this.f78298e.getInputBuffer(iDequeueInputBuffer).clear();
            this.f78298e.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.f78298e.dequeueOutputBuffer(bufferInfo, c());
        while (iDequeueOutputBuffer >= 0) {
            this.f78298e.getOutputBuffer(iDequeueOutputBuffer);
            this.f78298e.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.f78298e.dequeueOutputBuffer(bufferInfo, c());
        }
    }

    private long c() {
        return this.f78299f ? 50L : 8000L;
    }

    private String d(int i11, int i12) {
        return new MediaCodecList(0).findEncoderForFormat(MediaFormat.createAudioFormat(MediaMimeType.AUDIO_AAC, i11, i12));
    }

    private boolean f(int i11, int i12, int i13) {
        this.f78301h = i11;
        this.f78302i = i12;
        this.f78303j = i13;
        try {
            this.f78298e = MediaCodec.createByCodecName(d(i11, i13));
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MediaMimeType.AUDIO_AAC, this.f78301h, this.f78303j);
            mediaFormatCreateAudioFormat.setString("mime", MediaMimeType.AUDIO_AAC);
            mediaFormatCreateAudioFormat.setInteger(FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f78302i);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 8192);
            mediaFormatCreateAudioFormat.setInteger("pcm-encoding", 2);
            this.f78298e.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.f78298e.start();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void g() {
        MediaCodec mediaCodec = this.f78298e;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f78298e.release();
                this.f78298e = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void a(byte[] bArr, long j11) {
        MediaCodec mediaCodec;
        InterfaceC0531a interfaceC0531a;
        if (!this.f78300g || (mediaCodec = this.f78298e) == null) {
            return;
        }
        if (this.f78305l == 0) {
            this.f78305l = j11;
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(c());
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f78298e.getInputBuffer(iDequeueInputBuffer);
            inputBuffer.clear();
            inputBuffer.put(bArr);
            this.f78298e.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j11 - this.f78305l, 0);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.f78298e.dequeueOutputBuffer(bufferInfo, c());
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = this.f78298e.getOutputBuffer(iDequeueOutputBuffer);
            InterfaceC0531a interfaceC0531a2 = this.f78304k;
            if (interfaceC0531a2 != null) {
                interfaceC0531a2.c(outputBuffer, bufferInfo, this.f78305l + bufferInfo.presentationTimeUs);
            }
            this.f78298e.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.f78298e.dequeueOutputBuffer(bufferInfo, c());
        }
        if (iDequeueOutputBuffer != -2 || (interfaceC0531a = this.f78304k) == null) {
            return;
        }
        interfaceC0531a.a(this.f78298e.getOutputFormat());
    }

    public boolean e() {
        return this.f78300g;
    }

    public boolean h(int i11, int i12, int i13, boolean z11) {
        this.f78299f = z11;
        boolean zF = f(i11, i12, i13);
        this.f78300g = zF;
        return zF;
    }

    public void i() {
        this.f78300g = false;
        this.f78305l = 0L;
        b();
        g();
    }
}
