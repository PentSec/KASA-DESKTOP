package z40;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.text.TextUtils;
import android.view.Surface;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: AACEncoder.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MediaCodec f93557e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0820a f93563k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93553a = MediaMimeType.AUDIO_AAC;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f93554b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f93555c = 8000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f93556d = 16000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f93560h = 8000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f93561i = 16000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f93562j = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f93559g = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f93558f = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f93564l = 0;

    /* JADX INFO: renamed from: z40.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AACEncoder.java */
    public interface InterfaceC0820a {
        void a(MediaFormat format);

        void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, long ptsUs);
    }

    public a(InterfaceC0820a aacEncoderListener) {
        this.f93563k = aacEncoderListener;
    }

    private void b() {
        MediaCodec mediaCodec = this.f93557e;
        if (mediaCodec == null) {
            return;
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(c());
        if (iDequeueInputBuffer >= 0) {
            this.f93557e.getInputBuffer(iDequeueInputBuffer).clear();
            this.f93557e.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.f93557e.dequeueOutputBuffer(bufferInfo, c());
        while (iDequeueOutputBuffer >= 0) {
            this.f93557e.getOutputBuffer(iDequeueOutputBuffer);
            this.f93557e.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.f93557e.dequeueOutputBuffer(bufferInfo, c());
        }
    }

    private long c() {
        return this.f93558f ? 50L : 8000L;
    }

    private String d(int sampleRate, int channels) {
        if (v70.b.a()) {
            return new MediaCodecList(0).findEncoderForFormat(MediaFormat.createAudioFormat(MediaMimeType.AUDIO_AAC, sampleRate, channels));
        }
        String name = null;
        for (int i11 = 0; i11 < MediaCodecList.getCodecCount(); i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            String[] supportedTypes = codecInfoAt.getSupportedTypes();
            int length = supportedTypes.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (TextUtils.equals(supportedTypes[i12], MediaMimeType.AUDIO_AAC) && codecInfoAt.isEncoder()) {
                    name = codecInfoAt.getName();
                    break;
                }
                i12++;
            }
            if (name != null) {
                break;
            }
        }
        return name;
    }

    @TargetApi(16)
    private boolean f(int sampleRate, int bitRate, int channels) {
        this.f93560h = sampleRate;
        this.f93561i = bitRate;
        this.f93562j = channels;
        try {
            this.f93557e = MediaCodec.createByCodecName(d(sampleRate, channels));
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MediaMimeType.AUDIO_AAC, this.f93560h, this.f93562j);
            mediaFormatCreateAudioFormat.setString("mime", MediaMimeType.AUDIO_AAC);
            mediaFormatCreateAudioFormat.setInteger(FFmpegMediaMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, this.f93561i);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 8192);
            mediaFormatCreateAudioFormat.setInteger("pcm-encoding", 2);
            this.f93557e.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.f93557e.start();
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    private void g() {
        MediaCodec mediaCodec = this.f93557e;
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
                this.f93557e.release();
                this.f93557e = null;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    public void a(byte[] data, long ptsUs) {
        MediaCodec mediaCodec;
        InterfaceC0820a interfaceC0820a;
        if (!this.f93559g || (mediaCodec = this.f93557e) == null) {
            return;
        }
        if (this.f93564l == 0) {
            this.f93564l = ptsUs;
        }
        int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(c());
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f93557e.getInputBuffer(iDequeueInputBuffer);
            inputBuffer.clear();
            inputBuffer.put(data);
            this.f93557e.queueInputBuffer(iDequeueInputBuffer, 0, data.length, ptsUs - this.f93564l, 0);
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        int iDequeueOutputBuffer = this.f93557e.dequeueOutputBuffer(bufferInfo, c());
        while (iDequeueOutputBuffer >= 0) {
            ByteBuffer outputBuffer = this.f93557e.getOutputBuffer(iDequeueOutputBuffer);
            InterfaceC0820a interfaceC0820a2 = this.f93563k;
            if (interfaceC0820a2 != null) {
                interfaceC0820a2.c(outputBuffer, bufferInfo, this.f93564l + bufferInfo.presentationTimeUs);
            }
            this.f93557e.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.f93557e.dequeueOutputBuffer(bufferInfo, c());
        }
        if (iDequeueOutputBuffer != -2 || (interfaceC0820a = this.f93563k) == null) {
            return;
        }
        interfaceC0820a.a(this.f93557e.getOutputFormat());
    }

    public boolean e() {
        return this.f93559g;
    }

    public boolean h(int sampleRate, int bitRate, int channels) {
        boolean zF = f(sampleRate, bitRate, channels);
        this.f93559g = zF;
        return zF;
    }

    public boolean i(int sampleRate, int bitRate, int channels, boolean fastboot) {
        this.f93558f = fastboot;
        boolean zF = f(sampleRate, bitRate, channels);
        this.f93559g = zF;
        return zF;
    }

    public void j() {
        this.f93559g = false;
        this.f93564l = 0L;
        b();
        g();
    }
}
